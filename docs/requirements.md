# CyberTrack – Requirements Specification

## 1. Project Overview
CyberTrack is a Java-based cybersecurity incident management application designed to help users register, view, search, organize, and prioritize cybersecurity incidents.

## 2. Functional Requirements

| ID | Requirement | Description | Verification |
|---|---|---|---|
| FR-01 | Register Incident | Users can create incidents with an ID, title, type, severity, and description. | Register an incident and verify its details. |
| FR-02 | View Incidents | Users can display all registered incidents. | Add multiple incidents and display them. |
| FR-03 | Search by ID | Users can search for an incident using its unique ID. | Search for an existing incident. |
| FR-04 | Search by Type | Users can find incidents using their type. | Search using an incident type. |
| FR-05 | Search by Severity | Users can find incidents using severity levels. | Search using a severity level. |
| FR-06 | Sort Incidents | Users can organize incidents by date or priority. | Verify the resulting order. |
| FR-07 | Prioritize Incidents | The system can identify and prioritize critical incidents. | Compare incidents with different severity levels. |
| FR-08 | Manage Incoming Incidents | The system can maintain incoming incidents for processing. | Add incidents and verify their processing order. |

## 3. Quality and Technical Requirements

| ID | Requirement | Description | Verification |
|---|---|---|---|
| QR-01 | Correctness | All operations must produce accurate results. | Execute automated tests. |
| QR-02 | Input Validation | Invalid IDs, missing required fields, and invalid severity values must be rejected. | Submit invalid inputs. |
| QR-03 | Readability | Code must use meaningful names and organized classes and methods. | Review source code. |
| QR-04 | Compatibility | The application must compile and run using Java 21. | Compile and execute with JDK 21. |
| QR-05 | Maintainability | The application must support future features and data structures. | Review project organization and integration. |

## 4. Assumptions

1. CyberTrack is a console-based Java application.
2. The application uses simulated cybersecurity incident records.
3. Every incident must have a unique, non-empty ID.
4. Severity levels are Critical, High, Medium, and Low.
5. Incident records are initially stored in memory.
6. The application is designed for a small IT security team.

## 5. Baseline Algorithm Selection

The selected baseline operation is sequential incident searching by ID.

The algorithm examines each incident individually until it finds an incident matching the requested ID.

This operation supports FR-03 and provides a reference for comparison with a future HashMap-based search implementation.

