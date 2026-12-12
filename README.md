# CyberTrack
### Cybersecurity Incident Management System

**Version:** 1.0.0-rc1  
**Language:** Java  
**Repository:** https://github.com/WaeilAlhinai/CyberTrack

---

## 1. Project Overview

CyberTrack is a Java-based cybersecurity incident management application designed to organize, search, prioritize, and process security incidents.

The application combines multiple data structures and algorithms into one integrated system. It allows users to manage incidents and affected systems while demonstrating practical applications of searching, sorting, queues, trees, hashing, and graph traversal.

The project was developed progressively through ten milestones as part of CSC 223.

## 2. Main Features

- Create, view, update, search, and remove incidents.
- Manage affected systems associated with incidents.
- Organize incident records using an ArrayList.
- Retrieve incidents efficiently using a HashMap.
- Search records using sequential and binary search.
- Sort incidents using selection sort and merge sort.
- Process incidents in arrival order using a FIFO queue.
- Process higher-severity incidents using a priority queue.
- Organize incident information using a binary search tree.
- Represent system connections using an undirected graph.
- Explore networks using Breadth-First Search (BFS) and Depth-First Search (DFS).
- Find shortest paths through the system network.
- Validate user input and handle empty or invalid conditions.

## 3. Data Structures and Algorithms

CyberTrack uses the following structures and algorithms:

| Structure / Algorithm | Purpose |
|---|---|
| ArrayList | Stores the main incident collection. |
| HashMap | Supports incident lookup by unique ID. |
| FIFO Queue | Processes incidents in arrival order. |
| PriorityQueue | Processes incidents according to severity. |
| Binary Search Tree | Organizes incident information for ordered traversal. |
| Undirected Graph | Represents connections between affected systems. |
| Sequential Search | Searches through incident records. |
| Binary Search | Searches sorted incident records. |
| Selection Sort | Sorts incident records using selection sort. |
| Merge Sort | Sorts incident records using divide and conquer. |
| BFS | Explores connected graph vertices level by level. |
| DFS | Explores graph connections through depth-first traversal. |
| Shortest Path | Finds a route using the fewest graph edges. |

## 4. Technology Requirements

- Java Development Kit (JDK) 21
- IntelliJ IDEA or another Java IDE
- Git (optional, for cloning and version control)
- JUnit 5 for automated testing

## 5. Project Structure

The project is organized into source code, automated tests, and documentation.

```text
CyberTrack/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── Main.java
│   │       ├── Incident.java
│   │       ├── AffectedSystem.java
│   │       ├── IncidentCollection.java
│   │       ├── IncidentSearch.java
│   │       ├── IncidentAlgorithms.java
│   │       ├── IncidentQueue.java
│   │       ├── PriorityIncidentQueue.java
│   │       ├── IncidentTree.java
│   │       ├── SystemGraph.java
│   │       └── SystemGraphService.java
│   │
│   └── test/
│       └── java/
│           ├── AffectedSystemTest.java
│           ├── IncidentAlgorithmsTest.java
│           ├── IncidentCollectionTest.java
│           ├── IncidentQueueTest.java
│           ├── IncidentSearchTest.java
│           ├── IncidentTreeTest.java
│           ├── PriorityIncidentQueueTest.java
│           └── SystemGraphTest.java
│
├── docs/
│   ├── ProjectProposal.md
│   ├── ScopeAndFeatures.md
│   ├── Development_Plan.md
│   ├── Milestone2_Report.md
│   ├── Milestone3_Report.md
│   ├── Milestone4_Report.md
│   ├── Milestone5_Performance_Analysis.md
│   ├── Milestone6_Complexity_Analysis.md
│   ├── Milestone6_Requirements.md
│   ├── Milestone6_Structure_Design.md
│   ├── Milestone7_Requirements.md
│   ├── Milestone7_Tree_Design.md
│   ├── Milestone8_Requirements.md
│   ├── Milestone8_Priority_Design.md
│   ├── Milestone9_Architecture.md
│   ├── Milestone9_Graph_Design.md
│   ├── Milestone10_Architecture_Design.md
│   ├── Milestone10_Optimization_Analysis.md
│   ├── Milestone10_Performance_Analysis.md
│   ├── Milestone10_Quality_Review.md
│   ├── Milestone10_Traceability_Matrix.md
│   ├── CyberTrack_Performance_Averages.csv
│   ├── CyberTrack_Priority_Performance.csv
│   ├── CyberTrack_Graph_Performance.csv
│   └── Performance Charts
│
└── README.md
```

*This is an overview of the main project files. The repository may contain additional documentation, charts, and supporting files.*

## 6. Installation and Setup

### Step 1: Clone the repository

```bash
git clone https://github.com/WaeilAlhinai/CyberTrack.git
```

### Step 2: Open the project

1. Open IntelliJ IDEA.
2. Select **Open**.
3. Choose the CyberTrack project folder.
4. Configure the project SDK to JDK 21.
5. Allow IntelliJ IDEA to finish indexing the project.

### Step 3: Run the application

1. Navigate to `src/main/java/Main.java`.
2. Open the file.
3. Select the Run option in IntelliJ IDEA.
4. Follow the console menu to interact with CyberTrack.

## 7. Automated Testing

CyberTrack includes an automated JUnit 5 test suite covering its main data structures, algorithms, and integrated functionality.

**Final test results: 154 tests passed, 0 failures, 0 errors.**

The tests cover:

- Incident creation and collection management.
- Searching and sorting operations.
- Duplicate ID validation.
- FIFO queue behavior.
- Priority queue ordering.
- Binary search tree operations.
- Graph connections and traversal.
- Empty collections and invalid conditions.
- Integration and data consistency.

### Running the tests

1. Open the project in IntelliJ IDEA.
2. Navigate to `src/test/java`.
3. Right-click the test folder.
4. Select **Run 'All Tests'**.
5. Review the results in the test window.

## 8. Performance Analysis

Performance experiments were conducted using different input sizes and multiple trials.

The results compare the behavior of the implemented algorithms and data structures.

### Searching and Sorting

- Sequential search performed faster than the current binary search implementation in the recorded experiments.
- Binary search includes sorted-input validation, which adds overhead.
- Merge sort consistently performed faster than selection sort in the recorded experiments.
- Selection sort showed significantly greater execution time as input size increased.

### Priority Queue

- The PriorityQueue performed better in repeated inspection and removal workloads.
- ArrayList insertion was generally faster in the individual insertion tests.
- The PriorityQueue outperformed the ArrayList implementation in the measured full workloads.

### Graph Traversal

- BFS and DFS successfully processed all vertices in the recorded experiments.
- DFS was faster than BFS in the measured trials.
- Dense graphs generally required more processing time than sparse graphs.

Raw benchmark data and performance visualizations are included in the `docs` folder.

*Benchmark results represent the tested environment and input sizes. They should not be interpreted as universal performance guarantees.*

## 9. Requirements and Architecture Documentation

The repository includes supporting documentation covering:

- Project requirements and scope.
- Requirements traceability.
- Application architecture.
- Object-oriented design.
- Data-structure decisions.
- Algorithm complexity.
- Performance and optimization analysis.
- Quality assurance and testing.
- Known limitations and future improvements.

These documents provide additional information about the design and development of CyberTrack.

## 10. Known Limitations

CyberTrack is an academic console-based application and has some limitations:

- Incident data is stored in memory and is not saved after the application closes.
- The application does not currently include user authentication or authorization.
- It does not provide a graphical user interface.
- The binary search implementation requires sorted input and performs validation.
- The binary search tree may become unbalanced depending on insertion order.
- The application is not intended to be used as a production cybersecurity platform.

## 11. Future Improvements

Possible future improvements include:

- Database integration for permanent incident storage.
- User authentication and role-based access.
- A graphical user interface.
- Improved reporting and incident analytics.
- More advanced network visualization.
- Additional security and data-protection features.
- Further optimization of data structures and algorithms.

## 12. Responsible AI Disclosure

ChatGPT was used as a learning and planning tool during this project. It helped me understand project requirements, organize the development process, and better understand the data structures and algorithms used in CyberTrack. It also assisted with organizing and drafting project documentation and the final technical report.

## 13. Author

**Waeil Al Hinai**  
CSC 223 — Progressive Software Development Project

**Project:** CyberTrack — Cybersecurity Incident Management System

---

**End of README**