# CyberTrack – Search and Sort Requirements

## 1. Search Requirement

**FR-09 – Search Incidents by ID**

The application shall allow users to locate a cybersecurity incident using its unique incident ID. The system shall return the matching incident or display a clear not-found result when no matching incident exists. Searching shall not require the original collection to be sorted when sequential search is used. Binary search shall use data sorted by incident ID.

## 2. Sorting Requirement

**FR-10 – Sort Incidents by Priority**

The application shall allow users to display incidents in descending severity order: Critical, High, Medium, and Low. Incidents with equal severity shall be ordered by ascending incident ID. Both sorting algorithms shall produce equivalent results without changing the original collection.

## 3. Algorithm Traceability

| Algorithm | Requirement | Input | Expected Output |
|---|---|---|---|
| Sequential Search | FR-09 | Incident ID | Matching incident or not found |
| Binary Search | FR-09 | ID-sorted incident list and target ID | Matching incident or not found |
| Selection Sort | FR-10 | Incident collection | Incidents sorted by severity and ID |
| Merge Sort | FR-10 | Incident collection | Incidents sorted by severity and ID |

## 4. Search Rules

- Incident IDs are unique.
- ID comparisons are case-insensitive.
- Missing incidents return a null result.
- Binary search requires data sorted by incident ID.
- Invalid or null input is handled with a clear exception.

## 5. Sorting Rules

- Critical incidents appear before High, Medium, and Low incidents.
- Equal severity values are ordered by incident ID.
- Both algorithms use the same comparison rule.
- Sorting operates on copies so the original collection remains unchanged.

## 6. Verification

Automated tests will verify successful searches, missing values, empty collections, ordering, duplicate severity values, and equivalent sorting results.