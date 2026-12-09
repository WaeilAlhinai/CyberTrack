# CyberTrack – Baseline Algorithm Analysis

## 1. Requirement Supported
The algorithm supports FR-03: Search by ID. It allows users to locate a cybersecurity incident using its unique identifier.

## 2. Input
- A list of registered incidents.
- A target incident ID entered by the user.

## 3. Expected Output
- The matching incident if the ID exists.
- A null result if no matching incident is found.
- An exception if the incident list or target ID is invalid.

## 4. Assumptions
- Incident IDs are unique.
- IDs are compared without case sensitivity.
- The incident list may contain multiple records.
- The records are stored in memory.

## 5. Main Processing Steps
1. Validate the incident list.
2. Validate the target ID.
3. Examine incidents one at a time.
4. Compare each incident ID with the target ID.
5. Return the matching incident or null if no match exists.

## 6. Successful Completion
The algorithm successfully completes when it returns the matching incident or confirms that no matching incident exists.

## 7. Possible Failure Conditions
- Null incident list.
- Empty or null target ID.
- Target ID does not exist.
- Null records inside the collection are skipped.

## 8. Pseudocode

ALGORITHM searchById(incidents, targetId)

IF incidents is null
THROW invalid input exception
END IF

IF targetId is null OR targetId is empty
THROW invalid input exception
END IF

FOR each incident IN incidents
IF incident is not null AND incident.id equals targetId
RETURN incident
END IF
END FOR

RETURN null

END ALGORITHM

## 9. Complexity Analysis

Let n represent the number of incidents in the collection.

**Primary operation:** Comparing an incident ID with the target ID.

**Best Case: O(1)**

The target incident is the first record examined. Only one comparison is needed.

**Average Case: O(n)**

The algorithm may examine approximately half the collection before finding the target, assuming the target is equally likely to appear at any position.

**Worst Case: O(n)**

The target is the last record or does not exist. All n records must be examined.

**Auxiliary Space: O(1)**

The algorithm uses a constant amount of additional memory and does not create another collection.

## 10. Conclusion

Sequential searching provides a simple and understandable baseline for CyberTrack. Its worst-case time complexity is O(n), making it suitable for the initial implementation. Later milestones can compare this approach with more efficient searching techniques such as HashMap lookup.