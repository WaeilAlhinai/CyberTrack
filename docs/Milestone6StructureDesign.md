# CyberTrack – Milestone 6 Structure Selection and Key Design

## 1. Selected Data Structure

CyberTrack will use Java's built-in `HashMap<String, Incident>` to store and retrieve incidents using their unique IDs.

The HashMap will use the incident ID as the key and the Incident object as the value.

## 2. Reason for Selection

A HashMap is suitable because it provides efficient average-case insertion, retrieval, and removal using keys.

A Set would only store unique values without directly associating each incident ID with its complete Incident object. A HashMap is therefore a better choice for CyberTrack.

The built-in Java HashMap also handles collisions and resizing automatically, so a custom hash table is not necessary.

## 3. Key Design

- **Key:** Incident ID.
- **Key type:** String.
- **Value:** Incident object.
- **Uniqueness:** Every incident must have a unique ID.
- **Stability:** An incident ID must not change while the incident is stored in the HashMap.

Java String objects provide consistent `equals()` and `hashCode()` behavior, making them suitable HashMap keys.

## 4. Duplicate and Invalid Keys

- Duplicate IDs will be rejected.
- Null IDs will be rejected.
- Empty or blank IDs will be rejected.
- A missing ID will return no matching incident.
- Removing an incident will also remove its ID from the HashMap.

## 5. Relationship with the Existing Collection

The HashMap will supplement CyberTrack's existing primary incident collection rather than replace it.

The existing collection will remain the main storage for incidents. The HashMap will provide faster lookup by incident ID.

Both structures must remain synchronized when incidents are added or removed. They will reference the same Incident objects to prevent inconsistent records.

## 6. Expected Performance

HashMap operations such as insertion, retrieval, and removal have an average time complexity of O(1).

In the worst case, operations can take O(n), depending on collisions and other conditions.

This structure should improve incident retrieval compared with sequential searching, which takes O(n) time.