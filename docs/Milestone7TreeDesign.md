# Milestone 7 – Tree Selection and Ordering Design

## 1. Selected Tree Structure

CyberTrack will use a custom Binary Search Tree (BST) to organize cybersecurity incidents by their unique incident IDs.

A BST is appropriate because it supports key-based retrieval and produces sorted output through inorder traversal.

## 2. Node Contents

Each node stores:
- An Incident object.
- A reference to its left child.
- A reference to its right child.

The tree stores references to existing Incident objects rather than creating independent copies.

## 3. Ordering Key

The incident ID is the primary ordering key.

IDs are trimmed and converted to lowercase before comparison. String comparison determines the position of each node.

- Smaller IDs are inserted into the left subtree.
- Larger IDs are inserted into the right subtree.
- Equal IDs are rejected.

Incident IDs cannot be changed through the tree component. This protects the ordering rule.

## 4. Duplicate and Invalid Values

Duplicate incident IDs are rejected. The existing incident is not replaced.

Null incidents and null or blank IDs are rejected with an appropriate exception.

Searching for an ID that does not exist returns null.

## 5. Relationship with Existing Structures

The BST supplements the existing ArrayList and HashMap.

- ArrayList remains the primary collection.
- HashMap provides fast average-case ID retrieval.
- BST provides ordered retrieval and traversal.

All three structures reference the same Incident objects.

## 6. Limitations

An ordinary BST does not automatically balance itself. Ascending or descending insertion can create a skewed tree, increasing search and insertion time.

The tree also requires additional memory for its nodes and child references.

## 7. Design Decision

The BST will remain a separate data structure integrated with IncidentCollection. This allows CyberTrack to provide sorted incident reports while preserving the existing collection and hash-based lookup functionality.