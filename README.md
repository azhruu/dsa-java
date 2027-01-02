# dsa-java

**Classic data structures, implemented from scratch in Java** — no `java.util` shortcuts for the structures themselves. Clean generics, documented operations with complexity notes, and a runnable demo for every structure.

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![License](https://img.shields.io/badge/license-MIT-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/status-actively%20building-brightgreen?style=for-the-badge)

## Implemented

| Area | Structures |
|---|---|
| Lists | Singly Linked List (insert / delete / search / reverse, removeFirst / removeLast, clear), Doubly Linked List (forward / backward traversal, clear) |
| Stacks | Array Stack (dynamic growth, contains, clear), Linked Stack (unbounded, contains, clear) |
| Queues | Circular Array Queue (contains, clear), Linked Queue (unbounded, contains, clear), Priority Queue (sorted linked list, FIFO within a priority, contains, clear) |
| Trees | Binary Search Tree (insert / search / delete, in-order / pre-order / post-order / level-order traversals, validity check, clear), AVL Tree (self-balancing insert / delete, LL / RR / LR / RL rotations, in-order / pre-order / post-order / level-order traversals, balance check, clear + rotation-count reset) |
| Heaps | Max/Min Heap (insert / extract / peek, contains, clear, O(n) heapify, heap-property check) |
| Hashing | Hash Table with separate chaining (put / get / remove, collision chains, auto-rehash at 0.75 load, clear), Open-Addressing Hash Table with linear probing (probe sequences, tombstone deletes, probe counts, auto-rehash at 0.7 load, clear drops tombstones and resets the probe count) |
| Sorting | Heap Sort (in-place, O(n log n) in every case, ascending / descending, sorted copy, comparison & swap counts), Merge Sort (stable, O(n log n), O(n) extra space), Quick Sort (median-of-three pivot, insertion-sort finish, O(n log n) average), Shell Sort (in-place, halving gap sequence, O(n log n) best / O(n²) worst, ascending / descending), Insertion Sort (stable, in-place, O(n) on sorted input / O(n²) worst, ascending / descending), Selection Sort (in-place, O(n²) comparisons in every case, at most n − 1 swaps, ascending / descending), Bubble Sort (stable, in-place, O(n) on sorted input via early exit / O(n²) worst, ascending / descending), Comb Sort (in-place, not stable, bubble sort with a gap shrinking by 1.3 so small values jump home fast, O(n log n) best / O(n²) worst, ascending / descending), Pancake Sort (in-place, not stable, sorts by prefix flips only — at most two flips per element, O(n²) comparisons in every case, ascending / descending), Gnome Sort (stable, in-place, one walking index that swaps and steps back, O(n) on sorted input / O(n²) worst, ascending / descending), Odd-Even Sort (stable, in-place, alternating phases over disjoint neighbouring pairs so each phase is parallel-friendly, O(n) on sorted input / O(n²) worst, ascending / descending), Cycle Sort (in-place, not stable, writes each element straight to its final position so no element is written twice — the fewest writes of any sort here, O(n²) comparisons in every case, ascending / descending), Tim Sort (stable, adaptive hybrid: natural runs extended by insertion sort, then merged pairwise, O(n) on sorted input / O(n log n) worst, ascending / descending), Strand Sort (stable, pulls in-order strands out of what remains and merges each into the result, O(n) on sorted input / O(n²) worst, ascending / descending), Bitonic Sort (Batcher's fixed compare-exchange network over bitonic sequences, any array length, O(n log² n) comparisons in every case — parallel-friendly, not stable, ascending / descending), Tree Sort (stable, inserts into a binary search tree and writes the inorder traversal back, O(n log n) average / O(n²) on sorted input when the tree degenerates, O(n) extra space, ascending / descending), Cocktail Shaker Sort (stable, in-place, bubble sort in both directions so small values near the right end jump home in one backward sweep, O(n) on sorted input via early exit / O(n²) worst, ascending / descending), Intro Sort (the hybrid behind C++ std::sort: quick sort that watches its recursion depth and falls back to heap sort past 2·⌊log₂ n⌋, insertion sort under 16, so O(n log n) in every case, in-place, not stable, ascending / descending), Stooge Sort (in-place, not stable, swaps the ends then recursively sorts the first two thirds, the last two thirds and the first two thirds again — O(n^2.71) in every case, sorted input included, ascending / descending), Slow Sort (in-place, not stable, the "multiply and surrender" parody of divide and conquer: sort both halves, swap the larger half-maximum to the end, then re-sort everything else from scratch — superpolynomial in every case, ascending / descending), Patience Sort (stable, deals elements onto piles like the card game — leftmost pile with a strictly larger top, found by binary search — then lifts the smallest pile top through a heap, O(n) on reversed input / O(n log n) in general, O(n) extra space, ascending / descending), Binary Insertion Sort (stable, in-place, insertion sort with the place in the sorted prefix found by binary search — O(n log n) comparisons in every case, moves still O(n²), no discount on sorted input, ascending / descending), Tournament Sort (stable, a knockout bracket over the elements: each champion retires and only the matches on its path to the top are replayed, so O(n log n) in every case with no discount for sorted input, O(n) extra space, ascending / descending), Radix Sort (LSD base-256 on int arrays, stable, O(4·(n + 256)), full signed range incl. negatives), Counting Sort (stable, O(n + k) on int arrays when the value range k is small; ranges over 10,000,000 rejected in favour of radix sort), Bucket Sort (stable, spreads int values over n range buckets and insertion-sorts each, O(n) average when values spread evenly / O(n²) when they cluster, full signed range, ascending / descending), Pigeonhole Sort (stable, one hole per value in the range holding the elements themselves, O(n + k) on int arrays, no comparisons; ranges over 10,000,000 rejected in favour of radix sort), Flash Sort (not stable, estimates each int value's rank by linear interpolation into ~0.45n classes, permutes every element into its class's slice in one pass, then finishes with insertion sort — O(n) average when values spread evenly / O(n²) when they cluster, O(m) extra space, full signed range, ascending / descending), Sorting utilities (one API for merge / quick / heap / shell / insertion / selection / bubble / comb / pancake / gnome / odd-even / cycle / tim / strand / bitonic / tree / cocktail / intro / stooge / slow / patience / tournament / binary insertion, sorted copy, deterministic shuffle, timed benchmark) |
| Searching | Binary search utilities (binary search on int[] and Comparables, range search, first / last occurrence, lower / upper bound, rotated-array search, rotated minimum, interpolation search (value-based probing: expected O(log log n) on evenly spread values, O(n) worst case when they cluster), exponential search (galloping probes 1, 2, 4, ... then binary search in the bracket, O(log i) for a target at index i), comparison counts) |
| Graphs | Graph (adjacency list, directed / undirected, BFS visit order, shortest-path distances & paths, DFS visit order & paths, DFS forest, cycle detection, topological sort, connected components, clear), Weighted Graph (Dijkstra shortest-path distances & paths, single-pair cheapest distance — NaN when unreachable — reachability check, non-negative weights, min-heap priority queue, clear) |

## Complexity cheat-sheet

Every structure and algorithm in this repo, at a glance. `n` is the
number of elements, `V` vertices, `E` edges.

### Data structures

| Structure | Access | Search | Insert | Delete | Space |
|---|---|---|---|---|---|
| Singly Linked List | O(n) | O(n) | O(1) head · O(n) tail / index | O(1) head · O(n) value / index | O(n) |
| Doubly Linked List | O(n) | O(n) | O(1) head / tail · O(n) index | O(1) head / tail · O(n) value / index | O(n) |
| Array Stack | — (top only) | — | O(1) amortized push | O(1) amortized pop | O(n) |
| Linked Stack | — (top only) | — | O(1) push | O(1) pop | O(n) |
| Circular Array Queue | — (ends only) | — | O(1) enqueue | O(1) dequeue | O(n) |
| Linked Queue | — (ends only) | — | O(1) enqueue | O(1) dequeue | O(n) |
| Priority Queue (sorted list) | — | O(n) | O(n) enqueue | O(1) dequeue | O(n) |
| Binary Search Tree | O(log n) avg · O(n) worst | O(log n) avg · O(n) worst | O(log n) avg · O(n) worst | O(log n) avg · O(n) worst | O(n) |
| AVL Tree | O(log n) | O(log n) | O(log n) | O(log n) | O(n) |
| Max/Min Heap | O(1) peek | O(n) | O(log n) insert | O(log n) extract | O(n) |
| Hash Table (separate chaining) | — | O(1) avg · O(n) worst get | O(1) avg · O(n) worst put | O(1) avg · O(n) worst remove | O(n) |
| Open-Addressing Hash Table | — | O(1) avg · O(n) worst get | O(1) avg · O(n) worst put | O(1) avg · O(n) worst remove | O(n) |

Notes: the heap also builds in O(n) (`heapify`). Both hash tables
rehash automatically (chaining at 0.75 load, open addressing at 0.7),
which is what keeps the average case at O(1). A plain BST degrades to
O(n) on sorted input — that is exactly what the AVL tree's rotations
prevent.

### Sorting & searching

| Algorithm | Best | Average | Worst | Space | Notes |
|---|---|---|---|---|---|
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | Stable |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) | Median-of-three pivot, insertion-sort finish |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) | O(1) | In-place |
| Shell Sort | O(n log n) | O(n^1.5) | O(n²) | O(1) | Halving gap sequence; in-place, not stable |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) | Stable, in-place; best on small or nearly sorted arrays |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) | In-place, not stable; at most n − 1 swaps, but always scans everything |
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) | Stable, in-place; early exit on sorted input, slowest in general |
| Comb Sort | O(n log n) | O(n²) | O(n²) | O(1) | In-place, not stable; gap shrinks by 1.3, far fewer comparisons than bubble sort in practice |
| Pancake Sort | O(n²) | O(n²) | O(n²) | O(1) | In-place, not stable; prefix flips only, at most two flips per element |
| Gnome Sort | O(n) | O(n²) | O(n²) | O(1) | Stable, in-place; one walking index, swaps and steps back |
| Odd-Even Sort | O(n) | O(n²) | O(n²) | O(1) | Stable, in-place; alternating disjoint pairs, parallel-friendly |
| Cycle Sort | O(n²) | O(n²) | O(n²) | O(1) | In-place, not stable; each element written at most once — fewest writes |
| Tim Sort | O(n) | O(n log n) | O(n log n) | O(n) | Stable, adaptive; natural runs + insertion extension + pairwise merges |
| Strand Sort | O(n) | O(n²) | O(n²) | O(n) | Stable, adaptive; in-order strands merged into the result |
| Bitonic Sort | O(n log² n) | O(n log² n) | O(n log² n) | O(log n) | Fixed compare-exchange network; parallel-friendly, not stable, never adapts |
| Tree Sort | O(n log n) | O(n log n) | O(n²) | O(n) | Stable; BST insert + inorder write-back, sorted input degenerates the tree |
| Cocktail Shaker Sort | O(n) | O(n²) | O(n²) | O(1) | Stable, in-place; bubble sort both ways, backward pass carries "turtles" home |
| Stooge Sort | O(n^2.71) | O(n^2.71) | O(n^2.71) | O(log n) | In-place, not stable; overlapping two-thirds recursion, never adapts — slower than bubble sort |
| Slow Sort | superpolynomial | superpolynomial | superpolynomial | O(n) | In-place, not stable; "multiply and surrender" — sorts both halves, settles one element, re-sorts the rest; slower than stooge sort |
| Patience Sort | O(n) | O(n log n) | O(n log n) | O(n) | Stable; deals onto piles (binary search for the leftmost larger top), lifts smallest tops via a heap; reversed input is one pile, sorted input is n piles |
| Binary Insertion Sort | O(n log n) | O(n log n) | O(n log n) | O(1) | Stable, in-place; binary search finds each element's place in the sorted prefix, so comparisons are O(n log n) in every case while the shifts stay O(n²) moves |
| Tournament Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | Stable; knockout bracket (winner tree), each champion's retirement replays only its path to the top; bracket shape depends only on n, so sorted input gets no discount |
| Radix Sort | O(d·(n + k)) | O(d·(n + k)) | O(d·(n + k)) | O(n) | LSD base-256 on int[]; stable, no comparisons, full signed range |
| Counting Sort | O(n + k) | O(n + k) | O(n + k) | O(n + k) | Counts values on int[]; stable, no comparisons, k = value range (capped at 10,000,000) |
| Bucket Sort | O(n + k) | O(n) | O(n²) | O(n) | Spreads int[] values over n range buckets, insertion-sorts each; stable, full signed range, degrades when values cluster |
| Pigeonhole Sort | O(n + k) | O(n + k) | O(n + k) | O(n + k) | One hole per value on int[], elements stored in the holes; stable, no comparisons, k = value range (capped at 10,000,000) |
| Flash Sort | O(n) | O(n) | O(n²) | O(m) | Estimates ranks by linear interpolation into m ~ 0.45n classes on int[], one permutation pass into class slices, insertion-sort finish; not stable, full signed range, degrades when values cluster |
| Binary Search | O(1) | O(log n) | O(log n) | O(1) | Sorted input; rotated-array search is also O(log n) |
| Interpolation Search | O(1) | O(log log n) expected | O(n) | O(1) | Sorted input; probes where the value should sit, so evenly spread values are found in a probe or two, clustered values degrade it |
| Exponential Search | O(1) | O(log i) | O(log n) | O(1) | Sorted input; gallops 1, 2, 4, ... to bracket the target then binary-searches the bracket, so i = target index — near the front beats halving the whole array |

### Graphs

| Algorithm | Time | Space | Notes |
|---|---|---|---|
| BFS | O(V + E) | O(V) | Visit order, shortest path on unweighted graphs |
| DFS | O(V + E) | O(V) | Visit order, cycle detection |
| Topological sort | O(V + E) | O(V) | Kahn's algorithm; empty list when a cycle makes ordering impossible |
| Connected components | O(V + E) | O(V) | One list per separate piece; isolated vertices are pieces of one |
| Dijkstra | O((V + E) log V) | O(V) | Non-negative weights, min-heap priority queue |

## Coming next

Sorting utilities ✓ → Binary search utilities ✓ → Unit-style assertion tests ✓ → Complexity cheat-sheet in README ✓. Full plan: [ROADMAP.md](ROADMAP.md).

Companion project: **[AlgoViz](https://github.com/azhruu/AlgoViz)** animates these same structures in the browser.

## Run the demo

Zero dependencies, plain `javac`:

```bash
javac -d out $(find src -name "*.java")
java -cp out com.azhruu.dsa.Demo
```

## Run the tests

Unit-style assertion tests for every structure — no framework, no
dependencies, just a `main` that checks and reports. Exit code 0
means all 695 checks passed.

```bash
javac -d out $(find src -name "*.java")
java -cp out com.azhruu.dsa.Tests
```

## Structure

```
src/main/java/com/azhruu/dsa/
├── list/    SinglyLinkedList, DoublyLinkedList …
├── stack/   ArrayStack, LinkedStack …
├── queue/   ArrayQueue, LinkedQueue, PriorityQueue …
├── tree/    BinarySearchTree, AvlTree …
├── heap/    Heap (max/min) …
├── hash/    HashTable (separate chaining), OpenAddressingHashTable (linear probing) …
├── sort/    HeapSort, Sorting (merge / quick / heap + benchmark) …
├── graph/   Graph (adjacency list, BFS, DFS, cycle detection, topological sort, connected components), WeightedGraph (Dijkstra) …
└── Demo.java
src/test/java/com/azhruu/dsa/
└── Tests.java    # assertion tests for every structure above
```

## License

MIT — see [LICENSE](LICENSE).
