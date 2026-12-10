# Milestone 9 – Connected-System Graph Requirement

## Requirement: Cybersecurity System Connectivity

CyberTrack shall represent communication connections between affected computer systems using a graph. This will allow users to understand which systems are connected and determine whether one system can communicate with another through intermediate systems.

## Graph Vertices

Each vertex represents an affected computer system.

Each vertex is identified by the system's unique, non-empty system ID. System IDs are used to prevent duplicate vertices and identify systems consistently.

## Graph Edges

Each edge represents a communication connection between two systems.

The graph is undirected because a communication connection is considered available in both directions for this project feature.

The graph is unweighted because the current application does not need to calculate communication cost, distance, or bandwidth.

## Edge Rules

- Self-loops are not allowed.
- Duplicate vertices are not allowed.
- Duplicate edges are not allowed.
- Both endpoint vertices must exist before an edge can be added.
- Removing a vertex must also remove all edges connected to it.
- Missing vertices must be handled clearly without corrupting the graph.

## Graph Representation

CyberTrack will use an adjacency list. Each system ID will map to a collection of neighboring system IDs.

This representation is suitable because a typical network is expected to have fewer connections than the maximum possible number of connections.

## Traversal Requirements

CyberTrack shall implement:

- Breadth-first search (BFS), using a queue.
- Depth-first search (DFS), using recursion or a stack.
- A visited set to prevent repeated processing when cycles exist.

Neighbors will be visited in ascending system-ID order to make traversal results deterministic.

## Connectivity and Path Analysis

CyberTrack shall provide a shortest-path feature that determines the shortest connection path between two systems by number of edges.

Breadth-first search will be used because the graph is unweighted.

If no path exists, the application shall report that the systems are not connected.

If the starting system and destination system are the same, the returned path shall contain that system only.

## Application Integration

The existing project incident data remains the authoritative source of affected-system information.

The graph will use stable system IDs rather than creating separate system records. Systems referenced by incidents can be represented as graph vertices.

When a system is added or removed from the project data, the graph must be updated accordingly. Removing a system must also remove its incident graph edges.

The graph supplements the existing incident collection, priority queue, and other project structures.

## Verification

JUnit tests will verify vertex and edge operations, duplicate handling, missing vertices, neighbor retrieval, counts, vertex removal, BFS, DFS, cycles, disconnected systems, shortest paths, and graph synchronization.

The graph will also be demonstrated using at least seven system vertices, including a branching connection, a cycle, and a disconnected system.