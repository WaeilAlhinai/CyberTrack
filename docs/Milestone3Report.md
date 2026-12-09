
# CyberTrack – Milestone 3 Report

## 1. Milestone Overview
Milestone 3 introduces the first complete object-oriented domain model and sequential data layer for CyberTrack.

## 2. Domain Model
The project includes AffectedSystem, Incident, and IncidentSeverity. IncidentCollection manages the incident records.

An incident references one affected system and has one severity value. Multiple incidents can reference the same affected system.

## 3. Java Class Design
The classes use private attributes, constructors, accessors, validation, controlled updates, equality methods, and useful string representations.

Incident IDs and affected system IDs are immutable after construction.

## 4. Sequential Data Storage
CyberTrack uses an ArrayList of Incident objects.

The collection maintains insertion order and supports adding, retrieving, updating, removing, displaying, and summarizing incidents.

Duplicate incident IDs are rejected.

## 5. Application Integration
The console menu allows users to add, display, search, update, remove, and summarize incidents.

The application starts with sample incident records.

## 6. Automated Testing
Automated tests cover:
- Valid and invalid domain object construction.
- Object updates and equality.
- Adding incidents.
- Duplicate prevention.
- Retrieving existing and missing incidents.
- Accessing records by index.
- Updating records.
- Removing first, middle, and final records.
- Empty collection behavior.
- Severity summaries.
- Read-only collection access.
- Invalid input.

The final test results will be recorded after executing the test suite.

## 7. Complexity Analysis
The ArrayList provides O(1) index access and amortized O(1) insertion at the end. Searching by ID, updating by ID, removing by ID, and traversal require O(n) time.

The collection uses O(n) storage.

## 8. Baseline Integration
The Milestone 2 sequential search algorithm is retained and continues to operate on Incident objects.

IncidentCollection provides the larger storage component required for the new milestone.

## 9. Revision Summary
Milestone 3 expands the original baseline by introducing affected systems, severity enumeration, incident status, and a complete sequential collection.

The previous Milestone 1 and Milestone 2 documentation and baseline code are retained.

## 10. Conclusion
Milestone 3 establishes the object-oriented and sequential storage foundation for CyberTrack. The new design supports the current incident management requirements and provides a foundation for future data structures.
