
# CyberTrack – Milestone 3 Design and Complexity Analysis

## 1. Sequential Structure Selection
CyberTrack uses Java ArrayList as its primary sequential collection.

The collection stores Incident objects and maintains their insertion order.

ArrayList is appropriate because CyberTrack needs to add, retrieve, update, remove, and traverse incidents. It also supports direct access by index.

## 2. Structure Limitations
Searching by incident ID requires examining records sequentially. Removing an element may require shifting later elements. ArrayList also uses additional memory when its internal capacity grows.

A HashMap may be introduced in a later milestone to improve identifier-based searching.

## 3. Complexity Analysis

Let n represent the number of incidents stored in the collection.

| Operation | Time Complexity | Explanation |
|---|---|---|
| Add | O(1) amortized | ArrayList adds at the end; resizing can occasionally require O(n). |
| Retrieve by index | O(1) | ArrayList provides direct index access. |
| Search by ID | O(n) | The collection may examine every incident. |
| Update by ID | O(n) | Searching takes O(n); changing the located object takes O(1). |
| Remove by ID | O(n) | Searching and shifting elements may take O(n). |
| Traverse | O(n) | Every incident is processed once. |
| Count by severity | O(n) | Every incident is checked. |

## 4. Best and Worst Cases

### Add
- Best case: O(1).
- Worst case: O(n) when resizing is required.

### Search
- Best case: O(1) when the first record matches.
- Worst case: O(n) when the last record matches or no record exists.

### Remove
- Best case: O(1) when the final element is removed and its location is known.
- Worst case: O(n) due to searching and shifting elements.

### Traversal
- Best case: O(n).
- Worst case: O(n).

## 5. Space Complexity
The collection requires O(n) space to store n incidents.

The search, update, and traversal methods use O(1) auxiliary space, excluding returned strings and existing stored objects.

## 6. Domain Design Analysis
AffectedSystem represents a system affected by cybersecurity activity. Incident represents an event and its current state. IncidentSeverity restricts severity values to approved choices. IncidentCollection manages storage and operations.

Encapsulation protects identifiers and required fields from invalid changes.

## 7. Baseline Comparison
The Milestone 2 sequential search algorithm is retained. IncidentSearch continues to search a List of Incident objects by ID.

The new IncidentCollection adds integrated storage and management operations. Both approaches use sequential searching, so identifier lookup remains O(n).

## 8. Future Improvements
A future milestone may introduce a HashMap to improve searches by incident ID while retaining the ArrayList for ordered traversal.
