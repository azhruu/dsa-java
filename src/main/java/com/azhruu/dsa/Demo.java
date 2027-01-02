package com.azhruu.dsa;

import com.azhruu.dsa.graph.Graph;
import com.azhruu.dsa.graph.WeightedGraph;
import com.azhruu.dsa.hash.HashTable;
import com.azhruu.dsa.hash.OpenAddressingHashTable;
import com.azhruu.dsa.heap.Heap;
import com.azhruu.dsa.list.DoublyLinkedList;
import com.azhruu.dsa.list.SinglyLinkedList;
import com.azhruu.dsa.queue.ArrayQueue;
import com.azhruu.dsa.queue.LinkedQueue;
import com.azhruu.dsa.queue.PriorityQueue;
import com.azhruu.dsa.search.BinarySearch;
import com.azhruu.dsa.sort.HeapSort;
import com.azhruu.dsa.sort.Sorting;
import com.azhruu.dsa.stack.ArrayStack;
import com.azhruu.dsa.stack.LinkedStack;
import com.azhruu.dsa.tree.AvlTree;
import com.azhruu.dsa.tree.BinarySearchTree;

/** Quick demo + smoke test of the structures built so far. */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== SinglyLinkedList ===");
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.addLast(10); list.addLast(20); list.addLast(30);
        list.addFirst(5);
        System.out.println("list:        " + list);
        list.addAt(2, 15);
        System.out.println("addAt(2,15): " + list);
        list.remove(20);
        System.out.println("remove(20):  " + list);
        list.reverse();
        System.out.println("reversed:    " + list);
        System.out.println("removeLast -> " + list.removeLast() + ", list now " + list);
        System.out.println("size=" + list.size() + ", contains(15)=" + list.contains(15));
        list.clear();
        System.out.println("clear -> " + list + " (size=" + list.size() + ")");
        list.addLast(99);
        System.out.println("usable after clear: " + list);

        System.out.println("\n=== DoublyLinkedList ===");
        DoublyLinkedList<Integer> dlist = new DoublyLinkedList<>();
        dlist.addLast(10); dlist.addLast(20); dlist.addLast(30);
        dlist.addFirst(5);
        System.out.println("forward:       " + dlist);
        System.out.println("backward:      " + dlist.toReverseString());
        dlist.addAt(2, 15);
        System.out.println("addAt(2,15):   " + dlist + " | backward: " + dlist.toReverseString());
        dlist.remove(20);
        System.out.println("remove(20):    " + dlist);
        System.out.println("removeLast ->  " + dlist.removeLast() + ", get(1)=" + dlist.get(1));
        dlist.reverse();
        System.out.println("reversed:      " + dlist + " | backward: " + dlist.toReverseString());
        System.out.println("size=" + dlist.size() + ", contains(15)=" + dlist.contains(15));

        System.out.println("\n=== ArrayStack ===");
        ArrayStack<String> stack = new ArrayStack<>();
        stack.push("first"); stack.push("second"); stack.push("third");
        System.out.println("stack: " + stack);
        System.out.println("contains(second)=" + stack.contains("second")
                + ", contains(missing)=" + stack.contains("missing"));
        System.out.println("pop -> " + stack.pop() + ", peek -> " + stack.peek());
        stack.clear();
        System.out.println("clear -> " + stack + " (size=" + stack.size() + ")");
        stack.push("fresh");
        System.out.println("usable after clear: " + stack);

        System.out.println("\n=== ArrayQueue ===");
        ArrayQueue<String> queue = new ArrayQueue<>();
        queue.enqueue("Ali"); queue.enqueue("Sara"); queue.enqueue("Bilal");
        System.out.println("queue: " + queue);
        System.out.println("contains(Sara)=" + queue.contains("Sara")
                + ", contains(missing)=" + queue.contains("missing"));
        System.out.println("dequeue -> " + queue.dequeue() + ", peek -> " + queue.peek());

        System.out.println("\n=== LinkedStack ===");
        LinkedStack<String> lstack = new LinkedStack<>();
        lstack.push("first"); lstack.push("second"); lstack.push("third");
        System.out.println("stack: " + lstack);
        System.out.println("contains(second)=" + lstack.contains("second")
                + ", contains(missing)=" + lstack.contains("missing"));
        System.out.println("pop -> " + lstack.pop() + ", peek -> " + lstack.peek() + ", size=" + lstack.size());

        System.out.println("\n=== LinkedQueue ===");
        LinkedQueue<String> lqueue = new LinkedQueue<>();
        lqueue.enqueue("Ali"); lqueue.enqueue("Sara"); lqueue.enqueue("Bilal");
        System.out.println("queue: " + lqueue);
        System.out.println("contains(Sara)=" + lqueue.contains("Sara")
                + ", contains(missing)=" + lqueue.contains("missing"));
        System.out.println("dequeue -> " + lqueue.dequeue() + ", peek -> " + lqueue.peek() + ", size=" + lqueue.size());

        System.out.println("\n=== PriorityQueue ===");
        PriorityQueue<String> pqueue = new PriorityQueue<>();
        pqueue.enqueue("low-priority task", 3);
        pqueue.enqueue("urgent bugfix", 1);
        pqueue.enqueue("normal feature", 2);
        pqueue.enqueue("another urgent", 1);
        System.out.println("queue: " + pqueue);
        System.out.println("contains(urgent bugfix)=" + pqueue.contains("urgent bugfix")
                + ", contains(missing)=" + pqueue.contains("missing"));
        System.out.println("peek -> " + pqueue.peek() + " (p" + pqueue.peekPriority() + ")");
        System.out.print("drain order: ");
        while (!pqueue.isEmpty()) {
            System.out.print(pqueue.dequeue());
            if (!pqueue.isEmpty()) System.out.print(" -> ");
        }
        System.out.println(" (size=" + pqueue.size() + ")");

        System.out.println("\n=== BinarySearchTree ===");
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        int[] keys = {50, 30, 70, 20, 40, 60, 80, 35};
        for (int k : keys) bst.insert(k);
        System.out.println("in-order:  " + bst.inOrder());
        System.out.println("pre-order: " + bst.preOrder());
        System.out.println("post-order:" + bst.postOrder());
        System.out.println("level-order:" + bst.levelOrder()
                + " (breadth-first: root, then each level left to right)");
        System.out.println("min=" + bst.min() + ", max=" + bst.max()
                + ", height=" + bst.height() + ", size=" + bst.size()
                + ", valid=" + bst.isValid());
        System.out.println("contains(35)=" + bst.contains(35) + ", contains(99)=" + bst.contains(99));
        System.out.println("floor(45)=" + bst.floor(45) + ", ceiling(45)=" + bst.ceiling(45)
                + " (nearest keys around a missing value; floor(10)=" + bst.floor(10)
                + ", ceiling(90)=" + bst.ceiling(90) + " when nothing is on that side)");
        System.out.println("duplicate insert(40) -> " + bst.insert(40) + " (size=" + bst.size() + ")");
        bst.delete(20); // leaf
        System.out.println("delete leaf 20:      " + bst.inOrder());
        bst.delete(30); // one child (40 -> 35)
        System.out.println("delete one-child 30: " + bst.inOrder());
        bst.delete(50); // two children (root)
        System.out.println("delete root 50:      " + bst.inOrder()
                + " (still valid=" + bst.isValid() + ")");
        System.out.println("delete missing 99 -> " + bst.delete(99) + " (size=" + bst.size() + ")");
        bst.clear();
        System.out.println("clear -> empty=" + bst.isEmpty() + ", size=" + bst.size()
                + ", height=" + bst.height() + ", contains(40)=" + bst.contains(40));
        bst.insert(42);
        System.out.println("usable after clear: " + bst.inOrder() + " (size=" + bst.size() + ")");

        System.out.println("\n=== AvlTree ===");
        // One rotation case each: LL (30,20,10), RR (10,20,30),
        // LR (30,10,20), RL (10,30,20).
        int[][] cases = {{30, 20, 10}, {10, 20, 30}, {30, 10, 20}, {10, 30, 20}};
        String[] names = {"LL", "RR", "LR", "RL"};
        for (int c = 0; c < cases.length; c++) {
            AvlTree<Integer> avl = new AvlTree<>();
            for (int k : cases[c]) avl.insert(k);
            System.out.println(names[c] + " case " + java.util.Arrays.toString(cases[c])
                    + " -> in-order " + avl.inOrder()
                    + ", height=" + avl.height()
                    + ", balanced=" + avl.isBalanced()
                    + ", valid=" + avl.isValid()
                    + ", rotations=" + avl.getRotationCount());
        }
        // Sorted input: a plain BST would become a 9-high chain; the AVL
        // tree must stay logarithmic.
        AvlTree<Integer> avl = new AvlTree<>();
        BinarySearchTree<Integer> plain = new BinarySearchTree<>();
        for (int k = 10; k <= 100; k += 10) {
            avl.insert(k);
            plain.insert(k);
        }
        System.out.println("sorted 10..100: AVL height=" + avl.height()
                + " (BST height=" + plain.height() + ")"
                + ", balanced=" + avl.isBalanced()
                + ", rotations=" + avl.getRotationCount());
        System.out.println("in-order:  " + avl.inOrder());
        System.out.println("level-order: " + avl.levelOrder());
        System.out.println("min=" + avl.min() + ", max=" + avl.max()
                + ", contains(50)=" + avl.contains(50) + ", contains(55)=" + avl.contains(55));
        System.out.println("floor(55)=" + avl.floor(55) + ", ceiling(55)=" + avl.ceiling(55)
                + " (nearest keys around a missing value; ceiling(105)=" + avl.ceiling(105)
                + " when nothing is larger)");
        System.out.println("duplicate insert(50) -> " + avl.insert(50) + " (size=" + avl.size() + ")");
        avl.delete(100); // leaf
        avl.delete(20);  // one child
        avl.delete(50);  // two children (root)
        System.out.println("after deletes: " + avl.inOrder()
                + ", height=" + avl.height() + ", balanced=" + avl.isBalanced()
                + ", valid=" + avl.isValid());
        System.out.println("delete missing 99 -> " + avl.delete(99) + " (size=" + avl.size() + ")");
        avl.clear();
        System.out.println("clear -> empty=" + avl.isEmpty() + ", size=" + avl.size()
                + ", rotations=" + avl.getRotationCount() + ", balanced=" + avl.isBalanced());
        avl.insert(42);
        System.out.println("usable after clear: " + avl.inOrder() + " (size=" + avl.size()
                + ", height=" + avl.height() + ", rotations=" + avl.getRotationCount() + ")");

        System.out.println("\n=== MaxHeap ===");
        Heap<Integer> maxHeap = Heap.maxHeap();
        for (int k : keys) maxHeap.insert(k);
        System.out.println("heap (array layout): " + maxHeap);
        System.out.println("peek -> " + maxHeap.peek() + ", valid=" + maxHeap.isValid()
                + ", size=" + maxHeap.size());
        System.out.println("extract -> " + maxHeap.extract() + ", heap now: " + maxHeap
                + ", valid=" + maxHeap.isValid());
        System.out.println("contains(40)=" + maxHeap.contains(40)
                + ", contains(99)=" + maxHeap.contains(99));
        System.out.print("drain order: ");
        while (!maxHeap.isEmpty()) {
            System.out.print(maxHeap.extract());
            if (!maxHeap.isEmpty()) System.out.print(" -> ");
        }
        System.out.println(" (empty=" + maxHeap.isEmpty() + ")");

        System.out.println("\n=== MinHeap ===");
        Heap<Integer> minHeap = Heap.minHeap();
        for (int k : keys) minHeap.insert(k);
        System.out.println("heap (array layout): " + minHeap);
        System.out.println("peek -> " + minHeap.peek() + ", valid=" + minHeap.isValid());
        System.out.print("drain order: ");
        while (!minHeap.isEmpty()) {
            System.out.print(minHeap.extract());
            if (!minHeap.isEmpty()) System.out.print(" -> ");
        }
        System.out.println();

        System.out.println("\n=== Heapify (O(n) build) ===");
        Integer[] raw = {9, 4, 7, 1, 8, 3};
        Heap<Integer> built = Heap.heapifyMax(raw);
        System.out.println("heapifyMax{9,4,7,1,8,3}: " + built
                + ", peek=" + built.peek() + ", valid=" + built.isValid());
        System.out.println("input untouched: " + java.util.Arrays.toString(raw));
        Heap<Integer> builtMin = Heap.heapifyMin(raw);
        System.out.println("heapifyMin{9,4,7,1,8,3}: " + builtMin
                + ", peek=" + builtMin.peek() + ", valid=" + builtMin.isValid());
        // 40 inserts force the backing array past its initial capacity.
        Heap<Integer> big = Heap.minHeap();
        for (int i = 40; i >= 1; i--) big.insert(i);
        System.out.println("40 inserts (growth): size=" + big.size()
                + ", peek=" + big.peek() + ", valid=" + big.isValid());
        System.out.println("contains(25)=" + big.contains(25) + ", contains(41)=" + big.contains(41));
        big.clear();
        System.out.println("clear -> empty=" + big.isEmpty() + ", size=" + big.size()
                + ", contains(25)=" + big.contains(25));
        big.insert(99);
        System.out.println("usable after clear: peek=" + big.peek() + ", size=" + big.size());

        System.out.println("\n=== HeapSort ===");
        Integer[] unsorted = {42, 7, 19, 3, 88, 15, 64, 27};
        HeapSort.sort(unsorted);
        System.out.println("sort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(unsorted)
                + " (comparisons=" + HeapSort.lastComparisons()
                + ", swaps=" + HeapSort.lastSwaps() + ")");
        // Worst case for heap sort is still O(n log n): reverse-sorted input.
        Integer[] reversed = {90, 80, 70, 60, 50, 40, 30, 20, 10};
        HeapSort.sort(reversed);
        System.out.println("sort reverse 90..10: " + java.util.Arrays.toString(reversed)
                + ", sorted=" + HeapSort.isSorted(reversed));
        Integer[] already = {1, 2, 3, 4, 5};
        HeapSort.sort(already);
        System.out.println("sort already sorted: " + java.util.Arrays.toString(already)
                + " (comparisons=" + HeapSort.lastComparisons() + ")");
        HeapSort.sortDescending(already);
        System.out.println("sortDescending:      " + java.util.Arrays.toString(already));
        Integer[] original = {5, 2, 9, 1};
        Integer[] copy = HeapSort.sortedCopy(original);
        System.out.println("sortedCopy{5,2,9,1}: " + java.util.Arrays.toString(copy)
                + ", input untouched: " + java.util.Arrays.toString(original));
        Integer[] one = {7};
        HeapSort.sort(one);
        System.out.println("single element: " + java.util.Arrays.toString(one)
                + ", isSorted=" + HeapSort.isSorted(one));
        Integer[] empty = {};
        HeapSort.sort(empty);
        System.out.println("empty array: sorted=" + HeapSort.isSorted(empty)
                + " (size=" + empty.length + ")");
        String[] words = {"pear", "apple", "fig", "banana"};
        HeapSort.sort(words);
        System.out.println("sort strings: " + java.util.Arrays.toString(words));

        System.out.println("\n=== Sorting utilities (merge / quick / heap / shell / insertion / selection / bubble / comb / pancake / gnome / odd-even / radix / counting) ===");
        Integer[] data = {42, 7, 19, 3, 88, 15, 64, 27};
        Integer[] mergeSorted = Sorting.sortedCopy(data, Sorting.Algorithm.MERGE);
        System.out.println("mergeSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(mergeSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        System.out.println("input untouched: " + java.util.Arrays.toString(data));
        Integer[] quickSorted = Sorting.sortedCopy(data, Sorting.Algorithm.QUICK);
        System.out.println("quickSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(quickSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] heapSorted = Sorting.sortedCopy(data, Sorting.Algorithm.HEAP);
        System.out.println("heapSort{42,7,19,3,88,15,64,27}:  " + java.util.Arrays.toString(heapSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] shellSorted = Sorting.sortedCopy(data, Sorting.Algorithm.SHELL);
        System.out.println("shellSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(shellSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", moves=" + Sorting.lastSwaps() + ")");
        Integer[] insertionSorted = Sorting.sortedCopy(data, Sorting.Algorithm.INSERTION);
        System.out.println("insertionSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(insertionSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", moves=" + Sorting.lastSwaps() + ")");
        Integer[] selectionSorted = Sorting.sortedCopy(data, Sorting.Algorithm.SELECTION);
        System.out.println("selectionSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(selectionSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] bubbleSorted = Sorting.sortedCopy(data, Sorting.Algorithm.BUBBLE);
        System.out.println("bubbleSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(bubbleSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] combSorted = Sorting.sortedCopy(data, Sorting.Algorithm.COMB);
        System.out.println("combSort{42,7,19,3,88,15,64,27}:   " + java.util.Arrays.toString(combSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] pancakeSorted = Sorting.sortedCopy(data, Sorting.Algorithm.PANCAKE);
        System.out.println("pancakeSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(pancakeSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] gnomeSorted = Sorting.sortedCopy(data, Sorting.Algorithm.GNOME);
        System.out.println("gnomeSort{42,7,19,3,88,15,64,27}:   " + java.util.Arrays.toString(gnomeSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] oddEvenSorted = Sorting.sortedCopy(data, Sorting.Algorithm.ODD_EVEN);
        System.out.println("oddEvenSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(oddEvenSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] cycleSorted = Sorting.sortedCopy(data, Sorting.Algorithm.CYCLE);
        System.out.println("cycleSort{42,7,19,3,88,15,64,27}:   " + java.util.Arrays.toString(cycleSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        Integer[] timSorted = Sorting.sortedCopy(data, Sorting.Algorithm.TIM);
        System.out.println("timSort{42,7,19,3,88,15,64,27}:     " + java.util.Arrays.toString(timSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        Integer[] strandSorted = Sorting.sortedCopy(data, Sorting.Algorithm.STRAND);
        System.out.println("strandSort{42,7,19,3,88,15,64,27}:  " + java.util.Arrays.toString(strandSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        Integer[] bitonicSorted = Sorting.sortedCopy(data, Sorting.Algorithm.BITONIC);
        System.out.println("bitonicSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(bitonicSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] treeSorted = Sorting.sortedCopy(data, Sorting.Algorithm.TREE);
        System.out.println("treeSort{42,7,19,3,88,15,64,27}:    " + java.util.Arrays.toString(treeSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        Integer[] cocktailSorted = Sorting.sortedCopy(data, Sorting.Algorithm.COCKTAIL);
        System.out.println("cocktailShakerSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(cocktailSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] introSorted = Sorting.sortedCopy(data, Sorting.Algorithm.INTRO);
        System.out.println("introSort{42,7,19,3,88,15,64,27}:   " + java.util.Arrays.toString(introSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] stoogeSorted = Sorting.sortedCopy(data, Sorting.Algorithm.STOOGE);
        System.out.println("stoogeSort{42,7,19,3,88,15,64,27}:  " + java.util.Arrays.toString(stoogeSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] slowSorted = Sorting.sortedCopy(data, Sorting.Algorithm.SLOW);
        System.out.println("slowSort{42,7,19,3,88,15,64,27}:    " + java.util.Arrays.toString(slowSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", swaps=" + Sorting.lastSwaps() + ")");
        Integer[] patienceSorted = Sorting.sortedCopy(data, Sorting.Algorithm.PATIENCE);
        System.out.println("patienceSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(patienceSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        Integer[] tournamentSorted = Sorting.sortedCopy(data, Sorting.Algorithm.TOURNAMENT);
        System.out.println("tournamentSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(tournamentSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        Integer[] binaryInsertionSorted = Sorting.sortedCopy(data, Sorting.Algorithm.BINARY_INSERTION);
        System.out.println("binaryInsertionSort{42,7,19,3,88,15,64,27}: " + java.util.Arrays.toString(binaryInsertionSorted)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        int[] radixData = {170, 45, 75, 90, 802, 24, 2, 66, -5, -100};
        Sorting.radixSort(radixData);
        System.out.println("radixSort{170,45,75,90,802,24,2,66,-5,-100}: " + java.util.Arrays.toString(radixData)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        int[] countingData = {4, 2, 2, 8, 3, 3, 1, -2, 0};
        Sorting.countingSort(countingData);
        System.out.println("countingSort{4,2,2,8,3,3,1,-2,0}: " + java.util.Arrays.toString(countingData)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        int[] bucketData = {42, 7, 19, 3, 88, 15, 64, 27, -10, 42};
        Sorting.bucketSort(bucketData);
        System.out.println("bucketSort{42,7,19,3,88,15,64,27,-10,42}: " + java.util.Arrays.toString(bucketData)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        int[] pigeonholeData = {8, 3, 2, 7, 4, 6, 8, -1, 0, 3};
        Sorting.pigeonholeSort(pigeonholeData);
        System.out.println("pigeonholeSort{8,3,2,7,4,6,8,-1,0,3}: " + java.util.Arrays.toString(pigeonholeData)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        int[] flashData = {42, 7, 19, 3, 88, 15, 64, 27, -10, 42};
        Sorting.flashSort(flashData);
        System.out.println("flashSort{42,7,19,3,88,15,64,27,-10,42}: " + java.util.Arrays.toString(flashData)
                + " (comparisons=" + Sorting.lastComparisons()
                + ", writes=" + Sorting.lastSwaps() + ")");
        // All twenty-three agree, and the default sort() is merge sort.
        Integer[] defaultSorted = data.clone();
        Sorting.sort(defaultSorted);
        System.out.println("default sort == merge sort: "
                + java.util.Arrays.toString(defaultSorted).equals(java.util.Arrays.toString(mergeSorted))
                + ", isSorted=" + Sorting.isSorted(defaultSorted));
        Sorting.mergeSortDescending(defaultSorted);
        System.out.println("mergeSortDescending: " + java.util.Arrays.toString(defaultSorted)
                + ", isSortedDescending=" + Sorting.isSortedDescending(defaultSorted));
        Sorting.quickSortDescending(defaultSorted);
        System.out.println("quickSortDescending: " + java.util.Arrays.toString(defaultSorted));
        String[] wordsSorted = {"pear", "apple", "fig", "banana"};
        Sorting.quickSort(wordsSorted);
        System.out.println("quickSort strings: " + java.util.Arrays.toString(wordsSorted));
        Integer[] duplicates = {5, 2, 5, 1, 2, 5};
        Sorting.quickSort(duplicates);
        System.out.println("quickSort duplicates {5,2,5,1,2,5}: " + java.util.Arrays.toString(duplicates));
        Integer[] oneElement = {7};
        Sorting.quickSort(oneElement);
        System.out.println("quickSort single: " + java.util.Arrays.toString(oneElement));
        Integer[] emptyArray = {};
        Sorting.mergeSort(emptyArray);
        System.out.println("mergeSort empty: sorted=" + Sorting.isSorted(emptyArray));
        // Timing demo: the same 10,000-element shuffle (seed 42, so the
        // run is repeatable) through each algorithm.
        Integer[] shuffled = new Integer[10000];
        for (int i = 0; i < shuffled.length; i++) shuffled[i] = i;
        Integer[] input = Sorting.shuffledCopy(shuffled, 42);
        System.out.println("timing on 10,000 shuffled elements (seed 42):");
        for (Sorting.Algorithm algorithm : Sorting.Algorithm.values()) {
            // Stooge sort is O(n^2.71) and slow sort is worse than
            // any polynomial: on 10,000 elements both are out of
            // reach, so they get their own small-input timings
            // below instead of this loop.
            if (algorithm == Sorting.Algorithm.STOOGE) continue;
            if (algorithm == Sorting.Algorithm.SLOW) continue;
            Sorting.Timing timing = Sorting.benchmark(algorithm, input);
            System.out.println("  " + timing);
        }
        Integer[] stoogeInput = java.util.Arrays.copyOf(input, 100);
        System.out.println("  stooge sort on just the first 100 of them: "
                + Sorting.benchmark(Sorting.Algorithm.STOOGE, stoogeInput));
        // Slow sort grows faster than any polynomial: the 100
        // elements stooge sort just handled would take it about
        // 1.8 million comparisons, so it gets just 50.
        Integer[] slowInput = java.util.Arrays.copyOf(input, 50);
        System.out.println("  slow sort on just the first 50 of them: "
                + Sorting.benchmark(Sorting.Algorithm.SLOW, slowInput));
        // Quick sort's trap is sorted input -- the median-of-three pivot
        // must keep it fast instead of degrading to O(n^2).
        Sorting.Timing sortedInput = Sorting.benchmark(Sorting.Algorithm.QUICK, shuffled);
        System.out.println("  quick sort on already-sorted 10,000: " + sortedInput);
        System.out.println("  input still shuffled after benchmarks: "
                + !Sorting.isSorted(input) + " (benchmark sorts a copy)");

        System.out.println("\n=== HashTable (separate chaining) ===");
        // 1, 17 and 33 all hash to bucket 1 at capacity 16: a real collision chain.
        HashTable<Integer, String> table = new HashTable<>();
        table.put(1, "one"); table.put(17, "seventeen"); table.put(33, "thirty-three");
        table.put(5, "five");
        System.out.println("buckets: " + table);
        System.out.println("chain at bucket 1: length=" + table.chainLength(1)
                + ", get(17)=" + table.get(17) + ", get(33)=" + table.get(33));
        System.out.println("get missing 99 -> " + table.get(99)
                + ", containsKey(5)=" + table.containsKey(5)
                + ", containsValue(\"five\")=" + table.containsValue("five"));
        System.out.println("overwrite put(5,\"FIVE\") -> old=" + table.put(5, "FIVE")
                + ", get(5)=" + table.get(5) + " (size=" + table.size() + ")");
        System.out.println("remove(17) -> " + table.remove(17)
                + ", remove missing 99 -> " + table.remove(99));
        System.out.println("after remove: " + table);
        table.clear();
        System.out.println("clear(): isEmpty=" + table.isEmpty()
                + ", size=" + table.size() + ", " + table);
        table.put(42, "answer");
        System.out.println("usable after clear: get(42)=" + table.get(42));
        // 13 entries push the load past 0.75, so the table rehashes 16 -> 32.
        HashTable<String, Integer> grown = new HashTable<>();
        String[] words2 = {"alpha", "bravo", "charlie", "delta", "echo", "foxtrot",
                "golf", "hotel", "india", "juliet", "kilo", "lima", "mike"};
        for (int i = 0; i < words2.length; i++) grown.put(words2[i], i + 1);
        System.out.println("13 puts: capacity=" + grown.capacity()
                + ", size=" + grown.size()
                + ", load=" + String.format("%.2f", grown.loadFactor()));
        System.out.println("get(\"golf\")=" + grown.get("golf") + ", get(\"mike\")=" + grown.get("mike"));
        System.out.println("keys: " + grown.keys());
        HashTable<String, String> emptyTable = new HashTable<>();
        System.out.println("empty: isEmpty=" + emptyTable.isEmpty()
                + ", size=" + emptyTable.size() + ", " + emptyTable);

        System.out.println("\n=== OpenAddressingHashTable (linear probing) ===");
        // 1, 17 and 33 all hash to slot 1 at capacity 16: linear probing
        // must walk them to slots 1, 2 and 3 instead of chaining them.
        OpenAddressingHashTable<Integer, String> probe = new OpenAddressingHashTable<>();
        probe.put(1, "one");
        System.out.println("put(1):  probes=" + probe.lastProbes());
        probe.put(17, "seventeen");
        System.out.println("put(17): probes=" + probe.lastProbes() + " (collided with 1, walked to slot 2)");
        probe.put(33, "thirty-three");
        System.out.println("put(33): probes=" + probe.lastProbes() + " (walked to slot 3)");
        probe.put(5, "five");
        System.out.println("table: " + probe);
        System.out.println("get(17)=" + probe.get(17) + " (probes=" + probe.lastProbes() + ")"
                + ", get(33)=" + probe.get(33) + ", get missing 99 -> " + probe.get(99));
        System.out.println("containsKey(5)=" + probe.containsKey(5)
                + ", containsValue(\"five\")=" + probe.containsValue("five"));
        System.out.println("overwrite put(5,\"FIVE\") -> old=" + probe.put(5, "FIVE")
                + ", get(5)=" + probe.get(5) + " (size=" + probe.size() + ")");
        // The tombstone test: removing 17 must not hide 33, which probed past it.
        System.out.println("remove(17) -> " + probe.remove(17)
                + ", tombstones=" + probe.tombstoneCount()
                + ", get(33) still=" + probe.get(33) + " (probes=" + probe.lastProbes() + ")");
        System.out.println("remove missing 99 -> " + probe.remove(99));
        System.out.println("after remove: " + probe);
        probe.clear();
        System.out.println("clear(): isEmpty=" + probe.isEmpty()
                + ", tombstones=" + probe.tombstoneCount()
                + ", lastProbes=" + probe.lastProbes());
        probe.put(42, "answer");
        System.out.println("usable after clear: get(42)=" + probe.get(42)
                + " (probes=" + probe.lastProbes() + ")");
        // 13 entries push the load past 0.7, so the table rehashes 16 -> 32
        // and the tombstone is dropped in the process.
        OpenAddressingHashTable<String, Integer> grownProbe = new OpenAddressingHashTable<>();
        for (int i = 0; i < words2.length; i++) grownProbe.put(words2[i], i + 1);
        System.out.println("13 puts: capacity=" + grownProbe.capacity()
                + ", size=" + grownProbe.size()
                + ", load=" + String.format("%.2f", grownProbe.loadFactor()));
        System.out.println("get(\"golf\")=" + grownProbe.get("golf") + ", get(\"mike\")=" + grownProbe.get("mike"));
        System.out.println("keys: " + grownProbe.keys());
        OpenAddressingHashTable<String, String> emptyProbe = new OpenAddressingHashTable<>();
        System.out.println("empty: isEmpty=" + emptyProbe.isEmpty()
                + ", size=" + emptyProbe.size() + ", " + emptyProbe);

        System.out.println("\n=== Graph (adjacency list) + BFS ===");
        Graph<String> graph = new Graph<>();
        graph.addEdge("A", "B"); graph.addEdge("A", "C");
        graph.addEdge("B", "D"); graph.addEdge("C", "D"); graph.addEdge("C", "E");
        graph.addEdge("D", "F"); graph.addEdge("E", "F");
        graph.addVertex("G"); // isolated: no edges, unreachable from A
        System.out.println("adjacency list:\n" + graph);
        System.out.println("vertices=" + graph.vertexCount() + ", edges=" + graph.edgeCount()
                + ", hasEdge(A,B)=" + graph.hasEdge("A", "B")
                + ", hasEdge(A,D)=" + graph.hasEdge("A", "D"));
        System.out.println("neighbours(C)=" + graph.neighbors("C") + ", degree(C)=" + graph.degree("C"));
        System.out.println("bfs(A):         " + graph.bfs("A"));
        System.out.println("distances(A):   " + graph.bfsDistances("A"));
        System.out.println("path A -> F:    " + graph.bfsPath("A", "F") + " (shortest: 3 edges)");
        System.out.println("path A -> G:    " + graph.bfsPath("A", "G") + " (unreachable)");
        System.out.println("hasPath A -> F: " + graph.hasPath("A", "F")
                + ", hasPath A -> G: " + graph.hasPath("A", "G") + " (isolated, no path)");
        graph.addEdge("A", "B"); // duplicate: ignored, no parallel edge
        System.out.println("duplicate addEdge(A,B): edges still=" + graph.edgeCount()
                + ", duplicate addVertex(A) -> " + graph.addVertex("A"));
        graph.removeEdge("C", "E");
        System.out.println("removeEdge(C,E): edges=" + graph.edgeCount()
                + ", bfs(A) now " + graph.bfs("A"));
        graph.removeVertex("E");
        System.out.println("removeVertex(E): vertices=" + graph.vertexCount()
                + ", edges=" + graph.edgeCount() + ", hasVertex(E)=" + graph.hasVertex("E"));
        graph.clear();
        System.out.println("clear -> empty=" + graph.isEmpty()
                + ", vertices=" + graph.vertexCount() + ", edges=" + graph.edgeCount());
        graph.addEdge("A", "B");
        System.out.println("usable after clear: bfs(A)=" + graph.bfs("A"));
        // Directed: edges only go one way, so Z is a dead end from X.
        Graph<String> directed = new Graph<>(true);
        directed.addEdge("X", "Y"); directed.addEdge("Y", "Z"); directed.addEdge("X", "Z");
        System.out.println("directed: bfs(X)=" + directed.bfs("X")
                + ", bfs(Z)=" + directed.bfs("Z")
                + ", path X -> Z: " + directed.bfsPath("X", "Z"));
        try {
            graph.bfs("missing");
        } catch (IllegalArgumentException e) {
            System.out.println("bfs(missing) -> " + e.getMessage());
        }
        Graph<String> emptyGraph = new Graph<>();
        System.out.println("empty graph: isEmpty=" + emptyGraph.isEmpty()
                + ", vertices=" + emptyGraph.vertexCount() + ", edges=" + emptyGraph.edgeCount());

        System.out.println("\n=== Graph DFS + cycle detection ===");
        // Same diamond as the BFS demo, plus isolated G.
        Graph<String> dfsGraph = new Graph<>();
        dfsGraph.addEdge("A", "B"); dfsGraph.addEdge("A", "C");
        dfsGraph.addEdge("B", "D"); dfsGraph.addEdge("C", "D"); dfsGraph.addEdge("C", "E");
        dfsGraph.addEdge("D", "F"); dfsGraph.addEdge("E", "F");
        dfsGraph.addVertex("G");
        System.out.println("dfs(A):         " + dfsGraph.dfs("A")
                + " (dives B -> D -> C -> E before F)");
        System.out.println("dfs forest:     " + dfsGraph.dfsForest() + " (isolated G included)");
        System.out.println("components:     " + dfsGraph.connectedComponents() + " (isolated G is its own piece)");
        System.out.println("dfs path A->F:  " + dfsGraph.dfsPath("A", "F") + " (not the shortest: BFS gave 3 edges)");
        System.out.println("dfs path A->G:  " + dfsGraph.dfsPath("A", "G") + " (unreachable)");
        System.out.println("hasCycle:       " + dfsGraph.hasCycle() + " (A-B-D-C-A closes a loop)");
        // A tree has no cycle: DFS order and the cycle check agree.
        Graph<String> tree = new Graph<>();
        tree.addEdge("A", "B"); tree.addEdge("A", "C"); tree.addEdge("B", "D");
        System.out.println("tree dfs(A):    " + tree.dfs("A") + ", hasCycle=" + tree.hasCycle());
        // Directed: a loop X -> Y -> Z -> X is a cycle; X -> Y -> Z is not.
        Graph<String> cyclic = new Graph<>(true);
        cyclic.addEdge("X", "Y"); cyclic.addEdge("Y", "Z"); cyclic.addEdge("Z", "X");
        System.out.println("directed cycle: dfs(X)=" + cyclic.dfs("X")
                + ", hasCycle=" + cyclic.hasCycle());
        Graph<String> dag = new Graph<>(true);
        dag.addEdge("X", "Y"); dag.addEdge("Y", "Z"); dag.addEdge("X", "Z");
        System.out.println("directed acyclic: dfs(X)=" + dag.dfs("X")
                + ", hasCycle=" + dag.hasCycle());
        // A self-loop is a cycle of one vertex.
        Graph<String> loop = new Graph<>();
        loop.addEdge("S", "S");
        System.out.println("self-loop: hasCycle=" + loop.hasCycle() + ", dfs(S)=" + loop.dfs("S"));
        Graph<String> emptyCycle = new Graph<>();
        System.out.println("empty graph: hasCycle=" + emptyCycle.hasCycle()
                + ", dfs forest=" + emptyCycle.dfsForest());
        try {
            dfsGraph.dfs("missing");
        } catch (IllegalArgumentException e) {
            System.out.println("dfs(missing) -> " + e.getMessage());
        }

        System.out.println("\n=== Graph topological sort (Kahn's algorithm) ===");
        // Course prerequisites: every edge points from a prerequisite
        // to the course that needs it, so the order is a valid study plan.
        Graph<String> courses = new Graph<>(true);
        courses.addEdge("Intro to CS", "Data Structures");
        courses.addEdge("Intro to CS", "Databases");
        courses.addEdge("Data Structures", "Algorithms");
        courses.addEdge("Data Structures", "Operating Systems");
        courses.addEdge("Algorithms", "Compilers");
        courses.addEdge("Databases", "Web Development");
        System.out.println("course order: " + courses.topologicalSort()
                + " (every prerequisite comes first)");
        System.out.println("cyclic graph: " + cyclic.topologicalSort()
                + " (a cycle has no topological order)");
        System.out.println("undirected graph: " + graph.topologicalSort()
                + " (an undirected edge is a two-way dependency)");
        System.out.println("empty graph: " + emptyGraph.topologicalSort());

        System.out.println("\n=== WeightedGraph + Dijkstra ===");
        WeightedGraph<String> wgraph = new WeightedGraph<>();
        wgraph.addEdge("A", "B", 4); wgraph.addEdge("A", "C", 2);
        wgraph.addEdge("C", "B", 1); wgraph.addEdge("B", "D", 5);
        wgraph.addEdge("C", "D", 8); wgraph.addEdge("C", "E", 10);
        wgraph.addEdge("D", "E", 2); wgraph.addEdge("D", "F", 6);
        wgraph.addEdge("E", "F", 3);
        wgraph.addVertex("G"); // isolated: unreachable from A
        System.out.println("weighted adjacency list:\n" + wgraph);
        System.out.println("vertices=" + wgraph.vertexCount() + ", edges=" + wgraph.edgeCount()
                + ", weight(A,B)=" + wgraph.weight("A", "B")
                + ", weight(A,D)=" + wgraph.weight("A", "D") + " (no edge)");
        System.out.println("neighbours(C)=" + wgraph.neighbors("C") + ", degree(C)=" + wgraph.degree("C"));
        System.out.println("distances(A):   " + wgraph.dijkstraDistances("A")
                + " (B=3 via C, not 4 direct)");
        System.out.println("path A -> F:    " + wgraph.dijkstraPath("A", "F")
                + " (cost 13: A-C-B-D-E-F)");
        System.out.println("distance A -> F: " + wgraph.dijkstraDistance("A", "F")
                + " (same cost as the path, without walking it)"
                + ", distance A -> G: " + wgraph.dijkstraDistance("A", "G") + " (unreachable is NaN)");
        System.out.println("hasPath A -> F: " + wgraph.hasPath("A", "F")
                + ", hasPath A -> G: " + wgraph.hasPath("A", "G") + " (isolated, no path)");
        System.out.println("path A -> E:    " + wgraph.dijkstraPath("A", "E") + " (cost 10)");
        System.out.println("path A -> G:    " + wgraph.dijkstraPath("A", "G") + " (unreachable)");
        wgraph.addEdge("A", "B", 9); // duplicate: ignored, weight stays 4
        System.out.println("duplicate addEdge(A,B,9): weight(A,B) still=" + wgraph.weight("A", "B"));
        wgraph.setWeight("A", "B", 1);
        System.out.println("setWeight(A,B,1): distances(A) now " + wgraph.dijkstraDistances("A")
                + ", path A -> F now " + wgraph.dijkstraPath("A", "F") + " (cost 11)");
        wgraph.removeEdge("C", "D");
        System.out.println("removeEdge(C,D): edges=" + wgraph.edgeCount()
                + ", distances(A) still " + wgraph.dijkstraDistances("A"));
        wgraph.clear();
        System.out.println("clear -> empty=" + wgraph.isEmpty()
                + ", vertices=" + wgraph.vertexCount() + ", edges=" + wgraph.edgeCount());
        wgraph.addEdge("A", "B", 2);
        System.out.println("usable after clear: distances(A)=" + wgraph.dijkstraDistances("A"));
        // Directed: edges only go one way, and the two-hop route beats the direct edge.
        WeightedGraph<String> wdirected = new WeightedGraph<>(true);
        wdirected.addEdge("X", "Y", 1); wdirected.addEdge("Y", "Z", 2); wdirected.addEdge("X", "Z", 5);
        System.out.println("directed: distances(X)=" + wdirected.dijkstraDistances("X")
                + ", path X -> Z: " + wdirected.dijkstraPath("X", "Z") + " (cost 3, not 5 direct)");
        System.out.println("directed: distances(Z)=" + wdirected.dijkstraDistances("Z")
                + ", path Z -> X: " + wdirected.dijkstraPath("Z", "X") + " (no way back)");
        try {
            wgraph.addEdge("P", "Q", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("addEdge(P,Q,-1) -> " + e.getMessage());
        }
        try {
            wgraph.dijkstraDistances("missing");
        } catch (IllegalArgumentException e) {
            System.out.println("dijkstra(missing) -> " + e.getMessage());
        }
        WeightedGraph<String> emptyWeighted = new WeightedGraph<>();
        System.out.println("empty weighted graph: isEmpty=" + emptyWeighted.isEmpty()
                + ", vertices=" + emptyWeighted.vertexCount() + ", edges=" + emptyWeighted.edgeCount());

        System.out.println("\n=== Binary search utilities ===");
        int[] sorted = {1, 3, 5, 7, 9, 11, 13, 15};
        System.out.println("binarySearch{1,3,5,7,9,11,13,15}, 7 -> "
                + BinarySearch.binarySearch(sorted, 7)
                + " (comparisons=" + BinarySearch.lastComparisons() + ")");
        System.out.println("binarySearch(..., 8) -> " + BinarySearch.binarySearch(sorted, 8)
                + ", binarySearch(..., 1) -> " + BinarySearch.binarySearch(sorted, 1)
                + ", binarySearch(..., 15) -> " + BinarySearch.binarySearch(sorted, 15));
        System.out.println("binarySearch range [2, 6) for 9 -> "
                + BinarySearch.binarySearch(sorted, 9, 2, 6) + " (9 sits at index 4, inside the range)"
                + ", for 13 -> " + BinarySearch.binarySearch(sorted, 13, 2, 6) + " (13 is at index 6, outside)");
        // Duplicates: plain search may land on any copy; first/last pin the ends.
        int[] dups = {1, 2, 2, 2, 3, 4, 4, 5};
        System.out.println("dups {1,2,2,2,3,4,4,5}: firstOccurrence(2)=" + BinarySearch.firstOccurrence(dups, 2)
                + ", lastOccurrence(2)=" + BinarySearch.lastOccurrence(dups, 2)
                + ", firstOccurrence(4)=" + BinarySearch.firstOccurrence(dups, 4)
                + ", lastOccurrence(4)=" + BinarySearch.lastOccurrence(dups, 4)
                + ", firstOccurrence(6)=" + BinarySearch.firstOccurrence(dups, 6));
        System.out.println("lowerBound(2)=" + BinarySearch.lowerBound(dups, 2)
                + ", upperBound(2)=" + BinarySearch.upperBound(dups, 2)
                + " (2 occupies indexes 1..3)"
                + ", lowerBound(0)=" + BinarySearch.lowerBound(dups, 0)
                + ", upperBound(5)=" + BinarySearch.upperBound(dups, 5) + " (past the end)");
        // Rotated: {4,5,6,7,0,1,2} is {0..7} cut after 7.
        int[] rotated = {4, 5, 6, 7, 0, 1, 2};
        System.out.println("rotated {4,5,6,7,0,1,2}: search(0)=" + BinarySearch.searchRotated(rotated, 0)
                + ", search(6)=" + BinarySearch.searchRotated(rotated, 6)
                + ", search(3)=" + BinarySearch.searchRotated(rotated, 3)
                + ", findMin=" + BinarySearch.findMinRotated(rotated));
        int[] unrotated = {0, 1, 2, 4, 5, 6, 7};
        System.out.println("unrotated: search(5)=" + BinarySearch.searchRotated(unrotated, 5)
                + ", findMin=" + BinarySearch.findMinRotated(unrotated));
        int[] dupRotated = {2, 2, 2, 0, 1, 2};
        System.out.println("rotated with duplicates {2,2,2,0,1,2}: search(0)="
                + BinarySearch.searchRotated(dupRotated, 0)
                + ", search(1)=" + BinarySearch.searchRotated(dupRotated, 1)
                + ", findMin=" + BinarySearch.findMinRotated(dupRotated));
        int[] single = {42};
        System.out.println("single {42}: binarySearch(42)=" + BinarySearch.binarySearch(single, 42)
                + ", searchRotated(42)=" + BinarySearch.searchRotated(single, 42)
                + ", findMin=" + BinarySearch.findMinRotated(single));
        int[] emptySearch = {};
        System.out.println("empty: binarySearch(1)=" + BinarySearch.binarySearch(emptySearch, 1)
                + ", lowerBound(1)=" + BinarySearch.lowerBound(emptySearch, 1));
        String[] sortedWords = {"apple", "banana", "fig", "pear"};
        System.out.println("generic strings: binarySearch(\"fig\")="
                + BinarySearch.binarySearch(sortedWords, "fig")
                + ", binarySearch(\"mango\")=" + BinarySearch.binarySearch(sortedWords, "mango"));
        // Evenly spread values: interpolation guesses the slot from the
        // value itself, so it needs fewer probes than halving.
        int[] even = new int[100];
        for (int i = 0; i < even.length; i++) even[i] = i * 10;
        int evenIndex = BinarySearch.interpolationSearch(even, 730);
        System.out.println("interpolationSearch(0,10,...,990; 730) -> " + evenIndex
                + " (probes=" + BinarySearch.lastComparisons() + ")"
                + ", interpolationSearch(..., 735) -> " + BinarySearch.interpolationSearch(even, 735)
                + ", interpolationSearch(..., 1000) -> " + BinarySearch.interpolationSearch(even, 1000));
        // Exponential search gallops 1, 2, 4, ... then binary-searches
        // the bracket, so a target near the front costs O(log i).
        int nearIndex = BinarySearch.exponentialSearch(even, 30);
        System.out.println("exponentialSearch(0,10,...,990; 30) -> " + nearIndex
                + " (probes=" + BinarySearch.lastComparisons() + ")"
                + ", exponentialSearch(..., 730) -> " + BinarySearch.exponentialSearch(even, 730)
                + ", exponentialSearch(..., 735) -> " + BinarySearch.exponentialSearch(even, 735)
                + ", exponentialSearch(..., 1000) -> " + BinarySearch.exponentialSearch(even, 1000));
        try {
            BinarySearch.findMinRotated(emptySearch);
        } catch (IllegalArgumentException e) {
            System.out.println("findMinRotated(empty) -> " + e.getMessage());
        }
        try {
            BinarySearch.binarySearch(sorted, 7, 5, 2);
        } catch (IllegalArgumentException e) {
            System.out.println("binarySearch range [5, 2) -> " + e.getMessage());
        }

        System.out.println("\nAll structures working OK");
    }
}
