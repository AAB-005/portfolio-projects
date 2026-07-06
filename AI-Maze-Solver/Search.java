// Project: AI Maze Solver
// Author: Alfaisal Bahareth

import java.awt.Point;
import java.util.*;

/**
 * Search
 * ------
 * Implements three classical search algorithms for the Maze assignment:
 *   1. Depth-First Search (DFS)
 *   2. Breadth-First Search (BFS)
 *   3. A* Search (with Manhattan distance heuristic)
 *
 * Each algorithm takes a Maze, runs the search, and returns a SearchResult:
 *   - found (boolean)
 *   - path (List<Point>)
 *   - exploredCount (int)
 *   - elapsedNanos (runtime in nanoseconds)
 *
 * Coordinate convention reminder:
 *   Point.x = row index
 *   Point.y = col index
 *
 * All algorithms use graph-search with a visited/closed set to avoid revisiting nodes.
 *
 * Directions: limited to 4-neighbors (N, S, W, E).
 */
public final class Search {

    // ------------------------------------------------------------------------
    // Direction vectors
    // ------------------------------------------------------------------------

    /**
     * Neighbor directions in (rowDelta, colDelta) format.
     * Order: N, S, W, E.
     */
    private static final int[][] DIRS = {
        {-1, 0}, // North
        {+1, 0}, // South
        { 0,-1}, // West
        { 0,+1}  // East
    };

    // ------------------------------------------------------------------------
    // DFS (Depth-First Search)
    // ------------------------------------------------------------------------

    /**
     * Depth-First Search (graph search with visited set).
     *
     * Strategy:
     *   - Fringe: stack (LIFO)
     *   - At each step: pop top of stack, expand neighbors not yet visited
     *   - Stop when goal is found
     *
     * Properties (finite maze):
     *   - Complete: yes (maze is finite)
     *   - Optimal: no (may find long/zigzag path)
     *   - Time complexity: O(b^m), where m = max depth, b = branching factor (≤4 here)
     *   - Space complexity: O(b*m) stack depth
     *
     * @param maze Maze object
     * @return SearchResult with found flag, path (if found), explored count, runtime
     */
    public static SearchResult dfs(Maze maze) {
        long t0 = System.nanoTime();

        boolean[][] visited = new boolean[maze.rows][maze.cols];
        Point[][] parent   = new Point[maze.rows][maze.cols];

        Deque<Point> stack = new ArrayDeque<>();
        stack.push(maze.start);
        visited[maze.start.x][maze.start.y] = true;

        int explored = 0;
        boolean found = false;

        while (!stack.isEmpty()) {
            Point u = stack.pop(); // take most recently discovered node
            explored++;

            if (u.equals(maze.goal)) {
                found = true;
                break;
            }

            // Expand neighbors in DIRS order
            for (int[] d : DIRS) {
                int nr = u.x + d[0], nc = u.y + d[1];
                if (maze.passable(nr, nc) && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    parent[nr][nc] = u; // record predecessor for path reconstruction
                    stack.push(new Point(nr, nc));
                }
            }
        }

        long t1 = System.nanoTime();
        List<Point> path = found ? reconstruct(parent, maze.start, maze.goal) : Collections.emptyList();
        return new SearchResult(found, path, explored, t1 - t0);
    }

    // ------------------------------------------------------------------------
    // BFS (Breadth-First Search)
    // ------------------------------------------------------------------------

    /**
     * Breadth-First Search (graph search with visited set).
     *
     * Strategy:
     *   - Fringe: queue (FIFO)
     *   - At each step: dequeue oldest node, expand neighbors
     *   - Stop when goal is found
     *
     * Properties (unit-cost grid):
     *   - Complete: yes (finite branching, finite depth)
     *   - Optimal: yes (shortest path in steps, because unit-cost)
     *   - Time complexity: O(b^d), where d = solution depth
     *   - Space complexity: O(b^d) (queue can be large)
     *
     * @param maze Maze object
     * @return SearchResult with found flag, path (if found), explored count, runtime
     */
    public static SearchResult bfs(Maze maze) {
        long t0 = System.nanoTime();

        boolean[][] visited = new boolean[maze.rows][maze.cols];
        Point[][] parent   = new Point[maze.rows][maze.cols];

        Queue<Point> q = new ArrayDeque<>();
        q.add(maze.start);
        visited[maze.start.x][maze.start.y] = true;

        int explored = 0;
        boolean found = false;

        while (!q.isEmpty()) {
            Point u = q.remove(); // FIFO order
            explored++;

            if (u.equals(maze.goal)) {
                found = true;
                break;
            }

            for (int[] d : DIRS) {
                int nr = u.x + d[0], nc = u.y + d[1];
                if (maze.passable(nr, nc) && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    parent[nr][nc] = u;
                    q.add(new Point(nr, nc));
                }
            }
        }

        long t1 = System.nanoTime();
        List<Point> path = found ? reconstruct(parent, maze.start, maze.goal) : Collections.emptyList();
        return new SearchResult(found, path, explored, t1 - t0);
    }

    // ------------------------------------------------------------------------
    // A* Search
    // ------------------------------------------------------------------------

    /**
     * A* Search (graph search with g+h evaluation).
     *
     * Strategy:
     *   - Fringe: priority queue ordered by f(n) = g(n) + h(n)
     *   - g(n): exact cost so far (number of steps)
     *   - h(n): Manhattan distance to goal (admissible & consistent in 4-grid)
     *
     * Properties:
     *   - Complete: yes (finite branching, positive step cost)
     *   - Optimal: yes with admissible heuristic (Manhattan is)
     *   - Time: exponential in worst-case but far fewer explored nodes than BFS in practice
     *   - Space: exponential in worst-case
     *
     * @param maze Maze object
     * @return SearchResult with found flag, path (if found), explored count, runtime
     */
    public static SearchResult astar(Maze maze) {
        long t0 = System.nanoTime();

        // g[r][c] = best known distance from start to (r,c)
        double[][] g = new double[maze.rows][maze.cols];
        for (double[] row : g) Arrays.fill(row, Double.POSITIVE_INFINITY);
        g[maze.start.x][maze.start.y] = 0.0;

        Point[][] parent = new Point[maze.rows][maze.cols];
        boolean[][] closed = new boolean[maze.rows][maze.cols];

        PriorityQueue<Node> open = new PriorityQueue<>();
        open.add(new Node(maze.start, 0.0, h(maze.start, maze.goal)));

        int explored = 0;
        boolean found = false;

        while (!open.isEmpty()) {
            Node current = open.poll();
            Point u = current.p;

            if (closed[u.x][u.y]) continue; // skip if already expanded
            closed[u.x][u.y] = true;
            explored++;

            if (u.equals(maze.goal)) {
                found = true;
                break;
            }

            for (int[] d : DIRS) {
                int nr = u.x + d[0], nc = u.y + d[1];
                if (!maze.passable(nr, nc)) continue;

                double tentativeG = g[u.x][u.y] + 1.0; // step cost = 1
                if (tentativeG < g[nr][nc]) {
                    g[nr][nc] = tentativeG;
                    parent[nr][nc] = u;
                    open.add(new Node(new Point(nr, nc), tentativeG, h(new Point(nr, nc), maze.goal)));
                }
            }
        }

        long t1 = System.nanoTime();
        List<Point> path = found ? reconstruct(parent, maze.start, maze.goal) : Collections.emptyList();
        return new SearchResult(found, path, explored, t1 - t0);
    }

    // ------------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------------

    /**
     * Manhattan distance heuristic for 4-connected grids.
     * Admissible: never overestimates actual cost.
     * Consistent: obeys triangle inequality.
     */
    private static double h(Point a, Point b) {
        return Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
    }

    /**
     * Reconstructs path from start to goal using parent pointers.
     * Works for BFS, DFS, A* (all record parents).
     *
     * @param parent predecessor matrix
     * @param start start point
     * @param goal goal point
     * @return list of Points from start to goal, or empty if no path
     */
    private static List<Point> reconstruct(Point[][] parent, Point start, Point goal) {
        LinkedList<Point> path = new LinkedList<>();
        Point cur = goal;
        while (cur != null) {
            path.addFirst(cur);
            if (cur.equals(start)) break;
            cur = parent[cur.x][cur.y];
        }
        // Validate path
        if (!path.getFirst().equals(start) || !path.getLast().equals(goal)) {
            return Collections.emptyList();
        }
        return path;
    }

    /**
     * Node class for A* priority queue.
     * Comparable by f = g + h, then tie-break by h (smaller is better).
     */
    private static class Node implements Comparable<Node> {
        final Point p;  // cell coordinates
        final double g; // cost so far
        final double h; // heuristic estimate to goal

        Node(Point p, double g, double h) {
            this.p = p;
            this.g = g;
            this.h = h;
        }

        /** f = g + h */
        double f() { return g + h; }

        @Override
        public int compareTo(Node other) {
            int cmp = Double.compare(this.f(), other.f());
            if (cmp != 0) return cmp;
            // Tie-break: prefer lower h (closer to goal)
            cmp = Double.compare(this.h, other.h);
            if (cmp != 0) return cmp;
            // Final tie-break: row, then col (deterministic)
            if (this.p.x != other.p.x) return Integer.compare(this.p.x, other.p.x);
            return Integer.compare(this.p.y, other.p.y);
        }
    }
}