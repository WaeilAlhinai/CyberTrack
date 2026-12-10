
# CyberTrack – Milestone 10
## Architecture Diagram and Data-Structure Decision Table

## 1. System Architecture

CyberTrack uses a modular architecture. The Main class provides the console interface and connects users to the application's features.

The application is organized into domain objects, collection management, data structures, algorithms, and supporting services.

## 2. Architecture Diagram

```mermaid
flowchart TD
    A[Main.java - Console Menu]
    B[Incident Management]
    C[Search and Sorting]
    D[IncidentCollection]
    E[IncidentQueue - FIFO]
    F[PriorityIncidentQueue]
    G[IncidentTree - BST]
    H[SystemGraphService]
    I[SystemGraph]
    J[Incident.java]
    K[AffectedSystem.java]

    A --> B
    A --> C
    A --> D
    A --> E
    A --> F
    A --> G
    A --> H
    B --> D
    C --> D
    D --> J
    D --> G
    D --> K
    E --> J
    F --> J
    H --> I
    H --> D
    I --> K
```

## 3. Component Responsibilities

| Component | Responsibility |
|---|---|
| Main.java | Provides the console menu and application execution pathway. |
| Incident.java | Represents an incident and stores its information. |
| AffectedSystem.java | Represents a computer system affected by an incident. |
| IncidentCollection.java | Manages incidents and keeps the primary collection and lookup index synchronized. |
| IncidentSearch.java | Provides incident search operations. |
| IncidentAlgorithms.java | Implements searching and sorting algorithms. |
| IncidentQueue.java | Processes incidents in arrival order. |
| PriorityIncidentQueue.java | Processes incidents according to severity priority. |
| IncidentTree.java | Organizes incidents by identifier and supports ordered traversal. |
| SystemGraph.java | Represents connections between affected computer systems. |
| SystemGraphService.java | Connects incident data to graph operations and refreshes graph vertices. |

## 4. Data-Structure Decision Table

| Data Structure | Purpose | Main Advantage | Limitation | Decision |
|---|---|---|---|---|
| ArrayList | Stores the main incident collection. | Maintains insertion order and supports traversal. | Searching by ID requires linear scanning. | Retain |
| HashMap | Retrieves incidents by unique ID. | Average constant-time lookup. | Does not maintain sorted order. | Retain |
| FIFO Queue | Processes incidents in arrival order. | Preserves first-in, first-out processing. | Does not prioritize urgent incidents. | Retain |
| Binary Search Tree | Organizes incidents by identifier. | Supports ordered traversal. | Can become unbalanced and reach linear height. | Retain with limitation |
| Priority Queue | Processes incidents by severity. | Efficiently retrieves the highest-priority incident. | Does not preserve general insertion order across different priorities. | Retain |
| Undirected Graph | Represents connections between affected systems. | Supports connectivity and traversal operations. | Requires additional memory for connections. | Retain |
| Sequential Search | Searches an unsorted collection. | Simple and does not require sorted input. | O(n) search time. | Retain |
| Binary Search | Searches an identifier-sorted collection. | O(log n) search loop. | Requires sorted input; current safe method validates ordering. | Retain with limitation |
| Selection Sort | Orders incidents by severity and ID. | Simple implementation. | O(n²) time complexity. | Retain for comparison |
| Merge Sort | Orders incidents by severity and ID. | O(n log n) time complexity. | Requires additional memory. | Retain as preferred sorting method |

## 5. Component Review Decisions

### Retain
The ArrayList, HashMap, FIFO queue, Binary Search Tree, priority queue, and graph remain because each supports a different application requirement.

### Revise
The application integration and documentation should be reviewed to ensure that all components are accessible, consistent, and properly explained.

### Limit
Selection sort remains available for educational comparison rather than being the preferred algorithm for large collections.

The ordinary Binary Search Tree remains a supplementary structure because it can become unbalanced.

### Replace
No existing component is being replaced in this release candidate.

### Remove
No existing component is being removed in this release candidate.

## 6. Architecture Conclusion

The CyberTrack architecture combines multiple data structures and algorithms instead of relying on one structure for every operation.

The ArrayList remains the primary collection, while the HashMap provides direct retrieval. The tree supports ordered traversal, the FIFO queue supports arrival-order processing, the priority queue supports urgency-based processing, and the graph represents communication connections between affected systems.

This design keeps the application's responsibilities separated and allows individual components to be tested independently.
