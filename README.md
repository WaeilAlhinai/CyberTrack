
## Milestone 7 – Binary Search Tree

CyberTrack now includes a Binary Search Tree (BST) for organizing incidents by unique incident ID.

### Features
- Insert incidents into the BST.
- Retrieve incidents by ID.
- Reject duplicate IDs.
- Remove incidents.
- Perform inorder, preorder, and postorder traversals.
- Calculate tree size and height.
- Check whether the tree is empty.
- Maintain consistency with the existing incident collection.

### Testing
The project includes automated tree tests and regression tests. The complete test suite passed with 104 tests.

### Performance Investigation
The BST performance experiment compares ascending, descending, and randomized insertion orders using five input sizes and three trials.

Performance evidence:
- `docs/CyberTrack_Tree_Performance.csv`
- `docs/CyberTrack_Tree_Height_Chart.png`
- `docs/CyberTrack_Tree_Search_Performance_Chart.png`

### Analysis
The experiment demonstrates that insertion order affects BST height and search performance. Randomized insertion produced much shorter trees than ascending or descending insertion.

See `docs/CyberTrack_Milestone7_Performance_Complexity_Analysis_With_Test_Evidence.docx` for the full analysis.
