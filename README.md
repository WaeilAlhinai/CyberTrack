# Milestone 5 – Searching, Sorting, and Performance

## Overview

CyberTrack is a Java-based cybersecurity incident management application. This milestone adds searching and sorting algorithms to help users locate and organize cybersecurity incidents.

## Search Algorithms

CyberTrack implements two search algorithms:

- **Sequential Search:** Examines incidents one at a time until the requested incident ID is found.
- **Binary Search:** Searches incidents by ID using an ordered collection. The implementation validates the ordering before searching.

Both algorithms return the matching Incident object or null when no match is found.

## Sorting Algorithms

CyberTrack implements two sorting algorithms:

- **Selection Sort:** Organizes incidents by selecting the next highest-priority incident.
- **Merge Sort:** Uses divide-and-conquer to organize incidents efficiently.

Both algorithms use the same comparison rule:

1. Critical
2. High
3. Medium
4. Low

Incidents with equal severity are ordered by ID in ascending alphabetical order.

Both sorting algorithms operate on copies of the collection so the original incident data is preserved.

## Automated Testing

Automated tests are implemented using JUnit 5.

The tests cover:

- Sequential and binary searching
- First, middle, and last search positions
- Missing incidents
- Empty and single-element collections
- Duplicate search keys
- Invalid input
- Selection and merge sorting
- Different input arrangements
- Duplicate priorities
- Original collection preservation
- Equivalent sorting results

The test execution evidence for this milestone shows **23 tests passed**.

## Performance Experiment

The performance experiment compares both search algorithms and both sorting algorithms.

Input sizes:

- 100 incidents
- 500 incidents
- 1,000 incidents
- 2,000 incidents
- 3,000 incidents

Each condition was measured in three trials.

Performance evidence is stored in the `docs` folder:

- `CyberTrack_Search_Performance.png`
- `CyberTrack_Sort_Performance.png`
- `CyberTrack_Performance_Averages.csv`

## Complexity Summary

| Algorithm | Time Complexity |
|---|---|
| Sequential Search | O(n) |
| Binary Search | O(log n), excluding sortedness validation |
| Selection Sort | O(n²) |
| Merge Sort | O(n log n) |

The current binary search implementation performs an additional sortedness validation, which makes the complete operation O(n) in the worst case.

## Project Structure

- `src/main/java` – Application source code.
- `src/test/java` – Automated test classes.
- `docs` – Requirements, analysis, reports, and performance evidence.

## Running the Project

Open the project in IntelliJ IDEA using Java 21.

Run the `Main` class to start the CyberTrack application.

Run the JUnit test classes to execute the automated tests.

## Repository

GitHub: https://github.com/WaeilAlhinai/CyberTrack