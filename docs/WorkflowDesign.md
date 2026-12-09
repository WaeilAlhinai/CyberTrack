# CyberTrack – Milestone 4 Workflow Design

## 1. Workflow Definition

The selected workflow is Pending Incident Processing. CyberTrack receives cybersecurity incidents and places them in a waiting queue until they can be reviewed.

This workflow supports FR-08: Manage Incoming Incidents.

The queue stores Incident objects. New incidents are added to the rear, and the oldest pending incident is removed from the front when processing begins.

## 2. Structure Selection

CyberTrack uses a Queue with First In, First Out (FIFO) behavior.

A queue is appropriate because incidents should be processed in the order they arrive. A stack is less suitable because it processes the newest incident first. A deque is unnecessary because this workflow does not require insertion or removal at both ends.

The queue has dynamic capacity. It does not have a fixed maximum size. Duplicate incident IDs are rejected.

## 3. Required Operations

- Enqueue: Add an incident to the rear.
- Peek: Inspect the next incident without removing it.
- Dequeue / Process: Remove and process the oldest incident.
- Size: Return the number of waiting incidents.
- Is Empty: Check whether the queue contains incidents.
- Clear: Remove all waiting incidents.
- Display: Return the incidents in processing order.

## 4. Collection Integration

The queue stores references to the same Incident objects managed by the Milestone 3 IncidentCollection. This prevents separate copies of an incident from becoming inconsistent.

When an incident is processed, its status changes to In Progress. The updated status is visible through the original domain object.

## 5. Structure Invariants

1. The queue size cannot be negative.
2. The front always represents the oldest pending incident.
3. New incidents are added at the rear.
4. Processing removes the front incident.
5. Duplicate incident IDs are not allowed.
6. An empty queue has no next incident to process.

## 6. Complexity Analysis

Let n represent the number of incidents waiting in the queue.

| Operation | Expected Complexity | Explanation |
|---|---|---|
| Enqueue | O(n) | The queue checks existing IDs to prevent duplicates before insertion. |
| Peek | O(1) | The front element is accessed directly. |
| Process / Dequeue | O(1) | The front element is removed directly. |
| Display | O(n) | Every waiting incident is traversed. |
| Size | O(1) | The queue maintains its size. |
| Is Empty | O(1) | The queue checks whether its size is zero. |

The queue uses O(n) space because it stores the waiting incidents. Its underlying ArrayDeque can grow dynamically.

## 7. Design Limitations

The queue handles arrival-order processing effectively. However, it does not automatically prioritize critical incidents. A future priority queue could support severity-based processing. The current queue provides a simple and reliable foundation for the application's workflow.

## 8. Baseline and Previous Milestones

The Milestone 2 sequential search remains available through IncidentSearch. The Milestone 3 domain model and IncidentCollection remain the primary storage layer. The new queue extends the application by managing the order in which pending incidents are processed.

## 9. Revision History

| Version | Description |
|---|---|
| 1.0 | Initial Milestone 4 workflow design. |