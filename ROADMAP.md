# dsa-java — Build Roadmap

Each item lands as one complete, tested change.
Each item = one complete, tested structure or feature.

## Lists & linear structures
- [x] Singly Linked List (insert/delete/search/reverse)
- [x] Array Stack (dynamic growth)
- [x] Circular Array Queue
- [x] Doubly Linked List (forward/backward traversal)
- [x] Stack & Queue on linked nodes
- [x] Priority Queue (sorted linked list)

## Trees
- [x] Binary Search Tree (insert/search/delete + traversals)
- [x] AVL Tree (rotations, self-balancing insert)
- [x] Max/Min Heap (insert, extract, heapify)
- [x] Heap Sort

## Hashing
- [x] Hash Table with separate chaining
- [x] Hash Table with open addressing (linear probing)

## Graphs
- [x] Graph (adjacency list) + BFS
- [x] DFS + cycle detection
- [x] Dijkstra shortest path

## Utilities & polish
- [x] Sorting utilities (merge/quick/heap sort with timing demo)
- [x] Binary search utilities (incl. rotated array)
- [x] Unit-style assertion tests for every structure
- [x] Complexity cheat-sheet in README
- [x] SinglyLinkedList.removeLast() (tail removal, O(n)) — polish, added after the roadmap was complete
- [x] Heap.contains() + Heap.clear() — polish, added after the roadmap was complete
- [x] Graph.topologicalSort() (Kahn's algorithm, empty list on a cycle) — polish, added after the roadmap was complete
- [x] Graph.connectedComponents() (weakly connected components, one list per piece, O(V + E)) — polish, added after the roadmap was complete
- [x] Graph.clear() + WeightedGraph.clear() (empty the graph, reusable afterwards) — polish, added after the roadmap was complete
- [x] clear() on every linear structure (SinglyLinkedList, DoublyLinkedList, ArrayStack, LinkedStack, ArrayQueue, LinkedQueue, PriorityQueue — empty it, reusable afterwards) — polish, added after the roadmap was complete
- [x] BinarySearchTree.clear() + AvlTree.clear() (empty the tree, reusable afterwards; AVL also resets the rotation count) — polish, added after the roadmap was complete
- [x] HashTable.clear() + OpenAddressingHashTable.clear() (empty the table, reusable afterwards; open addressing also drops tombstones and resets the probe count) — polish, added after the roadmap was complete
- [x] BinarySearchTree.levelOrder() (breadth-first traversal, O(n)) — polish, added after the roadmap was complete
- [x] AvlTree.levelOrder() (breadth-first traversal, O(n)) — polish, added after the roadmap was complete
- [x] BinarySearchTree.isValid() (checks the BST ordering invariant via one in-order walk, O(n); empty tree is valid) — polish, added after the roadmap was complete
- [x] Graph.hasPath() (reachability check, true when a route exists, O(V + E)) — polish, added after the roadmap was complete
- [x] WeightedGraph.dijkstraDistance() + hasPath() (single-pair cheapest distance, NaN when unreachable; reachability check) — polish, added after the roadmap was complete
- [x] AvlTree.isValid() (checks BST ordering, balance factors and stored heights in one walk, O(n); empty tree is valid) — polish, added after the roadmap was complete
- [x] contains() on every stack & queue (ArrayStack, LinkedStack, ArrayQueue, LinkedQueue, PriorityQueue — linear scan, O(n); null rejected; ArrayQueue scan follows the circular wrap) — polish, added after the roadmap was complete
- [x] Shell Sort in the Sorting utilities (halving gap sequence, ascending / descending, Algorithm.SHELL dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] BinarySearchTree.floor() + ceiling() and AvlTree.floor() + ceiling() (nearest key on either side of a missing value, null when nothing is on that side, O(h) / O(log n); demo + tests) — polish, added after the roadmap was complete
- [x] Radix Sort in the Sorting utilities (LSD base-256 on int[], stable, full signed range incl. negatives, ascending / descending, no comparisons; demo + tests) — polish, added after the roadmap was complete
- [x] Counting Sort in the Sorting utilities (stable, O(n + k) on int[], ascending / descending, no comparisons, value ranges over 10,000,000 rejected; demo + tests) — polish, added after the roadmap was complete
- [x] Insertion Sort in the Sorting utilities (stable, in place, O(n) on sorted input / O(n^2) worst, ascending / descending, Algorithm.INSERTION dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Selection Sort in the Sorting utilities (in place, not stable, always n(n-1)/2 comparisons, at most n - 1 swaps, ascending / descending, Algorithm.SELECTION dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Bubble Sort in the Sorting utilities (stable, in place, early exit so sorted input is O(n), ascending / descending, Algorithm.BUBBLE dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Comb Sort in the Sorting utilities (bubble sort with a gap shrinking by 1.3, in place, not stable, O(n log n) best / O(n^2) worst, ascending / descending, Algorithm.COMB dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Pancake Sort in the Sorting utilities (prefix-flip sorting, in place, not stable, at most two flips per element, O(n^2) comparisons in every case, ascending / descending, Algorithm.PANCAKE dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Gnome Sort in the Sorting utilities (stable, in place, one walking index that swaps an out-of-order pair and steps back, O(n) on sorted input / O(n^2) worst, ascending / descending, Algorithm.GNOME dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Odd-Even Sort in the Sorting utilities (stable, in place, alternating phases over disjoint neighbouring pairs, O(n) on sorted input / O(n^2) worst, ascending / descending, Algorithm.ODD_EVEN dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Cycle Sort in the Sorting utilities (each element written straight to its final position, at most one write per element, in place, not stable, O(n^2) comparisons in every case, ascending / descending, Algorithm.CYCLE dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Tim Sort in the Sorting utilities (stable, adaptive: natural runs, strictly out-of-order runs reversed, short runs extended to 32 by insertion sort, pairwise stable merges, O(n) on sorted input / O(n log n) worst, ascending / descending, Algorithm.TIM dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Strand Sort in the Sorting utilities (stable, adaptive: in-order strands pulled from what remains and merged into the result, O(n) on sorted input / O(n^2) worst, ascending / descending, Algorithm.STRAND dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Bitonic Sort in the Sorting utilities (Batcher compare-exchange network over bitonic sequences, any length not just powers of two, O(n log^2 n) comparisons in every case, not stable, ascending / descending, Algorithm.BITONIC dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Tree Sort in the Sorting utilities (stable: insert into a binary search tree, equal elements go right, iterative inorder traversal written back, O(n log n) average / O(n^2) worst on sorted input, O(n) extra space, ascending / descending, Algorithm.TREE dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Cocktail Shaker Sort in the Sorting utilities (stable, in place, bubble sort in both directions: forward pass bubbles the extreme right, backward pass bubbles the opposite extreme left, window shrinks from both ends, so small values near the right end jump home in one sweep instead of crawling, O(n) on sorted input / O(n^2) worst, ascending / descending, Algorithm.COCKTAIL dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Intro Sort in the Sorting utilities (introspective hybrid behind C++ std::sort: quick sort with a recursion-depth limit of 2*floor(log2 n), heap-sort fallback when partitioning splits badly so O(n log n) holds in every case, insertion-sort finish at 16 or fewer, in place, not stable, ascending / descending, Algorithm.INTRO dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Bucket Sort in the Sorting utilities (stable, spreads int[] values over n equal range buckets and insertion-sorts each bucket, O(n) average when values spread evenly / O(n^2) worst when they cluster, full signed range incl. negatives, ascending / descending, demo + tests) — polish, added after the roadmap was complete
- [x] Pigeonhole Sort in the Sorting utilities (stable, one hole per value in the range holding the elements themselves in input order, O(n + k) on int[], no comparisons, ascending / descending, value ranges over 10,000,000 rejected; demo + tests) — polish, added after the roadmap was complete
- [x] Stooge Sort in the Sorting utilities (swap the ends, then recursively sort the first two thirds, the last two thirds and the first two thirds again, in place, not stable, O(n^2.71) comparisons in every case including sorted input, ascending / descending, Algorithm.STOOGE dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Slow Sort in the Sorting utilities (the "multiply and surrender" parody of divide and conquer: sort both halves, swap the larger half-maximum to the end, then re-sort everything except that one settled element from scratch, in place, not stable, superpolynomial comparisons in every case including sorted input, ascending / descending, Algorithm.SLOW dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Patience Sort in the Sorting utilities (stable: deal each element onto the leftmost pile with a strictly larger top, found by binary search over the ordered pile tops, then repeatedly lift the smallest top through a heap, O(n) on reversed input / O(n log n) in general, O(n) extra space, ascending / descending, Algorithm.PATIENCE dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Tournament Sort in the Sorting utilities (stable: a knockout bracket over the elements, neighbouring pairs play matches and the winner advances, each champion is written out, retires, and only the matches on its path to the top are replayed to crown the next, ties go to the player who started earlier, O(n log n) in every case with no discount for sorted input, O(n) extra space, ascending / descending, Algorithm.TOURNAMENT dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] Flash Sort in the Sorting utilities (estimates each int value's rank by linear interpolation into ~0.45n classes, one permutation pass moves every element into its class's slice, insertion-sort finish, O(n) average when values spread evenly / O(n^2) worst when they cluster, O(m) extra space, not stable, full signed range incl. negatives, ascending / descending, demo + tests) — polish, added after the roadmap was complete
- [x] Binary Insertion Sort in the Sorting utilities (stable, in place, binary search finds each element's place in the sorted prefix so comparisons are O(n log n) in every case while shifts stay O(n^2) moves, no discount on sorted input, ascending / descending, Algorithm.BINARY_INSERTION dispatch + benchmark, demo + tests) — polish, added after the roadmap was complete
- [x] BinarySearch.interpolationSearch() (value-based probing on sorted int[]: expected O(log log n) on evenly spread values, O(n) worst case when they cluster, long arithmetic so the full int span cannot overflow; demo + tests) — polish, added after the roadmap was complete
- [x] BinarySearch.exponentialSearch() (galloping probes 1, 2, 4, ... bracket the target, then binary search inside the bracket, O(log i) for a target at index i so near-front targets beat halving the whole array; demo + tests) — polish, added after the roadmap was complete
