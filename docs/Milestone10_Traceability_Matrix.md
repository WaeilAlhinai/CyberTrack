
# CyberTrack – Milestone 10
## Final Requirements Traceability Matrix

**Project:** CyberTrack  
**Programming Language:** Java 21  
**Release:** Milestone 10 Release Candidate

---

## 1. Purpose

This document connects the functional and non-functional requirements of CyberTrack to their implementation files and testing evidence. It helps verify that the features developed throughout the previous milestones are included in the integrated application.

## 2. Functional Requirements

| ID | Requirement | Implementation | Source Files | Verification |
|---|---|---|---|---|
| FR-01 | Create, view, update, and remove incidents. | Incident management using an ArrayList. | Incident.java, AffectedSystem.java, IncidentCollection.java, Main.java | IncidentCollectionTest and manual testing |
| FR-02 | Process incidents in arrival order. | FIFO queue. | IncidentQueue.java, Main.java | IncidentQueueTest |
| FR-03 | Search for incidents using their IDs. | Sequential and binary search. | IncidentSearch.java, IncidentAlgorithms.java | IncidentSearchTest and IncidentAlgorithmsTest |
| FR-04 | Sort incidents by severity and identifier. | Selection sort and merge sort. | IncidentAlgorithms.java | IncidentAlgorithmsTest |
| FR-05 | Retrieve incidents efficiently by unique ID and reject duplicates. | HashMap lookup index. | IncidentCollection.java | IncidentCollectionTest |
| FR-06 | Organize incidents by identifier and support ordered traversal. | Binary Search Tree. | IncidentTree.java, IncidentCollection.java | IncidentTreeTest |
| FR-07 | Process incidents according to severity priority. | Priority queue with arrival-order tie handling. | PriorityIncidentQueue.java | PriorityIncidentQueueTest |
| FR-08 | Represent communication connections between affected systems. | Undirected graph. | SystemGraph.java, SystemGraphService.java | SystemGraphTest |
| FR-09 | Traverse connected systems and find paths. | Breadth-first search, depth-first search, and shortest-path search. | SystemGraph.java, SystemGraphService.java | SystemGraphTest |
| FR-10 | Provide access to the main application features through one execution pathway. | Integrated console menu. | Main.java | Manual integration testing |

## 3. Non-Functional Requirements

| ID | Requirement | Implementation | Verification |
|---|---|---|---|
| NFR-01 | Validate input and handle invalid values. | Input validation and exception handling. | Unit and boundary tests |
| NFR-02 | Handle empty collections and queues safely. | Empty-state checks in collection and queue operations. | Unit tests |
| NFR-03 | Maintain consistency between the primary collection and indexes. | Synchronization of ArrayList, HashMap, and Binary Search Tree. | IncidentCollectionTest and IncidentTreeTest |
| NFR-04 | Maintain readable and maintainable code. | Separate classes for domain objects, algorithms, data structures, and services. | Code review |
| NFR-05 | Evaluate data-structure and algorithm performance. | Benchmark programs and performance experiments. | Raw benchmark data, charts, and analysis |
| NFR-06 | Support automated regression testing. | JUnit test classes. | Complete test-suite execution |

## 4. Implementation and Test Evidence

The project includes the following automated test classes:

- AffectedSystemTest.java
- IncidentAlgorithmsTest.java
- IncidentCollectionTest.java
- IncidentQueueTest.java
- IncidentSearchTest.java
- IncidentTreeTest.java
- PriorityIncidentQueueTest.java
- SystemGraphTest.java

Previous milestone reports documented successful test runs, including:

- 23 passing algorithm tests in Milestone 5.
- 32 passing collection tests in Milestone 6.
- 104 passing tests in the Milestone 7 report.
- 119 passing tests in the Milestone 8 report.

The complete test suite must be executed again against the final integrated release candidate to confirm the final result.

## 5. Manual Integration Verification

The revised Main.java was compiled and launched successfully.

The following operations were manually tested:

| Feature | Result |
|---|---|
| Display all incidents | Passed |
| Search by incident ID | Passed |
| Update incident details | Passed |
| Remove an incident | Passed |
| Display incident summary | Passed |
| Add incident to FIFO queue | Passed |
| View FIFO queue | Passed |
| Peek next FIFO incident | Passed |
| Process FIFO incident | Passed |
| Submit incident to priority queue | Passed |
| View priority queue | Passed |

Additional graph, invalid-input, and complete regression tests remain part of final release verification.

## 6. Conclusion

CyberTrack integrates multiple data structures and algorithms to support incident management, searching, sorting, associative retrieval, hierarchical organization, priority processing, and network connectivity.

The requirements in this matrix are linked to their implementation classes and available test evidence. Final release approval depends on completing the remaining integration checks, running the full automated test suite, and verifying the release documentation.
