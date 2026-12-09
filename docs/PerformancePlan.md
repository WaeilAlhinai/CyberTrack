# CyberTrack – Performance Measurement Plan

## 1. Performance Question

How does sequential searching perform as the number of cybersecurity incidents increases, and how does it compare with future searching algorithms?

## 2. Input Size

Let n represent the total number of incident records stored in the collection.

## 3. Dataset Sizes

The following input sizes will be used:

- 100 incidents
- 1,000 incidents
- 5,000 incidents
- 10,000 incidents
- 50,000 incidents

## 4. Dataset Characteristics

Datasets will contain randomly generated incident records with unique IDs.

The datasets will be tested using:
- A target located at the beginning.
- A target located near the middle.
- A target located at the end.
- A target that does not exist.

This will help evaluate different search conditions.

## 5. Measured Quantity

The primary measurement will be the number of ID comparisons performed by the sequential search algorithm.

Execution time may also be recorded in milliseconds for additional comparison.

## 6. Repeated Trials

Each input size will be tested three times under the same conditions.

The average execution time will be calculated from the three trials. Comparison counts will also be recorded.

## 7. Controlled Conditions

- Use the same computer and Java version.
- Use the same search algorithm.
- Generate datasets consistently.
- Keep incident IDs unique.
- Use the same target positions across comparisons.
- Avoid unrelated background processes when measuring execution time.

## 8. Expected Pattern

Sequential searching is expected to require more comparisons as the dataset grows.

Best-case searching requires one comparison, while worst-case searching requires n comparisons.

The expected worst-case time complexity is O(n).

## 9. Result Format

Measurements will be recorded in tables containing input size, trial results, average execution time, comparison count, and observations.

## 10. Conclusion

This measurement plan provides a repeatable way to evaluate the baseline sequential search algorithm. The results will serve as a reference for comparing future data structures and searching algorithms, including HashMap-based searching.