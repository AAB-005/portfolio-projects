# AI Maze Solver

A Java program that solves a 20x20 maze using classical search algorithms.

## Features

- Depth-First Search (DFS)
- Breadth-First Search (BFS)
- A* Search with Manhattan distance
- Maze file validation
- Path reconstruction
- Explored-node count
- Runtime measurement
- Optional path visualization

## Technologies Used

- Java
- Data Structures
- Search Algorithms
- Artificial Intelligence Fundamentals

## Files

- `main.java` — program entry point
- `Maze.java` — maze loading, validation, and rendering
- `Search.java` — DFS, BFS, and A* implementations
- `SearchResult.java` — stores search results and metrics
- `sample_maze20.txt` — sample maze input file

## How to Run

Compile the Java files:

```bash
javac *.java
```

Run the program:

```bash
java main sample_maze20.txt astar --show
```

You can replace `astar` with:

```text
dfs
bfs
astar
```