// Project: AI Maze Solver
// Author: Alfaisal Bahareth

import java.awt.Point;
import java.util.List;

/**
 * SearchResult
 * ------------
 * Immutable data holder representing the outcome of running a search algorithm
 * (DFS, BFS, or A*) on a Maze.
 *
 * Each algorithm returns a SearchResult that records:
 *   - whether a path was found,
 *   - the actual path (if found),
 *   - how many nodes were explored,
 *   - and how long the algorithm took.
 *
 * Why separate class?
 *   - Keeps results consistent across all algorithms.
 *   - Makes it easy to print, compare, and analyze results in Main.
 *   - Encapsulates performance metrics for your report.
 *
 * Coordinate convention reminder (path list):
 *   - Each Point uses (x=row, y=col).
 *   - Path is ordered from start to goal.
 *
 * Typical usage:
 *   SearchResult r = Search.bfs(maze);
 *   if (r.found) {
 *       System.out.println("Steps: " + (r.path.size()-1));
 *   }
 */
public final class SearchResult {

    // ------------------------------------------------------------------------
    // Immutable fields
    // ------------------------------------------------------------------------

    /**
     * True if a path from start → goal was found.
     * False if search terminated without reaching the goal.
     */
    public final boolean found;

    /**
     * Ordered path from start to goal (inclusive).
     * - If found=true: non-empty, path.get(0)=start, path.get(last)=goal.
     * - If found=false: empty list.
     *
     * Path length in steps = path.size() - 1 (edges, not nodes).
     */
    public final List<Point> path;

    /**
     * Number of nodes expanded / explored during search.
     * In BFS/DFS: increments once per dequeue/pop.
     * In A*: increments once per node removal from the priority queue.
     *
     * Useful metric for comparing efficiency of algorithms.
     */
    public final int exploredCount;

    /**
     * Runtime of search in nanoseconds.
     * Measured inside each algorithm as (endTime - startTime).
     *
     * For reporting:
     *   Convert to ms: elapsedNanos / 1_000_000.0
     */
    public final long elapsedNanos;

    // ------------------------------------------------------------------------
    // Constructor
    // ------------------------------------------------------------------------

    /**
     * Constructs a SearchResult with all fields set.
     *
     * @param found whether a path exists
     * @param path list of Points (empty if no path)
     * @param exploredCount number of nodes explored
     * @param elapsedNanos runtime in nanoseconds
     */
    public SearchResult(boolean found,
                        List<Point> path,
                        int exploredCount,
                        long elapsedNanos) {
        this.found = found;
        this.path = path;
        this.exploredCount = exploredCount;
        this.elapsedNanos = elapsedNanos;
    }

    // ------------------------------------------------------------------------
    // Convenience / Pretty-print
    // ------------------------------------------------------------------------

    /**
     * Returns path length in steps (edges), not nodes.
     * If no path was found, returns 0.
     */
    public int pathLength() {
        return found ? Math.max(0, path.size() - 1) : 0;
    }

    /**
     * Returns elapsed time in milliseconds (double precision).
     * Handy for logging/printing in Main.
     */
    public double elapsedMillis() {
        return elapsedNanos / 1_000_000.0;
    }

    @Override
    public String toString() {
        return "SearchResult{" +
                "found=" + found +
                ", pathLength=" + pathLength() +
                ", explored=" + exploredCount +
                ", elapsedMs=" + String.format("%.3f", elapsedMillis()) +
                '}';
    }
}
