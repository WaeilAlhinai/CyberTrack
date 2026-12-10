# CyberTrack – Milestone 6 Complexity Analysis

## 1. HashMap Time Complexity

CyberTrack uses Java's HashMap to retrieve incidents using their unique IDs.

| Operation | Average Case | Worst Case |
|---|---|---|
| Insert | O(1) | O(n) |
| Retrieve | O(1) | O(n) |
| Remove | O(1) | O(n) |
| Check ID | O(1) | O(n) |
| Clear | O(n) | O(n) |

The average performance is constant time because the HashMap uses a key to locate an incident instead of checking every incident.

Worst-case performance can increase when multiple keys create hash collisions.

## 2. Sequential Search Complexity

Sequential searching checks incidents one by one until a matching ID is found.

| Search Condition | Time Complexity |
|---|---|
| Best Case | O(1) |
| Average Case | O(n) |
| Worst Case | O(n) |

An unsuccessful search must check every incident before determining that the ID does not exist.

## 3. Space Complexity

The HashMap requires O(n) additional space because it stores an entry for each incident.

The existing ArrayList also requires O(n) space.

CyberTrack therefore uses O(n) total storage for its incident collection and lookup index.

## 4. Hashing Factors

The performance of a HashMap depends on its capacity, load factor, and hash collisions.

Java's default HashMap load factor is 0.75. When the number of entries exceeds the allowed threshold, the HashMap automatically increases its capacity and reorganizes its entries.

A good distribution of hash codes helps maintain efficient retrieval.

## 5. Empirical Performance Analysis

The performance experiment compared HashMap retrieval with sequential searching using 100, 500, 1,000, 5,000, and 10,000 incidents.

Each collection size was tested with successful and unsuccessful searches across three trials.

The results showed that HashMap retrieval was faster in every measured condition.

At 10,000 incidents, the average successful HashMap search took 37 nanoseconds, compared with 35,307 nanoseconds for sequential searching.

This demonstrates the practical advantage of using an associative data structure for incident retrieval.

The measurements may vary between computer systems and individual runs.

## 6. Recommendation

HashMap is the recommended structure for retrieving incidents by ID in CyberTrack.

It provides efficient average-case retrieval and reduces the need to scan the entire incident collection.

The existing ArrayList remains useful for maintaining the primary incident collection, while the HashMap serves as an additional lookup index.