## Milestone 6 – Hashing, Sets, and Maps

### Overview
Milestone 6 introduces a Java HashMap to improve incident retrieval in CyberTrack.

The HashMap uses incident IDs as keys and Incident objects as values. It works alongside the existing ArrayList, keeping both structures synchronized when incidents are added or removed.

### Implementation
- Added a HashMap-based incident lookup index.
- Implemented incident retrieval using unique IDs.
- Prevented duplicate incident IDs.
- Added ID existence checking.
- Synchronized additions and removals between the ArrayList and HashMap.
- Added a clear operation to remove all incidents.

### Automated Testing
The IncidentCollectionTest class contains 32 passing tests covering the existing collection functionality and new HashMap behavior.

### Performance Evaluation
Compared HashMap retrieval against sequential searching using:
- 100 incidents
- 500 incidents
- 1,000 incidents
- 5,000 incidents
- 10,000 incidents

Both successful and unsuccessful searches were measured across three trials.

### Performance Files
- `CyberTrack_HashMap_Performance.csv`
- `CyberTrack_HashMap_Performance.png`
- `IncidentRetrievalBenchmark.java`

### Documentation
- `Milestone6Requirement.md`
- `Milestone6StructureDesign.md`
- `Milestone6PerformanceResults.md`
- `Milestone6ComplexityAnalysis.md`

### Conclusion
The performance results showed that HashMap retrieval was faster than sequential searching in all tested conditions. This makes HashMap a suitable lookup structure for CyberTrack.