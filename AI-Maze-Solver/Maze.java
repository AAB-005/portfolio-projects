// Project: AI Maze Solver
// Author: Alfaisal Bahareth

import java.awt.Point;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Maze
 * ----
 * Immutable 20×20 grid-world for the CPCS-331 maze assignment.
 *
 * File format (exactly 20 non-empty lines after removing spaces; each line has 20 chars):
 *   'S' : Start cell (exactly one required)
 *   'G' : Goal cell  (exactly one required)
 *   '#' : Wall (impassable)
 *   '.' : Free cell (passable)
 *
 * Coordinate system / convention (IMPORTANT):
 *   - We represent a cell as (row, col) with 0-based indices.
 *   - We store cell coordinates in java.awt.Point with:
 *       p.x = row    (0..rows-1)
 *       p.y = column (0..cols-1)
 *     This is deliberate. Yes, java.awt.Point typically treats x as “horizontal”.
 *     Here we treat x as ROW for alignment with 2D array indexing grid[row][col].
 *     Be consistent across your code (Search and Main already follow this).
 *
 * Core features:
 *   - Strict validation on load: dimensions, characters, exactly one S and one G.
 *   - O(1) queries: inBounds, isWall, passable.
 *   - ASCII rendering with optional path overlay via printWithPath().
 *
 * Thread-safety:
 *   - The object is immutable after construction (no mutators), so it’s thread-safe.
 *
 * Typical usage:
 *   Maze m = Maze.load("sample_maze20.txt");
 *   boolean ok = m.passable(10, 3);
 *   m.printWithPath(path); // path is List<Point> from start to goal
 */
public final class Maze {

    // ---- Character constants used by parser and renderer ----
    /** Wall cell marker. */
    public static final char WALL = '#';
    /** Free/passable cell marker. */
    public static final char FREE = '.';
    /** Start cell marker. */
    public static final char START = 'S';
    /** Goal cell marker. */
    public static final char GOAL = 'G';
    /** Path overlay marker used by printWithPath (not part of input format). */
    public static final char PATH = 'o';

    // ---- Fixed assignment constraints ----
    /** Required maze height (rows). */
    public static final int REQUIRED_ROWS = 20;
    /** Required maze width (cols). */
    public static final int REQUIRED_COLS = 20;

    // ---- Immutable state ----
    /** Number of rows in the grid (always 20). */
    public final int rows;
    /** Number of columns in the grid (always 20). */
    public final int cols;

    /**
     * Internal wall grid: walls[r][c] == true  -> cell is a wall (impassable)
     *                     walls[r][c] == false -> cell is free (passable)
     *
     * Kept private to preserve immutability and invariants. Use {@link #isWall(int, int)} or
     * {@link #passable(int, int)} for queries.
     */
    private final boolean[][] walls;

    /** Start cell (row in x, col in y). Guaranteed non-null. */
    public final Point start;

    /** Goal cell (row in x, col in y). Guaranteed non-null. */
    public final Point goal;

    /**
     * Private constructor. Use {@link #load(String)} to build a validated Maze.
     */
    private Maze(int rows, int cols, boolean[][] walls, Point start, Point goal) {
        this.rows = rows;
        this.cols = cols;
        this.walls = walls;
        this.start = start;
        this.goal = goal;
    }

    // ========================================================================
    // Loading / Parsing
    // ========================================================================

    /**
     * Loads and validates a 20×20 maze file.
     *
     * Parsing rules:
     *  - All spaces are stripped from each line BEFORE validation (lets you visually group cells).
     *  - After stripping spaces, there must be EXACTLY 20 non-empty lines.
     *  - Each stripped line must be EXACTLY 20 characters.
     *  - Allowed chars: 'S', 'G', '#', '.' (anything else is invalid).
     *  - Exactly one 'S' and exactly one 'G' are required.
     *
     * Complexity: O(R*C) with R=20, C=20.
     *
     * @param path filesystem path to the maze file (UTF-8 assumed by default OS reader)
     * @return immutable {@code Maze} instance
     * @throws IOException if the file cannot be read
     * @throws IllegalArgumentException if the file violates any format rule
     */
    public static Maze load(String path) throws IOException {
        // Read all lines from the file. We then strip spaces so you can format the file neatly.
        List<String> rawLines = Files.readAllLines(Paths.get(path));

        // Remove spaces and empty lines (post-strip). Only non-empty stripped lines count.
        List<String> lines = new ArrayList<>(REQUIRED_ROWS);
        for (String line : rawLines) {
            // Normalize by removing spaces users may add for readability.
            String stripped = line.replace(" ", "");
            if (!stripped.isEmpty()) {
                lines.add(stripped);
            }
        }

        // Row count must be exact.
        if (lines.size() != REQUIRED_ROWS) {
            throw new IllegalArgumentException(
                "Maze must have exactly " + REQUIRED_ROWS + " non-empty lines after stripping spaces. Got: " + lines.size()
            );
        }

        // All lines must have the same length; length must be REQUIRED_COLS.
        int cols = lines.get(0).length();
        if (cols != REQUIRED_COLS) {
            throw new IllegalArgumentException(
                "Maze must have exactly " + REQUIRED_COLS + " columns per line. Got: " + cols
            );
        }
        for (int r = 1; r < REQUIRED_ROWS; r++) {
            if (lines.get(r).length() != cols) {
                throw new IllegalArgumentException("All lines must have equal length. Offending row: " + r);
            }
        }

        // Prepare storage
        boolean[][] walls = new boolean[REQUIRED_ROWS][REQUIRED_COLS];
        Point start = null;
        Point goal = null;

        // Parse grid and enforce single S/G and valid symbols.
        for (int r = 0; r < REQUIRED_ROWS; r++) {
            String row = lines.get(r);
            for (int c = 0; c < REQUIRED_COLS; c++) {
                char ch = row.charAt(c);
                switch (ch) {
                    case START:
                        if (start != null) {
                            throw new IllegalArgumentException("Multiple 'S' found. Only one start allowed.");
                        }
                        start = new Point(r, c);
                        walls[r][c] = false; // start is passable
                        break;

                    case GOAL:
                        if (goal != null) {
                            throw new IllegalArgumentException("Multiple 'G' found. Only one goal allowed.");
                        }
                        goal = new Point(r, c);
                        walls[r][c] = false; // goal is passable
                        break;

                    case WALL:
                        walls[r][c] = true;  // wall: impassable
                        break;

                    case FREE:
                        walls[r][c] = false; // free: passable
                        break;

                    default:
                        // Any other character is illegal (including tabs, letters, etc.).
                        throw new IllegalArgumentException(
                            "Invalid character '" + ch + "' at (row=" + r + ", col=" + c + "). " +
                            "Allowed: S, G, #, ."
                        );
                }
            }
        }

        // Exactly one S and one G must exist.
        if (start == null || goal == null) {
            throw new IllegalArgumentException("Maze must contain exactly one 'S' (start) and one 'G' (goal).");
        }

        // Build immutable Maze
        return new Maze(REQUIRED_ROWS, REQUIRED_COLS, walls, start, goal);
    }

    // ========================================================================
    // Queries / Utilities
    // ========================================================================

    /**
     * Returns true if (r, c) is within the maze bounds.
     * O(1).
     *
     * @param r row index (0-based)
     * @param c col index (0-based)
     * @return true if 0 ≤ r < rows and 0 ≤ c < cols
     */
    public boolean inBounds(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    /**
     * Returns true if the cell at (r, c) is a wall (impassable).
     * O(1). If out of bounds, returns false to avoid accidental misuse;
     * combine with {@link #inBounds(int, int)} if you need strict checks.
     *
     * @param r row index (0-based)
     * @param c col index (0-based)
     * @return true if cell is a wall; false if passable or out of bounds
     */
    public boolean isWall(int r, int c) {
        return inBounds(r, c) && walls[r][c];
    }

    /**
     * Returns true if the cell at (r, c) is inside the grid and not a wall.
     * O(1).
     *
     * @param r row index (0-based)
     * @param c col index (0-based)
     * @return true if in-bounds and passable
     */
    public boolean passable(int r, int c) {
        return inBounds(r, c) && !walls[r][c];
    }

    /**
     * Convenience overload for {@link #passable(int, int)} using a Point
     * (remember p.x=row, p.y=col).
     *
     * @param p cell as a Point (x=row, y=col)
     * @return true if in-bounds and not a wall
     */
    public boolean passable(Point p) {
        return passable(p.x, p.y);
    }

    /**
     * Returns a defensive copy of the internal walls grid (for debugging/inspection).
     * Not used by the search, but handy in tests.
     *
     * @return deep copy of walls[][] (true=wall, false=free)
     */
    public boolean[][] copyOfWalls() {
        boolean[][] copy = new boolean[rows][cols];
        for (int r = 0; r < rows; r++) {
            System.arraycopy(this.walls[r], 0, copy[r], 0, cols);
        }
        return copy;
    }

    // ========================================================================
    // Rendering
    // ========================================================================

    /**
     * Prints the maze to STDOUT with an optional path overlay.
     *
     * Rendering rules:
     *  - A base grid is created with '#' for walls and '.' for free cells.
     *  - Start (S) and goal (G) are stamped at their locations last.
     *  - If a path is provided, each intermediate cell on the path is marked with 'o' (PATH).
     *    Start and goal remain S and G (not replaced).
     *
     * Complexity: O(R*C). Safe to call multiple times.
     *
     * @param path ordered list from start to goal (may be null or empty).
     *             Each element must use the (row=x, col=y) convention documented above.
     */
    public void printWithPath(List<Point> path) {
        // Build a char grid from walls/free
        char[][] out = new char[rows][cols];
        for (int r = 0; r < rows; r++) {
            Arrays.fill(out[r], FREE);
            for (int c = 0; c < cols; c++) {
                if (walls[r][c]) out[r][c] = WALL;
            }
        }

        // Overlay path, if provided. Keep S/G visible by stamping them after.
        if (path != null) {
            for (Point p : path) {
                // Guard against out-of-range points.
                if (!inBounds(p.x, p.y)) continue;
                // Do not overwrite start/goal; they get stamped below anyway.
                if (!p.equals(start) && !p.equals(goal)) {
                    out[p.x][p.y] = PATH;
                }
            }
        }

        // Stamp start and goal last to ensure visibility
        out[start.x][start.y] = START;
        out[goal.x][goal.y]  = GOAL;

        // Print row by row
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                System.out.print(out[r][c]);
            }
            System.out.println();
        }
    }

    /**
     * Convenience: prints the maze without any path overlay.
     * Equivalent to {@code printWithPath(null)}.
     */
    public void print() {
        printWithPath(null);
    }
}
