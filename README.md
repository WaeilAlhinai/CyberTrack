# CyberTrack

## Overview

CyberTrack is a Java-based incident management application designed to organize, search, prioritize, and track cybersecurity incidents.

The application demonstrates several data structures and algorithms through an interactive console menu.

## Features

- Create, view, update, search, and remove incidents.
- Store and retrieve incidents using an ArrayList and HashMap.
- Search incidents using sequential and binary search.
- Sort incidents using selection sort and merge sort.
- Process incidents using a FIFO queue.
- Prioritize incidents using a priority queue.
- Organize incidents using a binary search tree.
- Represent affected computer systems using an undirected graph.
- Traverse network connections using BFS and DFS.
- Find shortest paths between connected systems.

## Technologies

- Java 21
- IntelliJ IDEA
- JUnit 5

## Project Structure

```text
CyberTrack/
├── src/
│   ├── main/
│   │   └── java/
│   └── test/
│       └── java/
├── docs/
│   ├── Milestone10_Traceability_Matrix.md
│   ├── Milestone10_Architecture_Design.md
│   ├── Milestone10_Performance_Analysis.md
│   └── Milestone10_Quality_Review.md
└── README.md
```

## Requirements

- Java Development Kit (JDK) 21 or later.
- IntelliJ IDEA or another Java IDE.
- JUnit 5 configured for running automated tests.

## How to Run

1. Open the CyberTrack project in IntelliJ IDEA.
2. Make sure the project SDK is set to Java 21.
3. Open `Main.java` under `src/main/java`.
4. Right-click inside the file.
5. Select **Run 'Main.main()'**.
6. Follow the console menu to use the application.

## How to Run Tests

1. Open the `src/test/java` folder.
2. Make sure JUnit 5 is configured.
3. Right-click the test folder.
4. Select **Run 'All Tests'**.

Individual test classes can also be run separately.

## Documentation

Additional project documentation is available in the `docs` folder:

- Requirements traceability matrix.
- Architecture and data-structure decisions.
- Performance analysis and optimization evidence.
- Quality, security, reliability, and known limitations review.

## Testing

The project includes automated tests from previous milestones and 12 additional release-focused integration tests.

All 12 new release-focused tests passed.

The complete test suite should be run before the final release.

## Known Limitations

- Application data is not permanently stored after closing the program.
- User authentication and authorization are not implemented.
- Queue synchronization and incident status consistency have documented improvement opportunities.
- An unbalanced binary search tree can reduce performance.

## Version

CyberTrack 1.0.0-rc1

This is a release candidate for the final project submission.

## AI Disclosure

AI assistance was used during development for programming guidance, debugging support, documentation preparation, and test development.