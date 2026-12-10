## Milestone 9 – Graphs and Network Connectivity

### Overview

Milestone 9 adds a graph-based component to CyberTrack to represent communication connections between affected computer systems.

The graph allows the application to examine network relationships, traverse connected systems, and find paths between systems.

### Graph Design

- **Vertices:** Affected computer systems identified by system IDs.
- **Edges:** Communication connections between systems.
- **Graph type:** Undirected.
- **Edge type:** Unweighted.
- **Representation:** Adjacency list.
- **Duplicate vertices:** Not allowed.
- **Duplicate edges:** Not allowed.
- **Self-loops:** Not allowed.

The adjacency-list representation is appropriate because CyberTrack models a network where systems generally have fewer connections than the maximum possible number of connections.

### Implemented Features

- Add and remove vertices.
- Add and remove edges.
- Check whether vertices and edges exist.
- Retrieve neighboring systems.
- Count vertices and edges.
- Breadth-first search (BFS).
- Depth-first search (DFS).
- Shortest path using BFS.
- Handle cycles and disconnected components.
- Synchronize graph vertices with affected systems in the incident collection.

### Traversal Algorithms

BFS uses a queue and visits connected systems by increasing distance from the starting system.

DFS uses recursion to explore a branch before backtracking.

Both algorithms use a visited set to prevent repeated processing and visit neighbors in ascending system-ID order.

### Path Analysis

CyberTrack uses BFS to find the shortest path between two systems by number of edges.

If the destination cannot be reached, the method returns an empty path.

### Testing

The complete automated test suite passed:

- 142 tests executed.
- 142 tests passed.
- 0 failures.
- Exit code 0.

The new graph tests cover graph operations, duplicate handling, BFS, DFS, cycles, disconnected systems, shortest paths, and invalid inputs.

### Performance Investigation

BFS and DFS were evaluated using five graph sizes:

100, 250, 500, 750, and 1,000 vertices.

Both sparse and dense graph conditions were tested with three trials per condition.

Raw measurements are stored in `docs/CyberTrack_Graph_Performance.csv`.

The performance chart and complexity analysis are included in the documentation folder.

### Milestone 9 Files

- `SystemGraph.java`
- `SystemGraphService.java`
- `SystemGraphDemo.java`
- `GraphPerformance.java`
- `SystemGraphTest.java`
- `docs/Milestone9GraphRequirement.md`
- `docs/Milestone9GraphDiagram.md`
- `docs/CyberTrack_Graph_Performance.csv`
- `docs/CyberTrack_Graph_Performance_Chart.png`
- `docs/CyberTrack_Milestone9_Performance_Complexity_Analysis.docx`

### Conclusion

The graph component supplements CyberTrack's existing data structures by providing network connectivity and path analysis. It allows the application to represent relationships that cannot be handled as effectively by a simple list, hash map, tree, or priority queue.