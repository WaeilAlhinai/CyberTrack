
# Milestone 8 – Priority Queue Selection and Design

## Selected Structure

CyberTrack uses Java's PriorityQueue to organize pending cybersecurity incidents by priority.

## Selection Rationale

A priority queue is appropriate because urgent cybersecurity incidents should be processed before routine incidents.

Unlike a regular FIFO queue, a priority queue selects the next incident according to its priority rather than insertion order alone.

Java's PriorityQueue uses a heap-based implementation.

## Priority Ordering Rule

Incidents are ordered using the following rules:

1. Higher severity is processed first.
2. If severity is equal, the incident submitted earlier is processed first.
3. If severity and submission sequence are equal, the incident ID is compared alphabetically.

This creates deterministic and fair processing order.

## Heap Entry Contents

Each priority entry contains:

- The Incident object.
- A numeric severity priority.
- A submission sequence number.
- The incident ID used as a final tie-breaker.

The entry retains a reference to the original Incident object.

## Severity Comparison

Severity values are converted into numeric ranks using an explicit comparison rule. Higher numeric ranks represent more urgent incidents.

The comparator orders these ranks in descending order.

## Duplicate Handling

An incident that is already pending shall not be inserted again. Incident IDs are used to identify duplicate submissions.

## Invalid and Empty Values

Null incidents and invalid incident IDs are rejected.

When the queue is empty, inspection and removal return no result.

## Priority Updates

Priority values must not be changed in a way that leaves an entry incorrectly positioned in the heap.

To update an incident's priority, the existing entry is removed and reinserted using the updated severity while preserving its original submission sequence.

## Relationship to Existing Structures

The priority queue supplements CyberTrack's existing ArrayList, HashMap, Binary Search Tree, and FIFO workflow.

The existing incident collection remains the authoritative source of incident objects.

The priority queue stores references to those objects and provides priority-based processing.

## Heap Invariants

- The highest-priority entry is always at the root.
- Every parent has priority equal to or greater than its children under the defined ordering.
- The logical queue size matches the number of pending entries.
- Duplicate incident IDs are not allowed.
- Removing an entry does not lose other pending incidents.
- Equal-priority entries follow the documented tie-breaking rules.

## Limitations

A priority queue does not provide fully sorted iteration. Its root is the next item to process, but the remaining entries are only partially ordered.

Arbitrary removal and membership checks can take linear time.

Continuous arrival of urgent incidents may delay lower-priority incidents. CyberTrack preserves arrival order among equal-severity incidents, but does not currently implement priority aging.
