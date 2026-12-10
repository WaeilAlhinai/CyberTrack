
graph LR
SYS001 --- SYS002
SYS001 --- SYS003
SYS002 --- SYS004
SYS003 --- SYS004
SYS003 --- SYS005
SYS006 --- SYS007




# Graph Diagram Explanation

The graph contains seven cybersecurity systems.

- SYS001 connects to SYS002 and SYS003.
- SYS002 connects to SYS004.
- SYS003 connects to SYS004 and SYS005.
- SYS006 connects to SYS007.

The first five systems form a connected component. SYS001, SYS003, and SYS004 demonstrate branching and multiple connection paths. The connections between SYS001, SYS002, SYS004, and SYS003 create a cycle.

SYS006 and SYS007 form a separate connected component. This demonstrates that not every system is reachable from every other system.

All edges are undirected and unweighted. The diagram represents communication connections between systems.