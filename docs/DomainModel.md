
# CyberTrack – Milestone 3 Domain Model

## 1. Domain Overview
CyberTrack manages cybersecurity incidents and the systems affected by those incidents.

## 2. Domain Classes

### AffectedSystem
**Responsibility:** Represents a computer, server, or other system affected by an incident.

Attributes:
- systemId
- name
- systemType
- owner

Operations:
- updateDetails()
- getSystemId()
- getName()
- getSystemType()
- getOwner()

Validation:
- All required fields must contain values.
- The system ID cannot be changed after construction.

### Incident
**Responsibility:** Represents a cybersecurity incident.

Attributes:
- id
- title
- type
- severity
- description
- affectedSystem
- status

Operations:
- updateDetails()
- updateStatus()
- getId()
- getSeverity()
- getAffectedSystem()

Validation:
- Required text fields cannot be empty.
- Severity and affected system cannot be null.
- Status must be OPEN, IN_PROGRESS, or RESOLVED.
- The incident ID cannot be changed after construction.

### IncidentSeverity
**Responsibility:** Defines the allowed incident severity levels.

Values:
- CRITICAL
- HIGH
- MEDIUM
- LOW

### IncidentCollection
**Responsibility:** Stores and manages incident objects using an ArrayList.

Operations:
- addIncident()
- getById()
- getAt()
- updateIncident()
- removeIncident()
- displayAll()
- countBySeverity()
- size()

## 3. Relationships
- One AffectedSystem can be referenced by multiple Incident objects.
- Each Incident references one AffectedSystem.
- Each Incident has one IncidentSeverity value.
- IncidentCollection stores zero or more Incident objects.

## 4. Class Diagram

```mermaid
classDiagram
    class AffectedSystem {
        -String systemId
        -String name
        -String systemType
        -String owner
        +updateDetails()
    }

    class Incident {
        -String id
        -String title
        -String type
        -IncidentSeverity severity
        -String description
        -AffectedSystem affectedSystem
        -String status
        +updateDetails()
        +updateStatus()
    }

    class IncidentSeverity {
        <<enumeration>>
        CRITICAL
        HIGH
        MEDIUM
        LOW
    }

    class IncidentCollection {
        -ArrayList~Incident~ incidents
        +addIncident()
        +getById()
        +getAt()
        +updateIncident()
        +removeIncident()
        +displayAll()
        +countBySeverity()
    }

    AffectedSystem "1" <-- "0..*" Incident : affects
    IncidentSeverity "1" <-- "0..*" Incident : severity
    IncidentCollection "1" o-- "0..*" Incident : stores
```

## 5. Requirement Traceability

| Class | Requirement Supported |
|---|---|
| Incident | FR-01, FR-03, FR-07 |
| AffectedSystem | FR-01 |
| IncidentSeverity | FR-05, FR-07 |
| IncidentCollection | FR-01, FR-02, FR-03, FR-06, FR-08 |

## 6. Encapsulation
All instance variables are private. Access is provided through getters and controlled update methods. Incident and system identifiers are final to protect identity.

## 7. Design Decisions
The design separates incident information, affected system information, severity values, and collection operations. This keeps each class focused and supports future expansion.
