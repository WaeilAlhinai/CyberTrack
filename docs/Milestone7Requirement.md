# Milestone 7 – Tree Functional Requirement

## Functional Requirement: Ordered Incident Retrieval

CyberTrack shall maintain its cybersecurity incidents in a Binary Search Tree (BST) ordered by each incident's unique ID.

### Stored Data
Each tree node shall store a reference to an existing `Incident` object. The incident ID shall be used as the ordering key.

### Ordering Rule
Incident IDs shall be trimmed and compared without regard to letter case. IDs that compare lower shall be placed in the left subtree, while IDs that compare higher shall be placed in the right subtree.

### Insertion Behavior
The application shall allow valid incidents to be inserted into the tree. The first incident shall become the root. Duplicate IDs shall be rejected without replacing the existing incident.

### Retrieval and Traversal
The application shall support retrieving an incident by ID, checking whether an ID exists, and displaying incidents in ascending ID order through inorder traversal.

The tree shall also support preorder and postorder traversal, node count, height, minimum ID, and maximum ID.

### Duplicate and Missing-Value Behavior
Duplicate incident IDs shall not be inserted. Searching for an ID that does not exist shall return no result. Null or blank IDs shall be rejected.

### Application Value
The BST provides CyberTrack with ordered incident retrieval and sorted reporting. It supplements the existing ArrayList and HashMap, providing functionality that the previous structures do not provide through ordered tree traversal.

### Verification
The requirement will be verified through automated tests covering insertion, retrieval, duplicate rejection, missing IDs, tree height, node count, traversal order, removal, and synchronization with the existing incident collection.