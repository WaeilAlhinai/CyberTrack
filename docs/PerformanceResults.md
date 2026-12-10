# CyberTrack – Performance Experiment Results

## 1. Experiment Overview

This experiment evaluates the performance of the searching and sorting algorithms implemented in CyberTrack.

The searching experiment compares sequential search and binary search. The sorting experiment compares selection sort and merge sort.

The purpose is to understand how each algorithm performs as the number of cybersecurity incidents increases.

## 2. Testing Environment

- Programming language: Java
- Runtime: Java 21
- Dataset sizes: 100, 500, 1,000, 2,000, and 3,000 incidents
- Trials: 3 per condition
- Time measurement: Nanoseconds
- Data type: CyberTrack Incident objects

## 3. Search Experiment

### Algorithms Compared

**Sequential Search**

Examines incidents one at a time until the requested incident ID is found or the collection ends.

- Best case: O(1)
- Average case: O(n)
- Worst case: O(n)
- Auxiliary space: O(1)

**Binary Search**

Searches an incident collection ordered by incident ID by repeatedly dividing the search range in half.

- Best case: O(1)
- Average case: O(log n)
- Worst case: O(log n)
- Auxiliary space: O(1)

Binary search requires the collection to be ordered by the same ID comparison rule used during searching.

### Search Conditions

The following conditions were measured:

1. Beginning: The target is the first incident.
2. Middle: The target is near the middle.
3. End: The target is the final incident.
4. Missing: The requested ID does not exist.

### Search Results and Interpretation

The measurements show that sequential search can be very fast when the target is near the beginning of the collection.

As the collection grows, sequential search generally requires more work for middle, final, and missing targets.

Binary search is theoretically more efficient for larger sorted collections. However, the current implementation validates the ordering of the collection before searching. This validation adds overhead to the measured binary-search time.

The first measurements also show unusually high execution times in some conditions, which may be caused by Java runtime warm-up.

Therefore, these initial results should be treated as preliminary measurements rather than a definitive comparison of isolated search algorithm performance.

## 4. Sorting Experiment

### Algorithms Compared

**Selection Sort**

Repeatedly finds the next smallest element according to the project's comparison rule and places it in the correct position.

- Best case: O(n²)
- Average case: O(n²)
- Worst case: O(n²)
- Auxiliary space: O(1) for the sorting procedure itself
- Stability: Not stable

**Merge Sort**

Divides the collection into smaller sections, sorts those sections, and merges them into the final ordered collection.

- Best case: O(n log n)
- Average case: O(n log n)
- Worst case: O(n log n)
- Auxiliary space: O(n)
- Stability: Stable

### Sort Conditions

The algorithms were compared using:

1. Random input.
2. Already sorted input.
3. Reverse-sorted input.

Both algorithms use the same incident priority comparison rule:

- Critical incidents first.
- High incidents second.
- Medium incidents third.
- Low incidents last.
- Incident ID in ascending order when priorities are equal.

Both algorithms operate on copies of the input collection, preserving the original dataset.

### Sorting Results and Interpretation

The measurements show that merge sort consistently performs faster than selection sort across the tested dataset sizes.

The difference becomes especially noticeable as the dataset grows.

Selection sort requires approximately quadratic work, while merge sort has a more efficient O(n log n) time complexity.

The input ordering had some effect on measured execution times, but selection sort remained considerably slower overall.

Merge sort is therefore the stronger choice for sorting larger incident collections.

## 5. Performance Comparison

| Component | Algorithm | Expected Complexity | Observed Result |
|---|---|---|---|
| Search | Sequential Search | O(n) | Effective for small collections and early matches |
| Search | Binary Search | O(log n) | Ordering validation adds measurement overhead |
| Sort | Selection Sort | O(n²) | Slower as collection size increases |
| Sort | Merge Sort | O(n log n) | Consistently faster in the experiment |

## 6. Experimental Limitations

The initial experiment has several limitations:

- The measurements were collected without dedicated JVM warm-up trials.
- Java runtime activity may affect the first measured execution.
- Binary search includes collection-order validation in its measured time.
- Execution times can vary due to background processes and runtime conditions.
- The experiment uses simulated incident records rather than production cybersecurity data.
- Only three trials were performed for each condition.

These limitations should be considered when interpreting the measurements.

## 7. Project Recommendation

For CyberTrack, sequential search remains a simple and readable option for small collections.

Binary search is recommended when incident records are already sorted by ID and repeated searches are required. Its ordering requirement must be maintained.

Merge sort is recommended as the primary sorting algorithm because it provides better scalability than selection sort.

Selection sort remains useful as a simpler comparison algorithm for demonstrating the difference between quadratic and more efficient sorting approaches.

## 8. Conclusion

The experiment demonstrates the importance of selecting appropriate algorithms for CyberTrack.

Sequential search is straightforward and useful for small collections, while binary search offers better theoretical search efficiency when its ordering requirement is satisfied.

The sorting experiment clearly demonstrates that merge sort scales better than selection sort as the number of incidents increases.

These results support using binary search on appropriately ordered incident data and merge sort for organizing larger incident collections.

The raw measurements collected during the experiment should be retained as supporting evidence. The final performance charts should be generated from the recorded measurements.