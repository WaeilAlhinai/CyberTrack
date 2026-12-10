# CyberTrack – Milestone 6 Performance Results

## 1. Performance Comparison

The performance comparison measures HashMap retrieval against sequential searching using five different collection sizes.

The tested sizes were 100, 500, 1,000, 5,000, and 10,000 incidents.

Each search condition was tested three times. The program measured successful and unsuccessful searches and calculated the average retrieval time.

## 2. Average Performance Results

| Size | Condition | HashMap (ns) | Sequential (ns) |
|---:|---|---:|---:|
| 100 | Success | 389 | 2,586 |
| 100 | Failure | 199 | 2,048 |
| 500 | Success | 86 | 5,264 |
| 500 | Failure | 78 | 1,006 |
| 1,000 | Success | 60 | 4,236 |
| 1,000 | Failure | 48 | 1,934 |
| 5,000 | Success | 67 | 19,467 |
| 5,000 | Failure | 58 | 18,912 |
| 10,000 | Success | 37 | 35,307 |
| 10,000 | Failure | 35 | 25,732 |

## 3. Performance Analysis

The results show that HashMap retrieval was faster than sequential searching in every tested collection size.

Sequential searching generally required more time as the number of incidents increased because it checks incidents one by one.

HashMap retrieval remained much faster because it uses the incident ID as a key instead of checking every incident.

The results support the use of HashMap in CyberTrack for efficient incident retrieval.

## 4. Files and Evidence

- Raw trial measurements: CyberTrack_HashMap_Performance.csv
- Performance chart: CyberTrack_HashMap_Performance.png
- Benchmark source code: IncidentRetrievalBenchmark.java