# Milestone 10 – Performance and Optimization Analysis

## 1. Purpose

This analysis reviews the performance experiments completed in earlier CyberTrack milestones. The experiments compare alternative algorithms and data structures using increasing input sizes and repeated trials.

The goal is to identify which implementations should remain in the final release.

## 2. Search and Sorting Results

The search and sorting experiment tested five input sizes: 100, 500, 1,000, 2,000, and 3,000 incidents. Each condition used three trials.

### Average execution times

All values are in nanoseconds.

| Input Size | Sequential Search (Missing) | Binary Search (Missing) | Selection Sort (Random) | Merge Sort (Random) |
|---:|---:|---:|---:|---:|
| 100 | 23,833.33 | 45,766.67 | 3,744,266.67 | 435,533.33 |
| 500 | 46,366.67 | 86,400.00 | 16,187,033.33 | 659,466.67 |
| 1,000 | 94,766.67 | 152,400.00 | 22,278,766.67 | 955,900.00 |
| 2,000 | 215,933.33 | 423,400.00 | 43,290,233.33 | 773,166.67 |
| 3,000 | 288,666.67 | 472,133.33 | 92,530,733.33 | 978,933.33 |

### Interpretation

Merge sort was substantially faster than selection sort at every tested input size. Its performance advantage became especially clear as the number of incidents increased.

Sequential search was faster than the current binary-search method in this experiment. The binary-search implementation validates that the input is sorted before searching, adding an O(n) validation cost.

The results support using merge sort for general sorting and retaining sequential search for small or unsorted collections. Binary search remains useful when sorted input is already available without repeated validation.

## 3. Priority Processing

The priority-processing experiment compared a Java PriorityQueue with an unsorted ArrayList at five input sizes: 100, 250, 500, 750, and 1,000 entries. Each size was measured in three trials.

The experiment measured insertion, repeated inspection of the next item, removal, and a complete workload.

The PriorityQueue performed particularly well for repeated priority inspection and removal. Its heap structure keeps the next priority item available at the root. An unsorted ArrayList must scan its entries to identify the next highest-priority incident.

### Complexity comparison

| Operation | PriorityQueue | Unsorted ArrayList |
|---|---|---|
| Insertion | O(log n) | O(1) amortized |
| Inspect next priority | O(1) | O(n) |
| Remove highest priority | O(log n) | O(n) |
| Process all entries | O(n log n) | O(n²) |

The PriorityQueue should remain in CyberTrack because it supports urgent incident processing. It supplements the FIFO queue rather than replacing it.

## 4. Graph Traversal

The graph experiment tested BFS and DFS using an adjacency-list graph.

Five graph sizes were tested: 100, 250, 500, 750, and 1,000 vertices. Both sparse and dense graphs were measured, with three trials for each algorithm and condition.

The experiment used the same graph instance to measure BFS and DFS within each trial.

Dense graph results at 1,000 vertices were:

- BFS: 3.3024 ms average.
- DFS: 2.3862 ms average.

Dense graphs generally required more traversal time because they contained more edges to examine. Sparse graph measurements were generally lower, although some results did not increase consistently because of runtime variation.

Both traversal algorithms should remain available because they support different graph exploration workflows.

## 5. Optimization Decisions

| Component | Decision | Reason |
|---|---|---|
| ArrayList | Retain | Main incident collection and general iteration |
| HashMap | Retain | Efficient average-case ID lookup |
| Sequential Search | Retain | Useful for small or unsorted collections |
| Binary Search | Retain with limitation | Requires sorted input |
| Selection Sort | Retain for comparison | Educational implementation; slower for larger inputs |
| Merge Sort | Prefer | Better measured scaling than selection sort |
| Binary Search Tree | Retain with limitation | Supports ordered traversal but can become unbalanced |
| FIFO Queue | Retain | Preserves arrival-order processing |
| PriorityQueue | Retain | Efficient urgent incident processing |
| System Graph | Retain | Supports connectivity and traversal |

## 6. Experimental Limitations

Performance measurements depend on the computer, Java runtime, JVM warm-up, garbage collection, and background processes.

The experiments use repeated trials, but the results should be treated as observations rather than guaranteed execution times.

The binary-search measurements include sortedness validation. This means they measure the complete safe search method rather than only the binary-search loop.

## 7. Final Recommendation

The existing CyberTrack data structures should remain because each provides a different capability.

Merge sort is the preferred general sorting algorithm. HashMap is the preferred direct ID lookup structure. PriorityQueue supports urgent processing, while the FIFO queue preserves arrival order. The graph supports network connectivity analysis, and the tree provides ordered incident retrieval.

No existing component needs to be removed based on the available performance evidence.

## 8. Supporting Evidence

The following benchmark files should remain in the project `docs` folder:

- `CyberTrack_Performance_Averages.csv`
- `CyberTrack_Search_Performance.png`
- `CyberTrack_Sort_Performance.png`
- `CyberTrack_Priority_Performance.csv`
- `CyberTrack_Priority_Performance_Chart.png`
- `CyberTrack_Graph_Performance.csv`
- `CyberTrack_Graph_Performance_Chart.png`

These files preserve the measured results and visual evidence from the earlier milestones.