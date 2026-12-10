# CyberTrack – Milestone 5 Performance Analysis

## 1. Introduction

This experiment compares the performance of two searching algorithms and two sorting algorithms implemented in CyberTrack.

The searching algorithms are sequential search and binary search. The sorting algorithms are selection sort and merge sort.

The purpose of the experiment is to evaluate how each algorithm performs as the number of cybersecurity incidents increases and to determine which algorithms are most appropriate for the project.

## 2. Experimental Setup

The experiment used five input sizes:

- 100 incidents
- 500 incidents
- 1,000 incidents
- 2,000 incidents
- 3,000 incidents

Each condition was executed three times. Execution time was measured in nanoseconds.

The search experiment included four conditions:

- Beginning: target located near the beginning.
- Middle: target located near the middle.
- End: target located at the end.
- Missing: target does not exist.

The sorting experiment used three input types:

- Random input
- Already sorted input
- Reverse-sorted input

Both sorting algorithms used equivalent copies of the same datasets.

## 3. Search Performance Results

The following table shows the average execution times for searches where the target was missing.

| Input Size | Sequential Search (ns) | Binary Search (ns) |
|---:|---:|---:|
| 100 | 23,833.33 | 45,766.67 |
| 500 | 46,366.67 | 86,400.00 |
| 1,000 | 94,766.67 | 152,400.00 |
| 2,000 | 215,933.33 | 423,400.00 |
| 3,000 | 288,666.67 | 472,133.33 |

The results show that sequential search was faster than the current binary search implementation in this experiment.

One important reason is that the binary search implementation checks whether the collection is sorted before performing the search. This validation adds additional processing time.

The binary search algorithm itself has a logarithmic search complexity when the collection is already correctly ordered. However, including a full sortedness check makes the complete operation O(n) in the worst case.

The search performance chart is included in the project documentation.

## 4. Sorting Performance Results

The following table shows average execution times for random input.

| Input Size | Selection Sort (ns) | Merge Sort (ns) |
|---:|---:|---:|
| 100 | 3,744,266.67 | 435,533.33 |
| 500 | 16,187,033.33 | 659,466.67 |
| 1,000 | 22,278,766.67 | 955,900.00 |
| 2,000 | 43,290,233.33 | 773,166.67 |
| 3,000 | 92,530,733.33 | 978,933.33 |

Merge sort performed substantially better than selection sort across the tested input sizes.

The same general advantage was observed with already sorted and reverse-sorted input.

Selection sort becomes increasingly expensive as the collection grows because it repeatedly searches for the next smallest element. Merge sort divides the collection into smaller sections and combines them in order, allowing it to handle larger datasets more efficiently.

The sorting performance chart is included in the project documentation.

## 5. Theoretical Complexity Analysis

### Sequential Search

- Best case: O(1)
- Average case: O(n)
- Worst case: O(n)
- Auxiliary space: O(1)

Sequential search examines records one at a time until a match is found or the collection ends.

### Binary Search

- Best case: O(1)
- Average case: O(log n)
- Worst case: O(log n)
- Auxiliary space: O(1)

Binary search repeatedly divides the search range in half. It requires the records to be sorted by the same key and comparison rule.

The current implementation also validates sorted order before searching. Therefore, the complete operation has O(n) worst-case time when this validation is included.

### Selection Sort

- Best case: O(n²)
- Average case: O(n²)
- Worst case: O(n²)
- Auxiliary space: O(n) for the copied result collection.
- Stability: Not guaranteed.

Selection sort repeatedly selects the highest-priority remaining incident and places it in the next position.

### Merge Sort

- Best case: O(n log n)
- Average case: O(n log n)
- Worst case: O(n log n)
- Auxiliary space: O(n)
- Stability: Stable with the implemented comparison rule.

Merge sort divides the collection into smaller sections and merges them according to the same priority comparison rule.

Both sorting methods work on copies of the original collection, preserving the original incident data.

## 6. Comparison Rule

CyberTrack uses the following ordering:

1. Critical incidents first.
2. High incidents second.
3. Medium incidents third.
4. Low incidents last.
5. Incidents with equal severity are ordered by ID in ascending alphabetical order.

This comparison rule is shared by both sorting algorithms, allowing their results to be compared fairly.

## 7. Interpretation and Limitations

The experiment demonstrates that algorithm performance changes as the input size increases.

Sequential search performed well in the measured missing-target condition. Binary search was slower in the current implementation because sortedness validation adds extra work before the search begins.

Merge sort consistently outperformed selection sort. Its advantage became especially clear as the number of incidents increased.

Some execution times varied between trials. This can happen because of Java runtime behavior, system activity, and the small duration of individual operations.

The experiment has several limitations:

- Only five input sizes were evaluated.
- Three trials were performed for each condition.
- Execution time can vary between runs.
- The binary search measurements include sortedness validation.
- The search chart focuses on the missing-target condition.
- The sorting chart focuses on random input.

The measurements should therefore be interpreted as results from this implementation and environment, not as universal execution times.

## 8. Project Recommendation

Merge sort is recommended as CyberTrack's primary sorting algorithm because it performed considerably better than selection sort and provides O(n log n) time complexity.

Sequential search remains useful for small or unsorted collections because it is simple and does not require an ordered dataset.

Binary search is recommended when the incident collection is already sorted by ID. To benefit from its O(log n) search performance, sortedness should be maintained or validated separately rather than scanning the collection before every search.

These choices provide a balance between correctness, performance, readability, and maintainability.

## 9. Conclusion

The experiment successfully compared sequential search, binary search, selection sort, and merge sort using cybersecurity incident records.

The results showed that merge sort was significantly faster than selection sort. Sequential search was faster than the current binary search implementation under the measured conditions because of the additional sortedness validation.

The theoretical analysis and experimental measurements support using merge sort for incident ordering and selecting the appropriate search algorithm based on whether the collection is already sorted.

## 10. Supporting Evidence

The following files are included in the project documentation:

- CyberTrack_Search_Performance.png
- CyberTrack_Sort_Performance.png
- CyberTrack_Performance_Averages.csv

These files provide visual and numerical evidence supporting the experiment and its conclusions.