
# CyberTrack – Milestone 10
## Optimization and Performance Analysis

## 1. Purpose

This document reviews the performance improvements made throughout CyberTrack. It compares data structures and algorithms, discusses their time complexity, and identifies the recommended implementations.

## 2. Search and Sorting Optimization

Milestone 5 compared sequential search, binary search, selection sort, and merge sort.

The experiment used five input sizes:

100, 500, 1,000, 2,000, and 3,000 incidents.

Three trials were recorded for each condition.

### Search Results – Missing Target

| Input Size | Sequential Search (ns) | Binary Search (ns) |
|---:|---:|---:|
| 100 | 23,833.33 | 45,766.67 |
| 500 | 46,366.67 | 86,400.00 |
| 1,000 | 94,766.67 | 152,400.00 |
| 2,000 | 215,933.33 | 423,400.00 |
| 3,000 | 288,666.67 | 472,133.33 |

The measured binary-search implementation includes sortedness validation. This adds overhead and explains why sequential search was faster in this experiment.

### Sorting Results

The experiment showed that merge sort was substantially faster than selection sort for random inputs at all tested sizes.

| Algorithm | Time Complexity | Decision |
|---|---|---|
| Selection Sort | O(n²) | Retain for comparison |
| Merge Sort | O(n log n) | Preferred sorting algorithm |

## 3. HashMap Optimization

Milestone 6 introduced a HashMap lookup index alongside the existing ArrayList.

The experiment compared HashMap retrieval with sequential search using successful and unsuccessful lookups.

Five input sizes and three trials per condition were used.

The report recorded the following sample averages:

| Input Size | Condition | HashMap (ns) | Sequential Search (ns) |
|---:|---|---:|---:|
| 100 | Success | 389 | 2,586 |
| 100 | Failure | 199 | 2,048 |
| 500 | Success | 86 | 5,264 |
| 500 | Failure | 78 | 1,006 |

The HashMap provides average O(1) lookup under normal hashing assumptions, while sequential search requires O(n) time.

The HashMap is therefore retained for direct incident retrieval.

## 4. Binary Search Tree Optimization

Milestone 7 evaluated the Binary Search Tree using different insertion orders and tree shapes.

| Operation | Balanced / Favorable | Worst Case |
|---|---|---|
| Insert | O(log n) | O(n) |
| Search | O(log n) | O(n) |
| Remove | O(log n) | O(n) |
| Traversal | O(n) | O(n) |
| Height Calculation | O(n) | O(n) |

The experiment showed that an ordinary Binary Search Tree can become skewed when records are inserted in sorted order.

The tree remains useful for ordered traversal, but it is not a replacement for the HashMap.

## 5. Priority Queue Optimization

Milestone 8 compared Java PriorityQueue with an unsorted ArrayList.

The experiment used five input sizes:

100, 250, 500, 750, and 1,000 incidents.

Three trials were recorded for each size.

| Operation | PriorityQueue | Unsorted ArrayList |
|---|---|---|
| Insertion | O(log n) | O(1) amortized |
| Inspect Next | O(1) | O(n) |
| Remove Highest Priority | O(log n) | O(n) |
| Process All | O(n log n) | O(n²) |

The PriorityQueue is recommended for urgent incident processing because it efficiently retrieves and removes the highest-priority incident.

**Measurement note:** The original Milestone 8 report describes the raw CSV experiment but does not include calculated timing averages. No timing values are invented here.

## 6. Performance Limitations

Performance measurements can vary because of:

- JVM warm-up and JIT compilation.
- Garbage collection.
- Operating system scheduling.
- Background applications.
- Differences in input arrangements.

The reported measurements describe the tested environment and should not be treated as guaranteed execution times.

## 7. Optimization Decisions

| Component | Decision | Reason |
|---|---|---|
| ArrayList | Retain | Primary incident collection |
| HashMap | Retain | Efficient ID-based retrieval |
| Sequential Search | Retain | Simple search for unsorted data |
| Binary Search | Retain with limitation | Requires sorted input |
| Selection Sort | Limit | Educational comparison |
| Merge Sort | Prefer | Better scalability for larger inputs |
| Binary Search Tree | Retain with limitation | Provides ordered traversal |
| FIFO Queue | Retain | Arrival-order processing |
| PriorityQueue | Retain | Efficient priority-based processing |
| Graph | Retain | Network connectivity and traversal |

## 8. Conclusion

CyberTrack uses different data structures because each one supports a separate requirement.

The HashMap improves direct incident retrieval, merge sort provides efficient ordering, the FIFO queue preserves arrival order, and the PriorityQueue supports urgency-based processing.

The Binary Search Tree provides ordered traversal, while the graph represents connections between affected systems.

These components are retained because they provide different benefits within the integrated application.
