// Project: AI Maze Solver
// Author: Alfaisal Bahareth

import java.awt.Point;
import java.util.*;

/**
 * Main
 * ----
 * Entry point for the Maze solver program.
 *
 * Responsibilities:
 *   - Parse command-line arguments
 *   - Load maze from file
 *   - Choose which search algorithm to run (DFS, BFS, or A*)
 *   - Print results (found?, path length, nodes explored, runtime)
 *   - Optionally visualize the maze with path overlay
 *
 * Usage (arguments):
 *   java Main <mazeFile> <algo> [--show]
 *
 *   - mazeFile: path to a 20×20 maze text file
 *   - algo:     one of {dfs, bfs, astar}
 *   - --show:   optional flag to print maze with solution path
 *
 * Example:
 *   java Main sample_maze20.txt bfs --show
 *
 * Notes:
 *   - Program arguments are set in IDE Run Configurations if you don’t use the terminal.
 *   - Visualization prints the maze with 'o' marking the solution path.
 *   - All metrics come from SearchResult.
 */
public class main {

    /**
     * Program entry point.
     * Validates arguments, runs the requested algorithm, and prints results.
     */
    public static void main(String[] args) {
        // ---- Validate arguments ----
        if (args.length < 2) {
            System.out.println("Usage: java Main <mazeFile> <algo> [--show]");
            System.out.println("  <algo> in {dfs, bfs, astar}");
            return;
        }

        String mazeFile = args[0];
        String algo = args[1].toLowerCase(Locale.ROOT);

        // Allow optional flag "--show" to trigger maze visualization
        boolean show = Arrays.asList(args).contains("--show");

        try {
            // ---- Load maze ----
            Maze maze = Maze.load(mazeFile);

            // ---- Run chosen algorithm ----
            SearchResult result;
            switch (algo) {
                case "dfs":
                    result = Search.dfs(maze);
                    break;
                case "bfs":
                    result = Search.bfs(maze);
                    break;
                case "astar":
                    result = Search.astar(maze);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown algorithm: " + algo);
            }

            // ---- Print summary metrics ----
            printSummary(algo, result, maze);

            // ---- Optional visualization ----
            if (show) {
                System.out.println("\nSolution path visualization:");
                maze.printWithPath(result.path);
            }

        } catch (Exception e) {
            // Catch both IO and IllegalArgumentException
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Prints search results summary in a clean, standardized format.
     *
     * @param algo   which algorithm was run ("dfs", "bfs", "astar")
     * @param r      SearchResult object from the algorithm
     * @param maze   Maze object (used for Manhattan distance)
     */
    private static void printSummary(String algo, SearchResult r, Maze maze) {
        System.out.println("=== " + algo.toUpperCase(Locale.ROOT) + " RESULTS ===");
        System.out.println("Found: " + r.found);
        System.out.println("Path length: " + r.pathLength());
        System.out.println("Explored nodes: " + r.exploredCount);
        System.out.println("Time (ms): " + String.format(Locale.ROOT, "%.3f", r.elapsedMillis()));

        if (r.found) {
            // Additional metric: raw Manhattan distance between start and goal
            Point start = r.path.get(0);
            Point goal = r.path.get(r.path.size() - 1);
            int manhattan = Math.abs(start.x - goal.x) + Math.abs(start.y - goal.y);
            System.out.println("Manhattan distance (S -> G): " + manhattan);
        }
    }
}