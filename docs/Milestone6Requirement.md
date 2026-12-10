# CyberTrack – Milestone 6 Requirement

## 1. Retrieval and Uniqueness Requirement

CyberTrack shall allow users to retrieve a service request (incident) using its unique incident ID through an associative data structure.

Each incident ID must be unique. When a new incident is added, the application shall reject the insertion if another incident already uses the same ID.

When a valid ID is provided, the application shall return the matching incident. If the ID does not exist, the application shall display a clear not-found message.

When an incident is removed, it shall also be removed from the associative lookup structure so that it cannot be retrieved afterward.

The application shall allow users to view the number of stored incidents and retrieve incidents efficiently by their IDs.

## 2. Duplicate and Missing-Key Behavior

- **Duplicate ID:** Reject the new incident and keep the existing incident unchanged.
- **Missing ID:** Return no result and display a not-found message.
- **Invalid or null ID:** Reject the input.
- **Removal:** Remove the incident from both the primary collection and the lookup structure.
- **Successful retrieval:** Return the incident associated with the requested ID.

## 3. Application Use

The associative structure will support faster incident retrieval in CyberTrack. It will supplement the existing incident collection and reduce the need to search through every incident individually.

## 4. Verification

The requirement will be verified through automated tests covering insertion, retrieval, duplicate IDs, missing IDs, invalid input, removal, size changes, and consistency between the associative structure and the primary incident collection.