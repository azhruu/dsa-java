package com.azhruu.dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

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

/**
 * Unit-style assertion tests for every structure in dsa-java.
 *
 * <p>No test framework, no dependencies: a plain {@code main} plus
 * checks, so the suite runs with the same {@code javac} / {@code java}
 * commands as the demo. Each check prints only when it fails; the
 * summary at the end says how many passed and failed.
 *
 * <p>Run it:
 * <pre>
 * javac -d out $(find src -name "*.java")
 * java -cp out com.azhruu.dsa.Tests
 * </pre>
 * Exit code 0 means every check passed.
 */
public final class Tests {

    private static int passed;
    private static int failed;
    private static String section;

    private Tests() { }

    private static void section(String name) {
        section = name;
        System.out.println("\n=== " + name + " ===");
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL [" + section + "] " + name);
        }
    }

    private static void eq(String name, Object expected, Object actual) {
        check(name + " (expected " + expected + ", got " + actual + ")",
                expected == null ? actual == null : expected.equals(actual));
    }

    private static void throwsCheck(String name, Class<? extends Throwable> type, Runnable action) {
        try {
            action.run();
            check(name + " (expected " + type.getSimpleName() + ", nothing thrown)", false);
        } catch (Throwable t) {
            check(name + " (threw " + t.getClass().getSimpleName()
                    + ", expected " + type.getSimpleName() + ")", type.isInstance(t));
        }
    }

    public static void main(String[] args) {
        testSinglyLinkedList();
        testDoublyLinkedList();
        testArrayStack();
        testLinkedStack();
        testArrayQueue();
        testLinkedQueue();
        testPriorityQueue();
        testBinarySearchTree();
        testAvlTree();
        testHeap();
        testHashTable();
        testOpenAddressingHashTable();
        testSorting();
        testHeapSort();
        testBinarySearch();
        testGraph();
        testWeightedGraph();

        System.out.println("\nTests: " + passed + " passed, " + failed + " failed.");
        if (failed > 0) {
            System.out.println("Some checks failed -- see FAIL lines above.");
            System.exit(1);
        }
        System.out.println("All checks passed.");
    }

    private static void testSinglyLinkedList() {
        section("SinglyLinkedList");
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        check("starts empty", list.isEmpty() && list.size() == 0);
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addFirst(5);
        eq("addFirst/addLast order", "[5 -> 10 -> 20 -> 30]", list.toString());
        list.addAt(2, 15);
        eq("addAt(2, 15)", "[5 -> 10 -> 15 -> 20 -> 30]", list.toString());
        eq("get(2)", 15, list.get(2));
        check("contains present", list.contains(15));
        check("contains absent", !list.contains(99));
        check("remove(20)", list.remove(20));
        eq("after remove(20)", "[5 -> 10 -> 15 -> 30]", list.toString());
        check("remove missing returns false", !list.remove(99));
        eq("removeFirst", 5, list.removeFirst());
        eq("removeLast", 30, list.removeLast());
        eq("after removeLast", "[10 -> 15]", list.toString());
        SinglyLinkedList<Integer> single = new SinglyLinkedList<>();
        single.addLast(7);
        eq("removeLast on one element", 7, single.removeLast());
        check("empty after removeLast on one element", single.isEmpty());
        list.reverse();
        eq("reversed", "[15 -> 10]", list.toString());
        eq("size", 2, list.size());
        list.clear();
        check("clear empties the list", list.isEmpty() && list.size() == 0);
        list.addLast(99);
        eq("usable after clear", "[99]", list.toString());
        SinglyLinkedList<Integer> empty = new SinglyLinkedList<>();
        throwsCheck("removeFirst on empty", IllegalStateException.class, empty::removeFirst);
        throwsCheck("removeLast on empty", IllegalStateException.class, empty::removeLast);
        throwsCheck("addAt past the end", IndexOutOfBoundsException.class,
                () -> list.addAt(9, 1));
        throwsCheck("addAt negative", IndexOutOfBoundsException.class,
                () -> list.addAt(-1, 1));
    }

    private static void testDoublyLinkedList() {
        section("DoublyLinkedList");
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        check("starts empty", list.isEmpty() && list.size() == 0);
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addFirst(5);
        eq("addFirst/addLast order", "[5 <-> 10 <-> 20 <-> 30]", list.toString());
        eq("backward order", "[30 <-> 20 <-> 10 <-> 5]", list.toReverseString());
        list.addAt(2, 15);
        eq("addAt(2, 15)", "[5 <-> 10 <-> 15 <-> 20 <-> 30]", list.toString());
        eq("get(2)", 15, list.get(2));
        check("contains present", list.contains(15));
        eq("removeFirst", 5, list.removeFirst());
        eq("removeLast", 30, list.removeLast());
        check("remove(20)", list.remove(20));
        eq("after removes", "[10 <-> 15]", list.toString());
        eq("backward after removes", "[15 <-> 10]", list.toReverseString());
        list.reverse();
        eq("reversed", "[15 <-> 10]", list.toString());
        eq("reversed backward", "[10 <-> 15]", list.toReverseString());
        eq("size", 2, list.size());
        list.clear();
        check("clear empties the list", list.isEmpty() && list.size() == 0);
        list.addLast(99);
        eq("usable after clear", "[99]", list.toString());
        eq("backward usable after clear", "[99]", list.toReverseString());
    }

    private static void testArrayStack() {
        section("ArrayStack");
        ArrayStack<Integer> stack = new ArrayStack<>();
        check("starts empty", stack.isEmpty() && stack.size() == 0);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        eq("toString shows top first", "top -> 30 | 20 | 10", stack.toString());
        eq("peek", 30, stack.peek());
        check("contains present/absent", stack.contains(20) && !stack.contains(99));
        throwsCheck("contains(null)", NullPointerException.class, () -> stack.contains(null));
        eq("pop order", 30, stack.pop());
        eq("pop order", 20, stack.pop());
        eq("pop order", 10, stack.pop());
        check("empty after pops", stack.isEmpty());
        ArrayStack<Integer> empty = new ArrayStack<>();
        throwsCheck("pop on empty", IllegalStateException.class, empty::pop);
        throwsCheck("peek on empty", IllegalStateException.class, empty::peek);
        // Growth past the initial capacity, then a full LIFO drain.
        ArrayStack<Integer> big = new ArrayStack<>();
        for (int i = 0; i < 100; i++) big.push(i);
        eq("grew to 100", 100, big.size());
        boolean lifo = true;
        for (int i = 99; i >= 0; i--) lifo &= big.pop() == i;
        check("100 pushes drain in LIFO order", lifo);
        big.push(1);
        big.push(2);
        big.clear();
        check("clear empties the stack", big.isEmpty() && big.size() == 0);
        big.push(7);
        eq("usable after clear", 7, big.peek());
    }

    private static void testLinkedStack() {
        section("LinkedStack");
        LinkedStack<String> stack = new LinkedStack<>();
        check("starts empty", stack.isEmpty() && stack.size() == 0);
        stack.push("a");
        stack.push("b");
        stack.push("c");
        eq("peek", "c", stack.peek());
        check("contains present/absent", stack.contains("b") && !stack.contains("z"));
        throwsCheck("contains(null)", NullPointerException.class, () -> stack.contains(null));
        eq("pop order", "c", stack.pop());
        eq("pop order", "b", stack.pop());
        eq("pop order", "a", stack.pop());
        check("empty after pops", stack.isEmpty());
        stack.push("x");
        stack.push("y");
        stack.clear();
        check("clear empties the stack", stack.isEmpty() && stack.size() == 0);
        stack.push("z");
        eq("usable after clear", "z", stack.peek());
        LinkedStack<String> empty = new LinkedStack<>();
        throwsCheck("pop on empty", IllegalStateException.class, empty::pop);
        throwsCheck("peek on empty", IllegalStateException.class, empty::peek);
    }

    private static void testArrayQueue() {
        section("ArrayQueue");
        ArrayQueue<Integer> queue = new ArrayQueue<>();
        check("starts empty", queue.isEmpty() && queue.size() == 0);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        eq("toString shows front first", "front -> 10 | 20 | 30 <- back", queue.toString());
        eq("peek", 10, queue.peek());
        check("contains present/absent", queue.contains(20) && !queue.contains(99));
        throwsCheck("contains(null)", NullPointerException.class, () -> queue.contains(null));
        eq("dequeue order", 10, queue.dequeue());
        eq("dequeue order", 20, queue.dequeue());
        // Wrap-around: the freed slots at the front are reused.
        queue.enqueue(40);
        queue.enqueue(50);
        eq("after wrap-around", "front -> 30 | 40 | 50 <- back", queue.toString());
        check("contains across wrap-around", queue.contains(40) && !queue.contains(99));
        eq("dequeue order", 30, queue.dequeue());
        eq("dequeue order", 40, queue.dequeue());
        eq("dequeue order", 50, queue.dequeue());
        check("empty after dequeues", queue.isEmpty());
        ArrayQueue<Integer> empty = new ArrayQueue<>();
        throwsCheck("dequeue on empty", IllegalStateException.class, empty::dequeue);
        throwsCheck("peek on empty", IllegalStateException.class, empty::peek);
        // Growth past the initial capacity, then a full FIFO drain.
        ArrayQueue<Integer> big = new ArrayQueue<>();
        for (int i = 0; i < 100; i++) big.enqueue(i);
        eq("grew to 100", 100, big.size());
        boolean fifo = true;
        for (int i = 0; i < 100; i++) fifo &= big.dequeue() == i;
        check("100 enqueues drain in FIFO order", fifo);
        big.enqueue(1);
        big.enqueue(2);
        big.clear();
        check("clear empties the queue", big.isEmpty() && big.size() == 0);
        big.enqueue(7);
        eq("usable after clear", 7, big.peek());
    }

    private static void testLinkedQueue() {
        section("LinkedQueue");
        LinkedQueue<String> queue = new LinkedQueue<>();
        check("starts empty", queue.isEmpty() && queue.size() == 0);
        queue.enqueue("a");
        queue.enqueue("b");
        queue.enqueue("c");
        eq("peek", "a", queue.peek());
        check("contains present/absent", queue.contains("b") && !queue.contains("z"));
        throwsCheck("contains(null)", NullPointerException.class, () -> queue.contains(null));
        eq("dequeue order", "a", queue.dequeue());
        eq("dequeue order", "b", queue.dequeue());
        eq("dequeue order", "c", queue.dequeue());
        check("empty after dequeues", queue.isEmpty());
        queue.enqueue("x");
        queue.enqueue("y");
        queue.clear();
        check("clear empties the queue", queue.isEmpty() && queue.size() == 0);
        queue.enqueue("z");
        eq("usable after clear", "z", queue.peek());
        LinkedQueue<String> empty = new LinkedQueue<>();
        throwsCheck("dequeue on empty", IllegalStateException.class, empty::dequeue);
        throwsCheck("peek on empty", IllegalStateException.class, empty::peek);
    }

    private static void testPriorityQueue() {
        section("PriorityQueue");
        PriorityQueue<String> queue = new PriorityQueue<>();
        check("starts empty", queue.isEmpty() && queue.size() == 0);
        queue.enqueue("low", 3);
        queue.enqueue("urgent", 1);
        queue.enqueue("mid", 2);
        queue.enqueue("also-urgent", 1);
        eq("peek is highest priority", "urgent", queue.peek());
        eq("peekPriority", 1, queue.peekPriority());
        check("contains present/absent", queue.contains("mid") && !queue.contains("nope"));
        throwsCheck("contains(null)", NullPointerException.class, () -> queue.contains(null));
        // Lowest priority number first; equal priorities stay FIFO.
        List<String> drain = new ArrayList<>();
        while (!queue.isEmpty()) drain.add(queue.dequeue());
        eq("drain order", Arrays.asList("urgent", "also-urgent", "mid", "low"), drain);
        queue.enqueue("x", 2);
        queue.enqueue("y", 1);
        queue.clear();
        check("clear empties the queue", queue.isEmpty() && queue.size() == 0);
        queue.enqueue("z", 5);
        eq("usable after clear", "z", queue.peek());
        PriorityQueue<String> empty = new PriorityQueue<>();
        throwsCheck("dequeue on empty", IllegalStateException.class, empty::dequeue);
        throwsCheck("peek on empty", IllegalStateException.class, empty::peek);
        throwsCheck("peekPriority on empty", IllegalStateException.class, empty::peekPriority);
    }

    private static void testBinarySearchTree() {
        section("BinarySearchTree");
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        check("starts empty", bst.isEmpty() && bst.size() == 0);
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) check("insert " + v, bst.insert(v));
        check("duplicate insert refused", !bst.insert(50));
        eq("size after duplicate", 7, bst.size());
        eq("inOrder is sorted", Arrays.asList(20, 30, 40, 50, 60, 70, 80), bst.inOrder());
        eq("preOrder", Arrays.asList(50, 30, 20, 40, 70, 60, 80), bst.preOrder());
        eq("postOrder", Arrays.asList(20, 40, 30, 60, 80, 70, 50), bst.postOrder());
        eq("levelOrder", Arrays.asList(50, 30, 70, 20, 40, 60, 80), bst.levelOrder());
        // Height counts edges: a single node is 0, this tree is 2.
        eq("height", 2, bst.height());
        check("isValid on a built tree", bst.isValid());
        eq("min", 20, bst.min());
        eq("max", 80, bst.max());
        eq("floor of a present key", 40, bst.floor(40));
        eq("floor of a missing key", 40, bst.floor(45));
        eq("ceiling of a missing key", 50, bst.ceiling(45));
        eq("ceiling of a present key", 80, bst.ceiling(80));
        check("floor below the minimum is null", bst.floor(10) == null);
        check("ceiling above the maximum is null", bst.ceiling(90) == null);
        throwsCheck("floor null", IllegalArgumentException.class, () -> bst.floor(null));
        throwsCheck("ceiling null", IllegalArgumentException.class, () -> bst.ceiling(null));
        check("contains present", bst.contains(40));
        check("contains absent", !bst.contains(99));
        check("delete leaf (20)", bst.delete(20));
        eq("inOrder after leaf delete", Arrays.asList(30, 40, 50, 60, 70, 80), bst.inOrder());
        check("delete one-child node (30)", bst.delete(30));
        eq("inOrder after one-child delete", Arrays.asList(40, 50, 60, 70, 80), bst.inOrder());
        check("delete two-child node (70)", bst.delete(70));
        eq("inOrder after two-child delete", Arrays.asList(40, 50, 60, 80), bst.inOrder());
        check("still valid after deletes", bst.isValid());
        check("delete missing returns false", !bst.delete(99));
        bst.clear();
        check("clear empties the tree", bst.isEmpty() && bst.size() == 0);
        check("empty tree is valid", bst.isValid());
        check("contains after clear", !bst.contains(40));
        eq("inOrder after clear", Arrays.asList(), bst.inOrder());
        bst.insert(99);
        eq("usable after clear", Arrays.asList(99), bst.inOrder());
        BinarySearchTree<Integer> empty = new BinarySearchTree<>();
        eq("levelOrder on empty tree", Arrays.asList(), empty.levelOrder());
        throwsCheck("min on empty", IllegalStateException.class, empty::min);
        throwsCheck("max on empty", IllegalStateException.class, empty::max);
        throwsCheck("insert null", IllegalArgumentException.class, () -> bst.insert(null));
    }

    private static void testAvlTree() {
        section("AvlTree");
        AvlTree<Integer> avl = new AvlTree<>();
        check("starts empty", avl.isEmpty() && avl.size() == 0);
        // Ascending inserts would chain a plain BST; the AVL must stay balanced.
        for (int v = 1; v <= 7; v++) check("insert " + v, avl.insert(v));
        eq("inOrder is sorted", Arrays.asList(1, 2, 3, 4, 5, 6, 7), avl.inOrder());
        check("stays balanced", avl.isBalanced());
        check("valid after inserts", avl.isValid());
        // Height counts edges: a single node is 0, this tree is 2.
        eq("height of 7 balanced nodes", 2, avl.height());
        check("rotations happened", avl.getRotationCount() > 0);
        eq("min", 1, avl.min());
        eq("max", 7, avl.max());
        eq("floor of a present key", 4, avl.floor(4));
        eq("ceiling of a present key", 4, avl.ceiling(4));
        check("floor below the minimum is null", avl.floor(0) == null);
        check("ceiling above the maximum is null", avl.ceiling(8) == null);
        throwsCheck("floor null", IllegalArgumentException.class, () -> avl.floor(null));
        throwsCheck("ceiling null", IllegalArgumentException.class, () -> avl.ceiling(null));
        check("contains present", avl.contains(4));
        check("contains absent", !avl.contains(9));
        check("delete(4)", avl.delete(4));
        check("balanced after delete", avl.isBalanced());
        check("still valid after delete", avl.isValid());
        eq("inOrder after delete", Arrays.asList(1, 2, 3, 5, 6, 7), avl.inOrder());
        eq("floor across a deleted key", 3, avl.floor(4));
        eq("ceiling across a deleted key", 5, avl.ceiling(4));
        check("delete missing returns false", !avl.delete(9));
        avl.clear();
        check("clear empties the tree", avl.isEmpty() && avl.size() == 0);
        check("clear resets the rotation count", avl.getRotationCount() == 0);
        check("empty tree is balanced", avl.isBalanced());
        check("empty tree is valid", avl.isValid());
        avl.insert(99);
        eq("usable after clear", Arrays.asList(99), avl.inOrder());
        check("valid after clear + insert", avl.isValid());
    }

    private static void testHeap() {
        section("Heap");
        Heap<Integer> max = Heap.maxHeap();
        check("starts empty", max.isEmpty() && max.size() == 0);
        for (int v : new int[]{5, 1, 4, 2, 3}) max.insert(v);
        check("max heap valid", max.isValid());
        eq("max peek", 5, max.peek());
        List<Integer> drain = new ArrayList<>();
        while (!max.isEmpty()) drain.add(max.extract());
        eq("max extract order", Arrays.asList(5, 4, 3, 2, 1), drain);
        Heap<Integer> min = Heap.minHeap();
        for (int v : new int[]{5, 1, 4, 2, 3}) min.insert(v);
        check("min heap valid", min.isValid());
        eq("min peek", 1, min.peek());
        drain.clear();
        while (!min.isEmpty()) drain.add(min.extract());
        eq("min extract order", Arrays.asList(1, 2, 3, 4, 5), drain);
        Heap<Integer> heapified = Heap.heapifyMax(new Integer[]{3, 1, 4, 1, 5, 9});
        check("heapifyMax valid", heapified.isValid());
        eq("heapifyMax peek", 9, heapified.peek());
        Heap<Integer> heapifiedMin = Heap.heapifyMin(new Integer[]{3, 1, 4, 1, 5, 9});
        check("heapifyMin valid", heapifiedMin.isValid());
        eq("heapifyMin peek", 1, heapifiedMin.peek());
        Heap<Integer> empty = Heap.maxHeap();
        throwsCheck("extract on empty", IllegalStateException.class, empty::extract);
        throwsCheck("peek on empty", IllegalStateException.class, empty::peek);
        Heap<Integer> mixed = Heap.maxHeap();
        for (int v : new int[]{5, 1, 4, 2, 3}) mixed.insert(v);
        check("contains present", mixed.contains(4));
        check("contains absent", !mixed.contains(99));
        throwsCheck("contains null", NullPointerException.class, () -> mixed.contains(null));
        mixed.clear();
        check("clear empties", mixed.isEmpty() && mixed.size() == 0);
        check("contains after clear", !mixed.contains(4));
        check("clear keeps heap valid", mixed.isValid());
        mixed.insert(7);
        eq("usable after clear", 7, mixed.peek());
        check("contains after re-insert", mixed.contains(7));
    }

    private static void testHashTable() {
        section("HashTable (separate chaining)");
        HashTable<String, Integer> table = new HashTable<>();
        check("starts empty", table.isEmpty() && table.size() == 0);
        eq("first put returns null", null, table.put("a", 1));
        eq("overwrite returns previous", 1, table.put("a", 2));
        eq("get after overwrite", 2, table.get("a"));
        table.put("b", 3);
        check("containsKey present", table.containsKey("b"));
        check("containsKey absent", !table.containsKey("z"));
        check("containsValue present", table.containsValue(3));
        check("containsValue absent", !table.containsValue(99));
        eq("remove returns value", 2, table.remove("a"));
        eq("get after remove", null, table.get("a"));
        check("remove missing returns null", table.remove("a") == null);
        // Rehash: 100 entries must all survive and grow the bucket array.
        int initialCapacity = table.capacity();
        for (int i = 0; i < 100; i++) table.put("k" + i, i);
        eq("size after 100 puts", 101, table.size());
        check("capacity grew past " + initialCapacity, table.capacity() > initialCapacity);
        boolean allFound = true;
        for (int i = 0; i < 100; i++) allFound &= table.get("k" + i) == i;
        check("all 100 entries retrievable after rehash", allFound);
        eq("keys() covers every entry", 101, table.keys().size());
        table.clear();
        check("clear empties the table", table.isEmpty() && table.size() == 0);
        check("get after clear", table.get("k0") == null);
        table.put("fresh", 7);
        eq("usable after clear", 7, table.get("fresh"));
    }

    private static void testOpenAddressingHashTable() {
        section("OpenAddressingHashTable (linear probing)");
        OpenAddressingHashTable<String, Integer> table = new OpenAddressingHashTable<>();
        check("starts empty", table.isEmpty() && table.size() == 0);
        eq("first put returns null", null, table.put("a", 1));
        eq("overwrite returns previous", 1, table.put("a", 2));
        eq("get after overwrite", 2, table.get("a"));
        table.put("b", 3);
        check("containsKey present", table.containsKey("b"));
        check("containsKey absent", !table.containsKey("z"));
        table.get("b");
        check("lastProbes counts the get", table.lastProbes() >= 1);
        eq("remove returns value", 2, table.remove("a"));
        eq("get after remove", null, table.get("a"));
        check("tombstone left behind", table.tombstoneCount() == 1);
        check("remove missing returns null", table.remove("a") == null);
        // Rehash: 100 entries must all survive and grow the slot array.
        int initialCapacity = table.capacity();
        for (int i = 0; i < 100; i++) table.put("k" + i, i);
        eq("size after 100 puts", 101, table.size());
        check("capacity grew past " + initialCapacity, table.capacity() > initialCapacity);
        boolean allFound = true;
        for (int i = 0; i < 100; i++) allFound &= table.get("k" + i) == i;
        check("all 100 entries retrievable after rehash", allFound);
        eq("keys() covers every entry", 101, table.keys().size());
        table.clear();
        check("clear empties the table", table.isEmpty() && table.size() == 0);
        check("clear drops tombstones", table.tombstoneCount() == 0);
        check("clear resets probe count", table.lastProbes() == 0);
        check("get after clear", table.get("k0") == null);
        table.put("fresh", 7);
        eq("usable after clear", 7, table.get("fresh"));
    }

    private static void testSorting() {
        section("Sorting");
        Integer[] unsorted = {5, 2, 9, 1, 7, 3};
        List<Integer> sorted = Arrays.asList(1, 2, 3, 5, 7, 9);
        Integer[] a = unsorted.clone();
        Sorting.mergeSort(a);
        eq("mergeSort", sorted, Arrays.asList(a));
        check("mergeSort counted comparisons", Sorting.lastComparisons() > 0);
        a = unsorted.clone();
        Sorting.quickSort(a);
        eq("quickSort", sorted, Arrays.asList(a));
        a = unsorted.clone();
        Sorting.heapSort(a);
        eq("heapSort", sorted, Arrays.asList(a));
        a = unsorted.clone();
        Sorting.shellSort(a);
        eq("shellSort", sorted, Arrays.asList(a));
        check("shellSort counted comparisons", Sorting.lastComparisons() > 0);
        check("shellSort counted moves", Sorting.lastSwaps() > 0);
        a = unsorted.clone();
        Sorting.shellSortDescending(a);
        eq("shellSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.SHELL);
        eq("sort(SHELL)", sorted, Arrays.asList(a));
        Integer[] shellEmpty = {};
        Sorting.shellSort(shellEmpty);
        eq("shellSort empty array", Arrays.asList(), Arrays.asList(shellEmpty));
        Sorting.Timing shellTiming = Sorting.benchmark(Sorting.Algorithm.SHELL, unsorted.clone());
        check("benchmark reports SHELL", shellTiming.algorithm == Sorting.Algorithm.SHELL);
        a = unsorted.clone();
        Sorting.insertionSort(a);
        eq("insertionSort", sorted, Arrays.asList(a));
        check("insertionSort counted comparisons", Sorting.lastComparisons() > 0);
        check("insertionSort counted moves", Sorting.lastSwaps() > 0);
        a = unsorted.clone();
        Sorting.insertionSortDescending(a);
        eq("insertionSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.INSERTION);
        eq("sort(INSERTION)", sorted, Arrays.asList(a));
        Integer[] insertionEmpty = {};
        Sorting.insertionSort(insertionEmpty);
        eq("insertionSort empty array", Arrays.asList(), Arrays.asList(insertionEmpty));
        Integer[] insertionSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.insertionSort(insertionSortedInput);
        eq("insertionSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(insertionSortedInput));
        eq("insertionSort sorted input is O(n): n - 1 comparisons", 5L,
                Sorting.lastComparisons());
        Sorting.Timing insertionTiming = Sorting.benchmark(Sorting.Algorithm.INSERTION, unsorted.clone());
        check("benchmark reports INSERTION", insertionTiming.algorithm == Sorting.Algorithm.INSERTION);
        a = unsorted.clone();
        Sorting.selectionSort(a);
        eq("selectionSort", sorted, Arrays.asList(a));
        eq("selectionSort always n(n-1)/2 comparisons", 15L, Sorting.lastComparisons());
        check("selectionSort at most n - 1 swaps", Sorting.lastSwaps() <= 5);
        a = unsorted.clone();
        Sorting.selectionSortDescending(a);
        eq("selectionSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.SELECTION);
        eq("sort(SELECTION)", sorted, Arrays.asList(a));
        Integer[] selectionEmpty = {};
        Sorting.selectionSort(selectionEmpty);
        eq("selectionSort empty array", Arrays.asList(), Arrays.asList(selectionEmpty));
        Integer[] selectionSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.selectionSort(selectionSortedInput);
        eq("selectionSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(selectionSortedInput));
        eq("selectionSort sorted input still scans: n(n-1)/2 comparisons", 15L,
                Sorting.lastComparisons());
        eq("selectionSort sorted input makes no swaps", 0L, Sorting.lastSwaps());
        Sorting.Timing selectionTiming = Sorting.benchmark(Sorting.Algorithm.SELECTION, unsorted.clone());
        check("benchmark reports SELECTION", selectionTiming.algorithm == Sorting.Algorithm.SELECTION);
        a = unsorted.clone();
        Sorting.bubbleSort(a);
        eq("bubbleSort", sorted, Arrays.asList(a));
        check("bubbleSort counted comparisons", Sorting.lastComparisons() > 0);
        check("bubbleSort counted swaps", Sorting.lastSwaps() > 0);
        a = unsorted.clone();
        Sorting.bubbleSortDescending(a);
        eq("bubbleSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.BUBBLE);
        eq("sort(BUBBLE)", sorted, Arrays.asList(a));
        Integer[] bubbleEmpty = {};
        Sorting.bubbleSort(bubbleEmpty);
        eq("bubbleSort empty array", Arrays.asList(), Arrays.asList(bubbleEmpty));
        Integer[] bubbleSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.bubbleSort(bubbleSortedInput);
        eq("bubbleSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(bubbleSortedInput));
        eq("bubbleSort sorted input exits early: n - 1 comparisons", 5L,
                Sorting.lastComparisons());
        eq("bubbleSort sorted input makes no swaps", 0L, Sorting.lastSwaps());
        Integer[] bubbleReversed = {6, 5, 4, 3, 2, 1};
        Sorting.bubbleSort(bubbleReversed);
        eq("bubbleSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(bubbleReversed));
        eq("bubbleSort reversed is n(n-1)/2 comparisons", 15L, Sorting.lastComparisons());
        eq("bubbleSort reversed is n(n-1)/2 swaps", 15L, Sorting.lastSwaps());
        Sorting.Timing bubbleTiming = Sorting.benchmark(Sorting.Algorithm.BUBBLE, unsorted.clone());
        check("benchmark reports BUBBLE", bubbleTiming.algorithm == Sorting.Algorithm.BUBBLE);
        a = unsorted.clone();
        Sorting.combSort(a);
        eq("combSort", sorted, Arrays.asList(a));
        check("combSort counted comparisons", Sorting.lastComparisons() > 0);
        check("combSort counted swaps", Sorting.lastSwaps() > 0);
        a = unsorted.clone();
        Sorting.combSortDescending(a);
        eq("combSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.COMB);
        eq("sort(COMB)", sorted, Arrays.asList(a));
        Integer[] combEmpty = {};
        Sorting.combSort(combEmpty);
        eq("combSort empty array", Arrays.asList(), Arrays.asList(combEmpty));
        Integer[] combSingle = {7};
        Sorting.combSort(combSingle);
        eq("combSort single element", Arrays.asList(7), Arrays.asList(combSingle));
        Integer[] combSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.combSort(combSortedInput);
        eq("combSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(combSortedInput));
        // Gaps 4, 3, 2, 1: the gap still shrinks through every pass
        // even when nothing swaps, so sorted input is not O(n).
        eq("combSort sorted input still shrinks the gap: 2+3+4+5 comparisons", 14L,
                Sorting.lastComparisons());
        eq("combSort sorted input makes no swaps", 0L, Sorting.lastSwaps());
        Integer[] combReversed = {6, 5, 4, 3, 2, 1};
        Sorting.combSort(combReversed);
        eq("combSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(combReversed));
        check("combSort reversed beats bubble sort's 15 swaps",
                Sorting.lastSwaps() < 15);
        Sorting.Timing combTiming = Sorting.benchmark(Sorting.Algorithm.COMB, unsorted.clone());
        check("benchmark reports COMB", combTiming.algorithm == Sorting.Algorithm.COMB);
        a = unsorted.clone();
        Sorting.pancakeSort(a);
        eq("pancakeSort", sorted, Arrays.asList(a));
        check("pancakeSort counted comparisons", Sorting.lastComparisons() > 0);
        check("pancakeSort counted swaps", Sorting.lastSwaps() > 0);
        a = unsorted.clone();
        Sorting.pancakeSortDescending(a);
        eq("pancakeSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.PANCAKE);
        eq("sort(PANCAKE)", sorted, Arrays.asList(a));
        Integer[] pancakeEmpty = {};
        Sorting.pancakeSort(pancakeEmpty);
        eq("pancakeSort empty array", Arrays.asList(), Arrays.asList(pancakeEmpty));
        Integer[] pancakeSingle = {7};
        Sorting.pancakeSort(pancakeSingle);
        eq("pancakeSort single element", Arrays.asList(7), Arrays.asList(pancakeSingle));
        Integer[] pancakeSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.pancakeSort(pancakeSortedInput);
        eq("pancakeSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(pancakeSortedInput));
        // The maximum scan never shortens, so even sorted input
        // costs n(n - 1)/2 comparisons -- it just needs no flips.
        eq("pancakeSort sorted input still scans: n(n-1)/2 comparisons", 15L,
                Sorting.lastComparisons());
        eq("pancakeSort sorted input makes no swaps", 0L, Sorting.lastSwaps());
        Integer[] pancakeReversed = {6, 5, 4, 3, 2, 1};
        Sorting.pancakeSort(pancakeReversed);
        eq("pancakeSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(pancakeReversed));
        // One flip of the whole array sorts it: 3 pairwise swaps.
        eq("pancakeSort reversed is a single flip: 3 swaps", 3L, Sorting.lastSwaps());
        Sorting.Timing pancakeTiming = Sorting.benchmark(Sorting.Algorithm.PANCAKE, unsorted.clone());
        check("benchmark reports PANCAKE", pancakeTiming.algorithm == Sorting.Algorithm.PANCAKE);
        a = unsorted.clone();
        Sorting.gnomeSort(a);
        eq("gnomeSort", sorted, Arrays.asList(a));
        check("gnomeSort counted comparisons", Sorting.lastComparisons() > 0);
        check("gnomeSort counted swaps", Sorting.lastSwaps() > 0);
        a = unsorted.clone();
        Sorting.gnomeSortDescending(a);
        eq("gnomeSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.GNOME);
        eq("sort(GNOME)", sorted, Arrays.asList(a));
        Integer[] gnomeEmpty = {};
        Sorting.gnomeSort(gnomeEmpty);
        eq("gnomeSort empty array", Arrays.asList(), Arrays.asList(gnomeEmpty));
        Integer[] gnomeSingle = {7};
        Sorting.gnomeSort(gnomeSingle);
        eq("gnomeSort single element", Arrays.asList(7), Arrays.asList(gnomeSingle));
        Integer[] gnomeSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.gnomeSort(gnomeSortedInput);
        eq("gnomeSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(gnomeSortedInput));
        // Sorted input is one forward walk: n - 1 comparisons.
        eq("gnomeSort sorted input walks once: n-1 comparisons", 5L,
                Sorting.lastComparisons());
        eq("gnomeSort sorted input makes no swaps", 0L, Sorting.lastSwaps());
        Integer[] gnomeReversed = {6, 5, 4, 3, 2, 1};
        Sorting.gnomeSort(gnomeReversed);
        eq("gnomeSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(gnomeReversed));
        // Every pair is inverted, so every swap is forced:
        // n(n - 1)/2 of them.
        eq("gnomeSort reversed swaps every inverted pair: 15 swaps", 15L,
                Sorting.lastSwaps());
        Sorting.Timing gnomeTiming = Sorting.benchmark(Sorting.Algorithm.GNOME, unsorted.clone());
        check("benchmark reports GNOME", gnomeTiming.algorithm == Sorting.Algorithm.GNOME);
        a = unsorted.clone();
        Sorting.oddEvenSort(a);
        eq("oddEvenSort", sorted, Arrays.asList(a));
        check("oddEvenSort counted comparisons", Sorting.lastComparisons() > 0);
        check("oddEvenSort counted swaps", Sorting.lastSwaps() > 0);
        a = unsorted.clone();
        Sorting.oddEvenSortDescending(a);
        eq("oddEvenSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.ODD_EVEN);
        eq("sort(ODD_EVEN)", sorted, Arrays.asList(a));
        Integer[] oddEvenEmpty = {};
        Sorting.oddEvenSort(oddEvenEmpty);
        eq("oddEvenSort empty array", Arrays.asList(), Arrays.asList(oddEvenEmpty));
        Integer[] oddEvenSingle = {7};
        Sorting.oddEvenSort(oddEvenSingle);
        eq("oddEvenSort single element", Arrays.asList(7), Arrays.asList(oddEvenSingle));
        Integer[] oddEvenSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.oddEvenSort(oddEvenSortedInput);
        eq("oddEvenSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(oddEvenSortedInput));
        // Sorted input is one clean round of both phases: n - 1 comparisons.
        eq("oddEvenSort sorted input is one clean round: n-1 comparisons", 5L,
                Sorting.lastComparisons());
        eq("oddEvenSort sorted input makes no swaps", 0L, Sorting.lastSwaps());
        Integer[] oddEvenReversed = {6, 5, 4, 3, 2, 1};
        Sorting.oddEvenSort(oddEvenReversed);
        eq("oddEvenSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(oddEvenReversed));
        // Every adjacent swap removes exactly one inversion, and a
        // reversed array has n(n - 1)/2 of them.
        eq("oddEvenSort reversed swaps every inverted pair: 15 swaps", 15L,
                Sorting.lastSwaps());
        Sorting.Timing oddEvenTiming = Sorting.benchmark(Sorting.Algorithm.ODD_EVEN, unsorted.clone());
        check("benchmark reports ODD_EVEN", oddEvenTiming.algorithm == Sorting.Algorithm.ODD_EVEN);
        a = unsorted.clone();
        Sorting.cycleSort(a);
        eq("cycleSort", sorted, Arrays.asList(a));
        check("cycleSort counted comparisons", Sorting.lastComparisons() > 0);
        check("cycleSort counted writes", Sorting.lastSwaps() > 0);
        a = unsorted.clone();
        Sorting.cycleSortDescending(a);
        eq("cycleSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.CYCLE);
        eq("sort(CYCLE)", sorted, Arrays.asList(a));
        Integer[] cycleEmpty = {};
        Sorting.cycleSort(cycleEmpty);
        eq("cycleSort empty array", Arrays.asList(), Arrays.asList(cycleEmpty));
        Integer[] cycleSingle = {7};
        Sorting.cycleSort(cycleSingle);
        eq("cycleSort single element", Arrays.asList(7), Arrays.asList(cycleSingle));
        Integer[] cycleDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.cycleSort(cycleDuplicates);
        eq("cycleSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(cycleDuplicates));
        Integer[] cycleDuplicatesDesc = {3, 1, 3, 2, 1, 3};
        Sorting.cycleSortDescending(cycleDuplicatesDesc);
        eq("cycleSortDescending duplicates", Arrays.asList(3, 3, 3, 2, 1, 1),
                Arrays.asList(cycleDuplicatesDesc));
        Integer[] cycleSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.cycleSort(cycleSortedInput);
        eq("cycleSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(cycleSortedInput));
        // Every element is already home: nothing is written, but
        // proving it still costs n(n - 1)/2 comparisons.
        eq("cycleSort sorted input still scans: 15 comparisons", 15L,
                Sorting.lastComparisons());
        eq("cycleSort sorted input makes no writes", 0L, Sorting.lastSwaps());
        Integer[] cycleReversed = {6, 5, 4, 3, 2, 1};
        Sorting.cycleSort(cycleReversed);
        eq("cycleSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(cycleReversed));
        // Each element goes straight home in one write, and in a
        // reversed array every element is out of place: n writes.
        eq("cycleSort reversed writes each element once: 6 writes", 6L,
                Sorting.lastSwaps());
        Sorting.Timing cycleTiming = Sorting.benchmark(Sorting.Algorithm.CYCLE, unsorted.clone());
        check("benchmark reports CYCLE", cycleTiming.algorithm == Sorting.Algorithm.CYCLE);
        a = unsorted.clone();
        Sorting.timSort(a);
        eq("timSort", sorted, Arrays.asList(a));
        check("timSort counted comparisons", Sorting.lastComparisons() > 0);
        a = unsorted.clone();
        Sorting.timSortDescending(a);
        eq("timSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.TIM);
        eq("sort(TIM)", sorted, Arrays.asList(a));
        Integer[] timEmpty = {};
        Sorting.timSort(timEmpty);
        eq("timSort empty array", Arrays.asList(), Arrays.asList(timEmpty));
        Integer[] timSingle = {7};
        Sorting.timSort(timSingle);
        eq("timSort single element", Arrays.asList(7), Arrays.asList(timSingle));
        Integer[] timDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.timSort(timDuplicates);
        eq("timSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(timDuplicates));
        Integer[] timDuplicatesDesc = {3, 1, 3, 2, 1, 3};
        Sorting.timSortDescending(timDuplicatesDesc);
        eq("timSortDescending duplicates", Arrays.asList(3, 3, 3, 2, 1, 1),
                Arrays.asList(timDuplicatesDesc));
        // Longer than one minimum run, with natural runs inside:
        // merging must still produce the fully sorted array.
        Integer[] timLong = new Integer[100];
        for (int i = 0; i < timLong.length; i++) timLong[i] = (i * 37) % 100;
        Sorting.timSort(timLong);
        check("timSort 100 elements with runs", Sorting.isSorted(timLong));
        Integer[] timSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.timSort(timSortedInput);
        eq("timSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(timSortedInput));
        // Sorted input is one natural run: n - 1 comparisons, no writes.
        eq("timSort sorted input is one run: 5 comparisons", 5L,
                Sorting.lastComparisons());
        eq("timSort sorted input makes no writes", 0L, Sorting.lastSwaps());
        Integer[] timReversed = {6, 5, 4, 3, 2, 1};
        Sorting.timSort(timReversed);
        eq("timSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(timReversed));
        // Reversed input is one strictly descending run, reversed in
        // place: n - 1 comparisons and floor(n / 2) swaps.
        eq("timSort reversed is one run: 5 comparisons", 5L,
                Sorting.lastComparisons());
        eq("timSort reversed reverses the run: 3 swaps", 3L,
                Sorting.lastSwaps());
        Sorting.Timing timTiming = Sorting.benchmark(Sorting.Algorithm.TIM, unsorted.clone());
        check("benchmark reports TIM", timTiming.algorithm == Sorting.Algorithm.TIM);
        a = unsorted.clone();
        Sorting.strandSort(a);
        eq("strandSort", sorted, Arrays.asList(a));
        check("strandSort counted comparisons", Sorting.lastComparisons() > 0);
        a = unsorted.clone();
        Sorting.strandSortDescending(a);
        eq("strandSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.STRAND);
        eq("sort(STRAND)", sorted, Arrays.asList(a));
        Integer[] strandEmpty = {};
        Sorting.strandSort(strandEmpty);
        eq("strandSort empty array", Arrays.asList(), Arrays.asList(strandEmpty));
        Integer[] strandSingle = {7};
        Sorting.strandSort(strandSingle);
        eq("strandSort single element", Arrays.asList(7), Arrays.asList(strandSingle));
        Integer[] strandDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.strandSort(strandDuplicates);
        eq("strandSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(strandDuplicates));
        Integer[] strandDuplicatesDesc = {3, 1, 3, 2, 1, 3};
        Sorting.strandSortDescending(strandDuplicatesDesc);
        eq("strandSortDescending duplicates", Arrays.asList(3, 3, 3, 2, 1, 1),
                Arrays.asList(strandDuplicatesDesc));
        Integer[] strandLong = new Integer[100];
        for (int i = 0; i < strandLong.length; i++) strandLong[i] = (i * 37) % 100;
        Sorting.strandSort(strandLong);
        check("strandSort 100 elements", Sorting.isSorted(strandLong));
        Integer[] strandSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.strandSort(strandSortedInput);
        eq("strandSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(strandSortedInput));
        // Sorted input is one strand merged into an empty result:
        // n - 1 comparisons and n writes.
        eq("strandSort sorted input is one strand: 5 comparisons", 5L,
                Sorting.lastComparisons());
        eq("strandSort sorted input writes each element once: 6 writes", 6L,
                Sorting.lastSwaps());
        Integer[] strandReversed = {6, 5, 4, 3, 2, 1};
        Sorting.strandSort(strandReversed);
        eq("strandSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(strandReversed));
        // Reversed input: every strand is one element, so the scans
        // cost 5+4+3+2+1 comparisons and the merges 5 more; the
        // merged result is rewritten at sizes 1..6 (21 writes).
        eq("strandSort reversed comparisons", 20L, Sorting.lastComparisons());
        eq("strandSort reversed writes", 21L, Sorting.lastSwaps());
        Sorting.Timing strandTiming = Sorting.benchmark(Sorting.Algorithm.STRAND, unsorted.clone());
        check("benchmark reports STRAND", strandTiming.algorithm == Sorting.Algorithm.STRAND);
        a = unsorted.clone();
        Sorting.bitonicSort(a);
        eq("bitonicSort", sorted, Arrays.asList(a));
        check("bitonicSort counted comparisons", Sorting.lastComparisons() > 0);
        a = unsorted.clone();
        Sorting.bitonicSortDescending(a);
        eq("bitonicSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.BITONIC);
        eq("sort(BITONIC)", sorted, Arrays.asList(a));
        Integer[] bitonicEmpty = {};
        Sorting.bitonicSort(bitonicEmpty);
        eq("bitonicSort empty array", Arrays.asList(), Arrays.asList(bitonicEmpty));
        Integer[] bitonicSingle = {7};
        Sorting.bitonicSort(bitonicSingle);
        eq("bitonicSort single element", Arrays.asList(7), Arrays.asList(bitonicSingle));
        Integer[] bitonicDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.bitonicSort(bitonicDuplicates);
        eq("bitonicSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(bitonicDuplicates));
        Integer[] bitonicDuplicatesDesc = {3, 1, 3, 2, 1, 3};
        Sorting.bitonicSortDescending(bitonicDuplicatesDesc);
        eq("bitonicSortDescending duplicates", Arrays.asList(3, 3, 3, 2, 1, 1),
                Arrays.asList(bitonicDuplicatesDesc));
        // Any length works, not just powers of two: every size up
        // to 65, ascending and descending, against Arrays.sort.
        boolean bitonicAllSizes = true;
        for (int n = 0; n <= 65 && bitonicAllSizes; n++) {
            Integer[] bitonicN = new Integer[n];
            for (int i = 0; i < n; i++) bitonicN[i] = (i * 37 + n * 11) % 23;
            Integer[] bitonicExpected = bitonicN.clone();
            Arrays.sort(bitonicExpected);
            Sorting.bitonicSort(bitonicN);
            if (!Arrays.equals(bitonicExpected, bitonicN)) bitonicAllSizes = false;
            Sorting.bitonicSortDescending(bitonicN);
            for (int i = 1; i < n; i++) {
                if (bitonicN[i - 1] < bitonicN[i]) bitonicAllSizes = false;
            }
        }
        check("bitonicSort every size 0..65, both directions", bitonicAllSizes);
        Integer[] bitonicSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.bitonicSort(bitonicSortedInput);
        eq("bitonicSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(bitonicSortedInput));
        // The network is fixed: sorted input still makes all 13
        // comparisons for n = 6 (and 4 swaps building bitonic
        // sequences), exactly as many comparisons as reversed.
        eq("bitonicSort sorted input comparisons", 13L, Sorting.lastComparisons());
        eq("bitonicSort sorted input swaps", 4L, Sorting.lastSwaps());
        Integer[] bitonicReversed = {6, 5, 4, 3, 2, 1};
        Sorting.bitonicSort(bitonicReversed);
        eq("bitonicSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(bitonicReversed));
        eq("bitonicSort reversed comparisons match sorted", 13L,
                Sorting.lastComparisons());
        eq("bitonicSort reversed swaps", 9L, Sorting.lastSwaps());
        Sorting.Timing bitonicTiming = Sorting.benchmark(Sorting.Algorithm.BITONIC, unsorted.clone());
        check("benchmark reports BITONIC", bitonicTiming.algorithm == Sorting.Algorithm.BITONIC);
        a = unsorted.clone();
        Sorting.treeSort(a);
        eq("treeSort", sorted, Arrays.asList(a));
        check("treeSort counted comparisons", Sorting.lastComparisons() > 0);
        eq("treeSort writes each element back once", (long) a.length, Sorting.lastSwaps());
        a = unsorted.clone();
        Sorting.treeSortDescending(a);
        eq("treeSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.TREE);
        eq("sort(TREE)", sorted, Arrays.asList(a));
        Integer[] treeEmpty = {};
        Sorting.treeSort(treeEmpty);
        eq("treeSort empty array", Arrays.asList(), Arrays.asList(treeEmpty));
        Integer[] treeSingle = {7};
        Sorting.treeSort(treeSingle);
        eq("treeSort single element", Arrays.asList(7), Arrays.asList(treeSingle));
        Integer[] treeDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.treeSort(treeDuplicates);
        eq("treeSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(treeDuplicates));
        Integer[] treeDuplicatesDesc = {3, 1, 3, 2, 1, 3};
        Sorting.treeSortDescending(treeDuplicatesDesc);
        eq("treeSortDescending duplicates", Arrays.asList(3, 3, 3, 2, 1, 1),
                Arrays.asList(treeDuplicatesDesc));
        // Every size up to 65, both directions, against Arrays.sort.
        boolean treeAllSizes = true;
        for (int n = 0; n <= 65 && treeAllSizes; n++) {
            Integer[] treeN = new Integer[n];
            for (int i = 0; i < n; i++) treeN[i] = (i * 37 + n * 11) % 23;
            Integer[] treeExpected = treeN.clone();
            Arrays.sort(treeExpected);
            Sorting.treeSort(treeN);
            if (!Arrays.equals(treeExpected, treeN)) treeAllSizes = false;
            Sorting.treeSortDescending(treeN);
            for (int i = 1; i < n; i++) {
                if (treeN[i - 1] < treeN[i]) treeAllSizes = false;
            }
        }
        check("treeSort every size 0..65, both directions", treeAllSizes);
        // Sorted input builds a degenerate tree: inserting the k-th
        // element walks past all k - 1 before it, so n = 6 costs
        // 1+2+3+4+5 = 15 comparisons -- the O(n^2) worst case.
        Integer[] treeSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.treeSort(treeSortedInput);
        eq("treeSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(treeSortedInput));
        eq("treeSort sorted input comparisons (degenerate tree)", 15L,
                Sorting.lastComparisons());
        Integer[] treeReversed = {6, 5, 4, 3, 2, 1};
        Sorting.treeSort(treeReversed);
        eq("treeSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(treeReversed));
        eq("treeSort reversed comparisons (degenerate tree)", 15L,
                Sorting.lastComparisons());
        Sorting.Timing treeTiming = Sorting.benchmark(Sorting.Algorithm.TREE, unsorted.clone());
        check("benchmark reports TREE", treeTiming.algorithm == Sorting.Algorithm.TREE);
        a = unsorted.clone();
        Sorting.cocktailShakerSort(a);
        eq("cocktailShakerSort", sorted, Arrays.asList(a));
        check("cocktailShakerSort counted comparisons", Sorting.lastComparisons() > 0);
        check("cocktailShakerSort counted swaps", Sorting.lastSwaps() > 0);
        a = unsorted.clone();
        Sorting.cocktailShakerSortDescending(a);
        eq("cocktailShakerSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.COCKTAIL);
        eq("sort(COCKTAIL)", sorted, Arrays.asList(a));
        Integer[] cocktailEmpty = {};
        Sorting.cocktailShakerSort(cocktailEmpty);
        eq("cocktailShakerSort empty array", Arrays.asList(), Arrays.asList(cocktailEmpty));
        Integer[] cocktailSingle = {7};
        Sorting.cocktailShakerSort(cocktailSingle);
        eq("cocktailShakerSort single element", Arrays.asList(7), Arrays.asList(cocktailSingle));
        Integer[] cocktailDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.cocktailShakerSort(cocktailDuplicates);
        eq("cocktailShakerSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(cocktailDuplicates));
        Integer[] cocktailDuplicatesDesc = {3, 1, 3, 2, 1, 3};
        Sorting.cocktailShakerSortDescending(cocktailDuplicatesDesc);
        eq("cocktailShakerSortDescending duplicates", Arrays.asList(3, 3, 3, 2, 1, 1),
                Arrays.asList(cocktailDuplicatesDesc));
        // Every size up to 65, both directions, against Arrays.sort.
        boolean cocktailAllSizes = true;
        for (int n = 0; n <= 65 && cocktailAllSizes; n++) {
            Integer[] cocktailN = new Integer[n];
            for (int i = 0; i < n; i++) cocktailN[i] = (i * 37 + n * 11) % 23;
            Integer[] cocktailExpected = cocktailN.clone();
            Arrays.sort(cocktailExpected);
            Sorting.cocktailShakerSort(cocktailN);
            if (!Arrays.equals(cocktailExpected, cocktailN)) cocktailAllSizes = false;
            Sorting.cocktailShakerSortDescending(cocktailN);
            for (int i = 1; i < n; i++) {
                if (cocktailN[i - 1] < cocktailN[i]) cocktailAllSizes = false;
            }
        }
        check("cocktailShakerSort every size 0..65, both directions", cocktailAllSizes);
        Integer[] cocktailSortedInput = {1, 2, 3, 4, 5, 6};
        Sorting.cocktailShakerSort(cocktailSortedInput);
        eq("cocktailShakerSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(cocktailSortedInput));
        eq("cocktailShakerSort sorted input exits early: n - 1 comparisons", 5L,
                Sorting.lastComparisons());
        eq("cocktailShakerSort sorted input makes no swaps", 0L, Sorting.lastSwaps());
        Integer[] cocktailReversed = {6, 5, 4, 3, 2, 1};
        Sorting.cocktailShakerSort(cocktailReversed);
        eq("cocktailShakerSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(cocktailReversed));
        eq("cocktailShakerSort reversed is n(n-1)/2 comparisons", 15L,
                Sorting.lastComparisons());
        eq("cocktailShakerSort reversed is n(n-1)/2 swaps", 15L, Sorting.lastSwaps());
        // The turtle case: a small value at the right end. Bubble
        // sort crawls it left one step per pass (15 comparisons);
        // the backward pass carries it home in one sweep, and one
        // clean forward pass confirms it (5 + 4 + 3 = 12).
        Integer[] cocktailTurtle = {2, 3, 4, 5, 6, 1};
        Sorting.cocktailShakerSort(cocktailTurtle);
        eq("cocktailShakerSort turtle", Arrays.asList(1, 2, 3, 4, 5, 6),
                Arrays.asList(cocktailTurtle));
        eq("cocktailShakerSort turtle comparisons beat bubble sort's 15", 12L,
                Sorting.lastComparisons());
        Sorting.Timing cocktailTiming = Sorting.benchmark(Sorting.Algorithm.COCKTAIL, unsorted.clone());
        check("benchmark reports COCKTAIL", cocktailTiming.algorithm == Sorting.Algorithm.COCKTAIL);
        a = unsorted.clone();
        Sorting.introSort(a);
        eq("introSort", sorted, Arrays.asList(a));
        check("introSort counted comparisons", Sorting.lastComparisons() > 0);
        a = unsorted.clone();
        Sorting.introSortDescending(a);
        eq("introSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.INTRO);
        eq("sort(INTRO)", sorted, Arrays.asList(a));
        Integer[] introEmpty = {};
        Sorting.introSort(introEmpty);
        eq("introSort empty array", Arrays.asList(), Arrays.asList(introEmpty));
        Integer[] introSingle = {7};
        Sorting.introSort(introSingle);
        eq("introSort single element", Arrays.asList(7), Arrays.asList(introSingle));
        Integer[] introDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.introSort(introDuplicates);
        eq("introSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(introDuplicates));
        // Every size up to 130, both directions, against Arrays.sort:
        // past the insertion-sort cutoff of 16 the quick-sort
        // partitioning (and, on bad splits, the heap fallback) runs.
        boolean introAllSizes = true;
        for (int n = 0; n <= 130 && introAllSizes; n++) {
            Integer[] introN = new Integer[n];
            for (int i = 0; i < n; i++) introN[i] = (i * 37 + n * 11) % 23;
            Integer[] introExpected = introN.clone();
            Arrays.sort(introExpected);
            Sorting.introSort(introN);
            if (!Arrays.equals(introExpected, introN)) introAllSizes = false;
            Sorting.introSortDescending(introN);
            for (int i = 1; i < n; i++) {
                if (introN[i - 1] < introN[i]) introAllSizes = false;
            }
        }
        check("introSort every size 0..130, both directions", introAllSizes);
        // All-equal input is quick sort's worst split (the pivot
        // lands at one end every time), so the depth limit runs out
        // and heap sort finishes the range: still sorted, and the
        // comparison count stays O(n log n), nowhere near n^2/2.
        Integer[] introAllEqual = new Integer[1000];
        Arrays.fill(introAllEqual, 7);
        Sorting.introSort(introAllEqual);
        check("introSort all-equal 1000 stays sorted", Sorting.isSorted(introAllEqual));
        check("introSort all-equal comparisons are O(n log n), not O(n^2)",
                Sorting.lastComparisons() < 1000L * 40);
        Integer[] introLarge = new Integer[5000];
        for (int i = 0; i < introLarge.length; i++) introLarge[i] = (i * 7919) % 5000;
        Integer[] introLargeExpected = introLarge.clone();
        Arrays.sort(introLargeExpected);
        Sorting.introSort(introLarge);
        check("introSort 5000 shuffled", Arrays.equals(introLargeExpected, introLarge));
        Sorting.Timing introTiming = Sorting.benchmark(Sorting.Algorithm.INTRO, unsorted.clone());
        check("benchmark reports INTRO", introTiming.algorithm == Sorting.Algorithm.INTRO);
        a = unsorted.clone();
        Sorting.stoogeSort(a);
        eq("stoogeSort", sorted, Arrays.asList(a));
        check("stoogeSort counted comparisons", Sorting.lastComparisons() > 0);
        a = unsorted.clone();
        Sorting.stoogeSortDescending(a);
        eq("stoogeSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.STOOGE);
        eq("sort(STOOGE)", sorted, Arrays.asList(a));
        Integer[] stoogeEmpty = {};
        Sorting.stoogeSort(stoogeEmpty);
        eq("stoogeSort empty array", Arrays.asList(), Arrays.asList(stoogeEmpty));
        Integer[] stoogeSingle = {7};
        Sorting.stoogeSort(stoogeSingle);
        eq("stoogeSort single element", Arrays.asList(7), Arrays.asList(stoogeSingle));
        Integer[] stoogeDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.stoogeSort(stoogeDuplicates);
        eq("stoogeSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(stoogeDuplicates));
        Integer[] stoogeDuplicatesDesc = {3, 1, 3, 2, 1, 3};
        Sorting.stoogeSortDescending(stoogeDuplicatesDesc);
        eq("stoogeSortDescending duplicates", Arrays.asList(3, 3, 3, 2, 1, 1),
                Arrays.asList(stoogeDuplicatesDesc));
        // Every size up to 65, both directions, against Arrays.sort:
        // the two-thirds overlap only lines up at some sizes, so the
        // small sizes (where length / 3 truncates) matter most.
        boolean stoogeAllSizes = true;
        for (int n = 0; n <= 65 && stoogeAllSizes; n++) {
            Integer[] stoogeN = new Integer[n];
            for (int i = 0; i < n; i++) stoogeN[i] = (i * 37 + n * 11) % 23;
            Integer[] stoogeExpected = stoogeN.clone();
            Arrays.sort(stoogeExpected);
            Sorting.stoogeSort(stoogeN);
            if (!Arrays.equals(stoogeExpected, stoogeN)) stoogeAllSizes = false;
            Sorting.stoogeSortDescending(stoogeN);
            for (int i = 1; i < n; i++) {
                if (stoogeN[i - 1] < stoogeN[i]) stoogeAllSizes = false;
            }
        }
        check("stoogeSort every size 0..65, both directions", stoogeAllSizes);
        // Sorted input gets no discount: stooge sort never checks
        // whether a range is already in order, so it makes exactly
        // as many comparisons on sorted input as on reversed input
        // (and no swaps on the sorted one).
        Integer[] stoogeSortedInput = {1, 2, 3, 4, 5, 6, 7, 8};
        Sorting.stoogeSort(stoogeSortedInput);
        eq("stoogeSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8),
                Arrays.asList(stoogeSortedInput));
        long stoogeSortedComparisons = Sorting.lastComparisons();
        eq("stoogeSort sorted input makes no swaps", 0L, Sorting.lastSwaps());
        Integer[] stoogeReversed = {8, 7, 6, 5, 4, 3, 2, 1};
        Sorting.stoogeSort(stoogeReversed);
        eq("stoogeSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8),
                Arrays.asList(stoogeReversed));
        eq("stoogeSort comparisons do not depend on the values",
                stoogeSortedComparisons, Sorting.lastComparisons());
        Sorting.Timing stoogeTiming = Sorting.benchmark(Sorting.Algorithm.STOOGE, unsorted.clone());
        check("benchmark reports STOOGE", stoogeTiming.algorithm == Sorting.Algorithm.STOOGE);
        a = unsorted.clone();
        Sorting.slowSort(a);
        eq("slowSort", sorted, Arrays.asList(a));
        check("slowSort counted comparisons", Sorting.lastComparisons() > 0);
        a = unsorted.clone();
        Sorting.slowSortDescending(a);
        eq("slowSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.SLOW);
        eq("sort(SLOW)", sorted, Arrays.asList(a));
        Integer[] slowEmpty = {};
        Sorting.slowSort(slowEmpty);
        eq("slowSort empty array", Arrays.asList(), Arrays.asList(slowEmpty));
        Integer[] slowSingle = {7};
        Sorting.slowSort(slowSingle);
        eq("slowSort single element", Arrays.asList(7), Arrays.asList(slowSingle));
        Integer[] slowDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.slowSort(slowDuplicates);
        eq("slowSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(slowDuplicates));
        Integer[] slowDuplicatesDesc = {3, 1, 3, 2, 1, 3};
        Sorting.slowSortDescending(slowDuplicatesDesc);
        eq("slowSortDescending duplicates", Arrays.asList(3, 3, 3, 2, 1, 1),
                Arrays.asList(slowDuplicatesDesc));
        // Every size up to 20, both directions, against Arrays.sort.
        // The cap is low on purpose: slow sort is superpolynomial,
        // so sizes that are trivial for the other sorts grow fast
        // (100 elements already need about 1.8 million comparisons).
        boolean slowAllSizes = true;
        for (int n = 0; n <= 20 && slowAllSizes; n++) {
            Integer[] slowN = new Integer[n];
            for (int i = 0; i < n; i++) slowN[i] = (i * 37 + n * 11) % 23;
            Integer[] slowExpected = slowN.clone();
            Arrays.sort(slowExpected);
            Sorting.slowSort(slowN);
            if (!Arrays.equals(slowExpected, slowN)) slowAllSizes = false;
            Sorting.slowSortDescending(slowN);
            for (int i = 1; i < n; i++) {
                if (slowN[i - 1] < slowN[i]) slowAllSizes = false;
            }
        }
        check("slowSort every size 0..20, both directions", slowAllSizes);
        // Sorted input gets no discount: the recursion shape depends
        // only on n, so sorted and reversed input of the same size
        // make exactly as many comparisons (and sorted makes none
        // of the swaps).
        Integer[] slowSortedInput = {1, 2, 3, 4, 5, 6, 7, 8};
        Sorting.slowSort(slowSortedInput);
        eq("slowSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8),
                Arrays.asList(slowSortedInput));
        long slowSortedComparisons = Sorting.lastComparisons();
        eq("slowSort sorted input makes no swaps", 0L, Sorting.lastSwaps());
        Integer[] slowReversed = {8, 7, 6, 5, 4, 3, 2, 1};
        Sorting.slowSort(slowReversed);
        eq("slowSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8),
                Arrays.asList(slowReversed));
        eq("slowSort comparisons do not depend on the values",
                slowSortedComparisons, Sorting.lastComparisons());
        Sorting.Timing slowTiming = Sorting.benchmark(Sorting.Algorithm.SLOW, unsorted.clone());
        check("benchmark reports SLOW", slowTiming.algorithm == Sorting.Algorithm.SLOW);

        a = unsorted.clone();
        Sorting.patienceSort(a);
        eq("patienceSort", sorted, Arrays.asList(a));
        check("patienceSort counted comparisons", Sorting.lastComparisons() > 0);
        eq("patienceSort writes each element back once",
                (long) unsorted.length, Sorting.lastSwaps());
        a = unsorted.clone();
        Sorting.patienceSortDescending(a);
        eq("patienceSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.PATIENCE);
        eq("sort(PATIENCE)", sorted, Arrays.asList(a));
        Integer[] patienceEmpty = {};
        Sorting.patienceSort(patienceEmpty);
        eq("patienceSort empty array", Arrays.asList(), Arrays.asList(patienceEmpty));
        Integer[] patienceSingle = {7};
        Sorting.patienceSort(patienceSingle);
        eq("patienceSort single element", Arrays.asList(7), Arrays.asList(patienceSingle));
        Integer[] patienceDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.patienceSort(patienceDuplicates);
        eq("patienceSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(patienceDuplicates));
        Integer[] patienceDuplicatesDesc = {3, 1, 3, 2, 1, 3};
        Sorting.patienceSortDescending(patienceDuplicatesDesc);
        eq("patienceSortDescending duplicates", Arrays.asList(3, 3, 3, 2, 1, 1),
                Arrays.asList(patienceDuplicatesDesc));
        // Every size up to 100, both directions, against Arrays.sort.
        boolean patienceAllSizes = true;
        for (int n = 0; n <= 100 && patienceAllSizes; n++) {
            Integer[] patienceN = new Integer[n];
            for (int i = 0; i < n; i++) patienceN[i] = (i * 37 + n * 11) % 23;
            Integer[] patienceExpected = patienceN.clone();
            Arrays.sort(patienceExpected);
            Sorting.patienceSort(patienceN);
            if (!Arrays.equals(patienceExpected, patienceN)) patienceAllSizes = false;
            Sorting.patienceSortDescending(patienceN);
            for (int i = 1; i < n; i++) {
                if (patienceN[i - 1] < patienceN[i]) patienceAllSizes = false;
            }
        }
        check("patienceSort every size 0..100, both directions", patienceAllSizes);
        // Reversed input is patience sort's best case: every element
        // lands on the one pile, so dealing costs one comparison
        // per element after the first and taking the pile apart
        // costs none -- fewer comparisons than the same values in
        // sorted order, which start a new pile for every element.
        Integer[] patienceReversed = {8, 7, 6, 5, 4, 3, 2, 1};
        Sorting.patienceSort(patienceReversed);
        eq("patienceSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8),
                Arrays.asList(patienceReversed));
        long patienceReversedComparisons = Sorting.lastComparisons();
        Integer[] patienceSortedInput = {1, 2, 3, 4, 5, 6, 7, 8};
        Sorting.patienceSort(patienceSortedInput);
        eq("patienceSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8),
                Arrays.asList(patienceSortedInput));
        check("patienceSort reversed input is cheaper than sorted",
                patienceReversedComparisons < Sorting.lastComparisons());
        Sorting.Timing patienceTiming = Sorting.benchmark(Sorting.Algorithm.PATIENCE, unsorted.clone());
        check("benchmark reports PATIENCE", patienceTiming.algorithm == Sorting.Algorithm.PATIENCE);

        a = unsorted.clone();
        Sorting.tournamentSort(a);
        eq("tournamentSort", sorted, Arrays.asList(a));
        check("tournamentSort counted comparisons", Sorting.lastComparisons() > 0);
        eq("tournamentSort writes each element back once",
                (long) unsorted.length, Sorting.lastSwaps());
        a = unsorted.clone();
        Sorting.tournamentSortDescending(a);
        eq("tournamentSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.TOURNAMENT);
        eq("sort(TOURNAMENT)", sorted, Arrays.asList(a));
        Integer[] tournamentEmpty = {};
        Sorting.tournamentSort(tournamentEmpty);
        eq("tournamentSort empty array", Arrays.asList(), Arrays.asList(tournamentEmpty));
        Integer[] tournamentSingle = {7};
        Sorting.tournamentSort(tournamentSingle);
        eq("tournamentSort single element", Arrays.asList(7), Arrays.asList(tournamentSingle));
        Integer[] tournamentDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.tournamentSort(tournamentDuplicates);
        eq("tournamentSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(tournamentDuplicates));
        Integer[] tournamentDuplicatesDesc = {3, 1, 3, 2, 1, 3};
        Sorting.tournamentSortDescending(tournamentDuplicatesDesc);
        eq("tournamentSortDescending duplicates", Arrays.asList(3, 3, 3, 2, 1, 1),
                Arrays.asList(tournamentDuplicatesDesc));
        // Every size up to 100, both directions, against Arrays.sort.
        // Sizes that are not powers of two exercise the byes padding
        // the bracket leaves.
        boolean tournamentAllSizes = true;
        for (int n = 0; n <= 100 && tournamentAllSizes; n++) {
            Integer[] tournamentN = new Integer[n];
            for (int i = 0; i < n; i++) tournamentN[i] = (i * 37 + n * 11) % 23;
            Integer[] tournamentExpected = tournamentN.clone();
            Arrays.sort(tournamentExpected);
            Sorting.tournamentSort(tournamentN);
            if (!Arrays.equals(tournamentExpected, tournamentN)) tournamentAllSizes = false;
            Sorting.tournamentSortDescending(tournamentN);
            for (int i = 1; i < n; i++) {
                if (tournamentN[i - 1] < tournamentN[i]) tournamentAllSizes = false;
            }
        }
        check("tournamentSort every size 0..100, both directions", tournamentAllSizes);
        // Sorted input gets no discount: the bracket shape depends
        // only on n, so already-sorted input still plays every
        // match on the way to each champion.
        Integer[] tournamentSortedInput = {1, 2, 3, 4, 5, 6, 7, 8};
        Sorting.tournamentSort(tournamentSortedInput);
        eq("tournamentSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8),
                Arrays.asList(tournamentSortedInput));
        check("tournamentSort sorted input still plays matches",
                Sorting.lastComparisons() > 8);
        Integer[] tournamentReversed = {8, 7, 6, 5, 4, 3, 2, 1};
        Sorting.tournamentSort(tournamentReversed);
        eq("tournamentSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8),
                Arrays.asList(tournamentReversed));
        Sorting.Timing tournamentTiming = Sorting.benchmark(Sorting.Algorithm.TOURNAMENT, unsorted.clone());
        check("benchmark reports TOURNAMENT", tournamentTiming.algorithm == Sorting.Algorithm.TOURNAMENT);
        Integer[] binaryInsertionData = {5, 3, 9, 1, 7, 2};
        Sorting.binaryInsertionSort(binaryInsertionData);
        eq("binaryInsertionSort", sorted, Arrays.asList(binaryInsertionData));
        check("binaryInsertionSort counted comparisons", Sorting.lastComparisons() > 0);
        check("binaryInsertionSort counted moves", Sorting.lastSwaps() > 0);
        Sorting.binaryInsertionSortDescending(binaryInsertionData);
        eq("binaryInsertionSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1),
                Arrays.asList(binaryInsertionData));
        Sorting.sort(binaryInsertionData, Sorting.Algorithm.BINARY_INSERTION);
        eq("sort(BINARY_INSERTION)", sorted, Arrays.asList(binaryInsertionData));
        Integer[] binaryInsertionEmpty = {};
        Sorting.binaryInsertionSort(binaryInsertionEmpty);
        eq("binaryInsertionSort empty array", Arrays.asList(),
                Arrays.asList(binaryInsertionEmpty));
        Integer[] binaryInsertionSingle = {7};
        Sorting.binaryInsertionSort(binaryInsertionSingle);
        eq("binaryInsertionSort single element", Arrays.asList(7),
                Arrays.asList(binaryInsertionSingle));
        Integer[] binaryInsertionDuplicates = {3, 1, 3, 2, 1, 3};
        Sorting.binaryInsertionSort(binaryInsertionDuplicates);
        eq("binaryInsertionSort duplicates", Arrays.asList(1, 1, 2, 3, 3, 3),
                Arrays.asList(binaryInsertionDuplicates));
        Integer[] binaryInsertionDuplicatesDesc = {3, 1, 3, 2, 1, 3};
        Sorting.binaryInsertionSortDescending(binaryInsertionDuplicatesDesc);
        eq("binaryInsertionSortDescending duplicates", Arrays.asList(3, 3, 3, 2, 1, 1),
                Arrays.asList(binaryInsertionDuplicatesDesc));
        boolean binaryInsertionAllSizes = true;
        for (int n = 0; n <= 100 && binaryInsertionAllSizes; n++) {
            Integer[] binaryInsertionN = new Integer[n];
            for (int i = 0; i < n; i++) binaryInsertionN[i] = (i * 37) % 101 - 50;
            Integer[] binaryInsertionExpected = binaryInsertionN.clone();
            Arrays.sort(binaryInsertionExpected);
            Sorting.binaryInsertionSort(binaryInsertionN);
            if (!Arrays.equals(binaryInsertionExpected, binaryInsertionN)) {
                binaryInsertionAllSizes = false;
                break;
            }
            Sorting.binaryInsertionSortDescending(binaryInsertionN);
            for (int i = 0; i < n; i++) {
                if (!binaryInsertionN[i].equals(binaryInsertionExpected[n - 1 - i])) {
                    binaryInsertionAllSizes = false;
                    break;
                }
            }
        }
        check("binaryInsertionSort every size 0..100, both directions",
                binaryInsertionAllSizes);
        Integer[] binaryInsertionSortedInput = {1, 2, 3, 4, 5, 6, 7, 8};
        Sorting.binaryInsertionSort(binaryInsertionSortedInput);
        eq("binaryInsertionSort already sorted", Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8),
                Arrays.asList(binaryInsertionSortedInput));
        check("binaryInsertionSort sorted input still binary-searches",
                Sorting.lastComparisons() > 0);
        Integer[] binaryInsertionReversed = {8, 7, 6, 5, 4, 3, 2, 1};
        Sorting.binaryInsertionSort(binaryInsertionReversed);
        eq("binaryInsertionSort reversed", Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8),
                Arrays.asList(binaryInsertionReversed));
        Sorting.Timing binaryInsertionTiming =
                Sorting.benchmark(Sorting.Algorithm.BINARY_INSERTION, unsorted.clone());
        check("benchmark reports BINARY_INSERTION",
                binaryInsertionTiming.algorithm == Sorting.Algorithm.BINARY_INSERTION);
        int[] radixData = {170, 45, 75, 90, 802, 24, 2, 66, -5, -100};
        Sorting.radixSort(radixData);
        eq("radixSort", "[-100, -5, 2, 24, 45, 66, 75, 90, 170, 802]", Arrays.toString(radixData));
        check("radixSort makes no comparisons", Sorting.lastComparisons() == 0);
        check("radixSort counted writes", Sorting.lastSwaps() > 0);
        int[] radixDesc = {170, 45, 75, 90, 802, 24, 2, 66};
        Sorting.radixSortDescending(radixDesc);
        eq("radixSortDescending", "[802, 170, 90, 75, 66, 45, 24, 2]", Arrays.toString(radixDesc));
        int[] radixEdges = {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE};
        Sorting.radixSort(radixEdges);
        eq("radixSort int extremes", "[-2147483648, -1, 0, 1, 2147483647]", Arrays.toString(radixEdges));
        int[] radixEmpty = {};
        Sorting.radixSort(radixEmpty);
        eq("radixSort empty array", "[]", Arrays.toString(radixEmpty));
        int[] countingData = {4, 2, 2, 8, 3, 3, 1, -2, 0};
        Sorting.countingSort(countingData);
        eq("countingSort", "[-2, 0, 1, 2, 2, 3, 3, 4, 8]", Arrays.toString(countingData));
        check("countingSort makes no comparisons", Sorting.lastComparisons() == 0);
        check("countingSort counted writes", Sorting.lastSwaps() > 0);
        int[] countingDesc = {4, 2, 8, 3, 1};
        Sorting.countingSortDescending(countingDesc);
        eq("countingSortDescending", "[8, 4, 3, 2, 1]", Arrays.toString(countingDesc));
        int[] countingEmpty = {};
        Sorting.countingSort(countingEmpty);
        eq("countingSort empty array", "[]", Arrays.toString(countingEmpty));
        int[] countingOne = {7};
        Sorting.countingSort(countingOne);
        eq("countingSort single element", "[7]", Arrays.toString(countingOne));
        throwsCheck("countingSort rejects a huge value range", IllegalArgumentException.class,
                () -> Sorting.countingSort(new int[] {0, Integer.MAX_VALUE}));
        int[] bucketData = {42, 7, 19, 3, 88, 15, 64, 27, -10, 42};
        Sorting.bucketSort(bucketData);
        eq("bucketSort", "[-10, 3, 7, 15, 19, 27, 42, 42, 64, 88]", Arrays.toString(bucketData));
        check("bucketSort counted writes", Sorting.lastSwaps() > 0);
        int[] bucketDesc = {42, 7, 19, 3, 88, 15, 64, 27};
        Sorting.bucketSortDescending(bucketDesc);
        eq("bucketSortDescending", "[88, 64, 42, 27, 19, 15, 7, 3]", Arrays.toString(bucketDesc));
        int[] bucketEdges = {Integer.MAX_VALUE, -1, 0, 1, Integer.MIN_VALUE};
        Sorting.bucketSort(bucketEdges);
        eq("bucketSort int extremes", "[-2147483648, -1, 0, 1, 2147483647]",
                Arrays.toString(bucketEdges));
        int[] bucketEmpty = {};
        Sorting.bucketSort(bucketEmpty);
        eq("bucketSort empty array", "[]", Arrays.toString(bucketEmpty));
        int[] bucketOne = {7};
        Sorting.bucketSort(bucketOne);
        eq("bucketSort single element", "[7]", Arrays.toString(bucketOne));
        int[] bucketAllEqual = new int[100];
        Arrays.fill(bucketAllEqual, 5);
        Sorting.bucketSort(bucketAllEqual);
        boolean bucketAllFive = true;
        for (int value : bucketAllEqual) if (value != 5) bucketAllFive = false;
        check("bucketSort all-equal stays sorted", bucketAllFive);
        boolean bucketAllSizes = true;
        for (int n = 0; n <= 130 && bucketAllSizes; n++) {
            int[] bucketN = new int[n];
            for (int i = 0; i < n; i++) bucketN[i] = (i * 37 + n * 11) % 23 - 11;
            int[] bucketExpected = bucketN.clone();
            Arrays.sort(bucketExpected);
            Sorting.bucketSort(bucketN);
            if (!Arrays.equals(bucketExpected, bucketN)) bucketAllSizes = false;
            Sorting.bucketSortDescending(bucketN);
            for (int i = 1; i < n; i++) {
                if (bucketN[i - 1] < bucketN[i]) bucketAllSizes = false;
            }
        }
        check("bucketSort every size 0..130, both directions", bucketAllSizes);
        int[] bucketClustered = new int[1000];
        for (int i = 0; i < bucketClustered.length; i++) bucketClustered[i] = i % 3;
        int[] bucketClusteredExpected = bucketClustered.clone();
        Arrays.sort(bucketClusteredExpected);
        Sorting.bucketSort(bucketClustered);
        check("bucketSort clustered values", Arrays.equals(bucketClusteredExpected, bucketClustered));
        int[] pigeonholeData = {8, 3, 2, 7, 4, 6, 8, -1, 0, 3};
        Sorting.pigeonholeSort(pigeonholeData);
        eq("pigeonholeSort", "[-1, 0, 2, 3, 3, 4, 6, 7, 8, 8]", Arrays.toString(pigeonholeData));
        check("pigeonholeSort makes no comparisons", Sorting.lastComparisons() == 0);
        check("pigeonholeSort counted writes", Sorting.lastSwaps() > 0);
        int[] pigeonholeDesc = {8, 3, 2, 7, 4};
        Sorting.pigeonholeSortDescending(pigeonholeDesc);
        eq("pigeonholeSortDescending", "[8, 7, 4, 3, 2]", Arrays.toString(pigeonholeDesc));
        int[] pigeonholeEmpty = {};
        Sorting.pigeonholeSort(pigeonholeEmpty);
        eq("pigeonholeSort empty array", "[]", Arrays.toString(pigeonholeEmpty));
        int[] pigeonholeOne = {7};
        Sorting.pigeonholeSort(pigeonholeOne);
        eq("pigeonholeSort single element", "[7]", Arrays.toString(pigeonholeOne));
        throwsCheck("pigeonholeSort rejects a huge value range", IllegalArgumentException.class,
                () -> Sorting.pigeonholeSort(new int[] {0, Integer.MAX_VALUE}));
        boolean pigeonholeAllSizes = true;
        for (int n = 0; n <= 130 && pigeonholeAllSizes; n++) {
            int[] pigeonholeN = new int[n];
            for (int i = 0; i < n; i++) pigeonholeN[i] = (i * 37 + n * 11) % 23 - 11;
            int[] pigeonholeExpected = pigeonholeN.clone();
            Arrays.sort(pigeonholeExpected);
            Sorting.pigeonholeSort(pigeonholeN);
            if (!Arrays.equals(pigeonholeExpected, pigeonholeN)) pigeonholeAllSizes = false;
            Sorting.pigeonholeSortDescending(pigeonholeN);
            for (int i = 1; i < n; i++) {
                if (pigeonholeN[i - 1] < pigeonholeN[i]) pigeonholeAllSizes = false;
            }
        }
        check("pigeonholeSort every size 0..130, both directions", pigeonholeAllSizes);
        int[] flashData = {42, 7, 19, 3, 88, 15, 64, 27, -10, 42};
        Sorting.flashSort(flashData);
        eq("flashSort", "[-10, 3, 7, 15, 19, 27, 42, 42, 64, 88]", Arrays.toString(flashData));
        check("flashSort counted writes", Sorting.lastSwaps() > 0);
        int[] flashDesc = {42, 7, 19, 3, 88, 15, 64, 27};
        Sorting.flashSortDescending(flashDesc);
        eq("flashSortDescending", "[88, 64, 42, 27, 19, 15, 7, 3]", Arrays.toString(flashDesc));
        int[] flashEdges = {Integer.MAX_VALUE, -1, 0, 1, Integer.MIN_VALUE};
        Sorting.flashSort(flashEdges);
        eq("flashSort int extremes", "[-2147483648, -1, 0, 1, 2147483647]",
                Arrays.toString(flashEdges));
        int[] flashEmpty = {};
        Sorting.flashSort(flashEmpty);
        eq("flashSort empty array", "[]", Arrays.toString(flashEmpty));
        int[] flashOne = {7};
        Sorting.flashSort(flashOne);
        eq("flashSort single element", "[7]", Arrays.toString(flashOne));
        int[] flashAllEqual = new int[100];
        Arrays.fill(flashAllEqual, 5);
        Sorting.flashSort(flashAllEqual);
        boolean flashAllFive = true;
        for (int value : flashAllEqual) if (value != 5) flashAllFive = false;
        check("flashSort all-equal stays sorted", flashAllFive);
        boolean flashAllSizes = true;
        for (int n = 0; n <= 130 && flashAllSizes; n++) {
            int[] flashN = new int[n];
            for (int i = 0; i < n; i++) flashN[i] = (i * 37 + n * 11) % 23 - 11;
            int[] flashExpected = flashN.clone();
            Arrays.sort(flashExpected);
            Sorting.flashSort(flashN);
            if (!Arrays.equals(flashExpected, flashN)) flashAllSizes = false;
            Sorting.flashSortDescending(flashN);
            for (int i = 1; i < n; i++) {
                if (flashN[i - 1] < flashN[i]) flashAllSizes = false;
            }
        }
        check("flashSort every size 0..130, both directions", flashAllSizes);
        int[] flashClustered = new int[1000];
        for (int i = 0; i < flashClustered.length; i++) flashClustered[i] = i % 3;
        int[] flashClusteredExpected = flashClustered.clone();
        Arrays.sort(flashClusteredExpected);
        Sorting.flashSort(flashClustered);
        check("flashSort clustered values", Arrays.equals(flashClusteredExpected, flashClustered));
        a = unsorted.clone();
        Sorting.sort(a, Sorting.Algorithm.QUICK);
        eq("sort(QUICK)", sorted, Arrays.asList(a));
        a = unsorted.clone();
        Sorting.sort(a);
        eq("sort() defaults to merge", sorted, Arrays.asList(a));
        Integer[] dupes = {3, 1, 3, 2, 1};
        Sorting.mergeSort(dupes);
        eq("duplicates", Arrays.asList(1, 1, 2, 3, 3), Arrays.asList(dupes));
        Integer[] one = {42};
        Sorting.quickSort(one);
        eq("single element", Arrays.asList(42), Arrays.asList(one));
        Integer[] none = {};
        Sorting.mergeSort(none);
        eq("empty array", Arrays.asList(), Arrays.asList(none));
        Integer[] desc = unsorted.clone();
        Sorting.mergeSortDescending(desc);
        eq("mergeSortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(desc));
        check("isSorted", Sorting.isSorted(new Integer[]{1, 2, 3}));
        check("isSorted rejects unsorted", !Sorting.isSorted(unsorted));
        check("isSortedDescending", Sorting.isSortedDescending(new Integer[]{3, 2, 1}));
        // sortedCopy must not touch the input.
        Integer[] original = unsorted.clone();
        Integer[] copy = Sorting.sortedCopy(original);
        eq("sortedCopy result", sorted, Arrays.asList(copy));
        eq("sortedCopy leaves input alone", Arrays.asList(unsorted), Arrays.asList(original));
        // Shuffling is deterministic for a fixed seed and keeps every element.
        Integer[] ten = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Integer[] shuffledA = Sorting.shuffledCopy(ten, 42L);
        Integer[] shuffledB = Sorting.shuffledCopy(ten, 42L);
        check("same seed shuffles the same way", Arrays.equals(shuffledA, shuffledB));
        Integer[] shuffledSorted = shuffledA.clone();
        Sorting.mergeSort(shuffledSorted);
        eq("shuffle keeps every element", Arrays.asList(ten), Arrays.asList(shuffledSorted));
        Sorting.Timing timing = Sorting.benchmark(Sorting.Algorithm.MERGE, unsorted.clone());
        check("benchmark reports its algorithm", timing.algorithm == Sorting.Algorithm.MERGE);
        check("benchmark nanos non-negative", timing.nanos >= 0);
        check("benchmark millis non-negative", timing.millis() >= 0);
    }

    private static void testHeapSort() {
        section("HeapSort");
        Integer[] unsorted = {5, 2, 9, 1, 7, 3};
        Integer[] a = unsorted.clone();
        HeapSort.sort(a);
        eq("sort", Arrays.asList(1, 2, 3, 5, 7, 9), Arrays.asList(a));
        check("counts comparisons", HeapSort.lastComparisons() > 0);
        check("counts swaps", HeapSort.lastSwaps() >= 0);
        a = unsorted.clone();
        HeapSort.sortDescending(a);
        eq("sortDescending", Arrays.asList(9, 7, 5, 3, 2, 1), Arrays.asList(a));
        check("isSorted", HeapSort.isSorted(new Integer[]{1, 2, 3}));
        check("isSorted rejects unsorted", !HeapSort.isSorted(unsorted));
        Integer[] original = unsorted.clone();
        Integer[] copy = HeapSort.sortedCopy(original);
        eq("sortedCopy result", Arrays.asList(1, 2, 3, 5, 7, 9), Arrays.asList(copy));
        eq("sortedCopy leaves input alone", Arrays.asList(unsorted), Arrays.asList(original));
    }

    private static void testBinarySearch() {
        section("BinarySearch");
        int[] sorted = {1, 3, 5, 7, 9, 11};
        eq("finds 7", 3, BinarySearch.binarySearch(sorted, 7));
        eq("missing returns -1", -1, BinarySearch.binarySearch(sorted, 4));
        eq("empty array", -1, BinarySearch.binarySearch(new int[]{}, 1));
        eq("range search finds 5", 2, BinarySearch.binarySearch(sorted, 5, 0, 3));
        eq("range search misses 7", -1, BinarySearch.binarySearch(sorted, 7, 0, 3));
        eq("generic search", 1, BinarySearch.binarySearch(new String[]{"a", "b", "c"}, "b"));
        check("counts comparisons", BinarySearch.lastComparisons() > 0);
        int[] dupes = {1, 2, 2, 2, 3};
        eq("firstOccurrence", 1, BinarySearch.firstOccurrence(dupes, 2));
        eq("lastOccurrence", 3, BinarySearch.lastOccurrence(dupes, 2));
        eq("firstOccurrence missing", -1, BinarySearch.firstOccurrence(dupes, 9));
        eq("lowerBound(4)", 2, BinarySearch.lowerBound(sorted, 4));
        eq("lowerBound exact", 2, BinarySearch.lowerBound(sorted, 5));
        eq("upperBound(2) skips duplicates", 4, BinarySearch.upperBound(dupes, 2));
        eq("upperBound(9)", 5, BinarySearch.upperBound(sorted, 9));
        int[] rotated = {7, 9, 11, 1, 3, 5};
        eq("searchRotated finds 3", 4, BinarySearch.searchRotated(rotated, 3));
        eq("searchRotated finds 9", 1, BinarySearch.searchRotated(rotated, 9));
        eq("searchRotated misses 8", -1, BinarySearch.searchRotated(rotated, 8));
        eq("findMinRotated", 1, BinarySearch.findMinRotated(rotated));
        eq("findMinRotated unrotated", 1, BinarySearch.findMinRotated(sorted));
        eq("interpolationSearch finds 7", 3, BinarySearch.interpolationSearch(sorted, 7));
        eq("interpolationSearch first", 0, BinarySearch.interpolationSearch(sorted, 1));
        eq("interpolationSearch last", 5, BinarySearch.interpolationSearch(sorted, 11));
        eq("interpolationSearch missing inside", -1, BinarySearch.interpolationSearch(sorted, 4));
        eq("interpolationSearch below range", -1, BinarySearch.interpolationSearch(sorted, 0));
        eq("interpolationSearch above range", -1, BinarySearch.interpolationSearch(sorted, 12));
        eq("interpolationSearch empty", -1, BinarySearch.interpolationSearch(new int[]{}, 1));
        eq("interpolationSearch single hit", 0, BinarySearch.interpolationSearch(new int[]{42}, 42));
        eq("interpolationSearch single miss", -1, BinarySearch.interpolationSearch(new int[]{42}, 41));
        int interpDupe = BinarySearch.interpolationSearch(dupes, 2);
        check("interpolationSearch duplicate lands on a copy",
                interpDupe >= 1 && interpDupe <= 3 && dupes[interpDupe] == 2);
        eq("interpolationSearch all equal hit", 0,
                BinarySearch.interpolationSearch(new int[]{5, 5, 5, 5}, 5));
        eq("interpolationSearch all equal miss", -1,
                BinarySearch.interpolationSearch(new int[]{5, 5, 5, 5}, 6));
        // Full int span: the interpolation product must not overflow.
        int[] extremes = {Integer.MIN_VALUE, -1000, 0, 1000, Integer.MAX_VALUE};
        eq("interpolationSearch int extremes", 3, BinarySearch.interpolationSearch(extremes, 1000));
        eq("interpolationSearch int min", 0,
                BinarySearch.interpolationSearch(extremes, Integer.MIN_VALUE));
        eq("interpolationSearch int max", 4,
                BinarySearch.interpolationSearch(extremes, Integer.MAX_VALUE));
        // Evenly spread values: the value-based guess beats halving.
        int[] even = new int[1000];
        for (int i = 0; i < even.length; i++) even[i] = i * 10;
        eq("interpolationSearch even spread", 731, BinarySearch.interpolationSearch(even, 7310));
        check("interpolationSearch probes fewer than binary on even data",
                BinarySearch.lastComparisons() < 10);
        // Clustered values still answer correctly, just slowly.
        int[] clustered = new int[100];
        for (int i = 0; i < 99; i++) clustered[i] = i;
        clustered[99] = 100000;
        eq("interpolationSearch clustered hit", 50, BinarySearch.interpolationSearch(clustered, 50));
        eq("interpolationSearch clustered far end", 99,
                BinarySearch.interpolationSearch(clustered, 100000));
        eq("interpolationSearch clustered miss", -1, BinarySearch.interpolationSearch(clustered, 500));
        eq("exponentialSearch finds 7", 3, BinarySearch.exponentialSearch(sorted, 7));
        eq("exponentialSearch first", 0, BinarySearch.exponentialSearch(sorted, 1));
        eq("exponentialSearch second", 1, BinarySearch.exponentialSearch(sorted, 3));
        eq("exponentialSearch last", 5, BinarySearch.exponentialSearch(sorted, 11));
        eq("exponentialSearch missing inside", -1, BinarySearch.exponentialSearch(sorted, 4));
        eq("exponentialSearch below range", -1, BinarySearch.exponentialSearch(sorted, 0));
        eq("exponentialSearch above range", -1, BinarySearch.exponentialSearch(sorted, 12));
        eq("exponentialSearch empty", -1, BinarySearch.exponentialSearch(new int[]{}, 1));
        eq("exponentialSearch single hit", 0, BinarySearch.exponentialSearch(new int[]{42}, 42));
        eq("exponentialSearch single miss below", -1,
                BinarySearch.exponentialSearch(new int[]{42}, 41));
        eq("exponentialSearch single miss above", -1,
                BinarySearch.exponentialSearch(new int[]{42}, 43));
        int expDupe = BinarySearch.exponentialSearch(dupes, 2);
        check("exponentialSearch duplicate lands on a copy",
                expDupe >= 1 && expDupe <= 3 && dupes[expDupe] == 2);
        eq("exponentialSearch all equal hit", 0,
                BinarySearch.exponentialSearch(new int[]{5, 5, 5, 5}, 5));
        eq("exponentialSearch all equal miss", -1,
                BinarySearch.exponentialSearch(new int[]{5, 5, 5, 5}, 6));
        // A target sitting exactly on a gallop probe (index 1, 2, 4, ...)
        // must still be found: the gallop stops past it, not on it.
        eq("exponentialSearch on a probe index", 4,
                BinarySearch.exponentialSearch(new int[]{0, 10, 20, 30, 40, 50}, 40));
        eq("exponentialSearch just past a probe", 5,
                BinarySearch.exponentialSearch(new int[]{0, 10, 20, 30, 40, 50}, 50));
        // Near the front of a long array it probes far fewer slots
        // than halving the whole array would.
        eq("exponentialSearch near front", 3, BinarySearch.exponentialSearch(even, 30));
        check("exponentialSearch probes fewer near the front",
                BinarySearch.lastComparisons() < 10);
        eq("exponentialSearch far end", 999, BinarySearch.exponentialSearch(even, 9990));
        eq("exponentialSearch far miss", -1, BinarySearch.exponentialSearch(even, 9995));
    }

    private static void testGraph() {
        section("Graph");
        Graph<String> graph = new Graph<>();
        check("starts empty", graph.isEmpty() && graph.vertexCount() == 0);
        for (String v : new String[]{"A", "B", "C", "D"}) graph.addVertex(v);
        check("duplicate vertex refused", !graph.addVertex("A"));
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "D");
        eq("vertexCount", 4, graph.vertexCount());
        eq("edgeCount", 3, graph.edgeCount());
        check("hasVertex", graph.hasVertex("C"));
        check("hasEdge", graph.hasEdge("B", "C"));
        check("undirected edge is two-way", graph.hasEdge("C", "B"));
        eq("neighbors(B)", Arrays.asList("A", "C"), graph.neighbors("B"));
        eq("degree(B)", 2, graph.degree("B"));
        eq("bfs visits level by level", Arrays.asList("A", "B", "C", "D"), graph.bfs("A"));
        eq("dfs follows the chain", Arrays.asList("A", "B", "C", "D"), graph.dfs("A"));
        Map<String, Integer> distances = graph.bfsDistances("A");
        eq("bfs distance to D", 3, distances.get("D"));
        eq("bfs distance to A", 0, distances.get("A"));
        eq("bfsPath A->D", Arrays.asList("A", "B", "C", "D"), graph.bfsPath("A", "D"));
        eq("dfsPath A->D", Arrays.asList("A", "B", "C", "D"), graph.dfsPath("A", "D"));
        eq("bfsPath to self", Arrays.asList("A"), graph.bfsPath("A", "A"));
        check("hasPath along the chain", graph.hasPath("A", "D"));
        check("hasPath to self", graph.hasPath("A", "A"));
        check("chain has no cycle", !graph.hasCycle());
        graph.addEdge("D", "A");
        check("closing the loop makes a cycle", graph.hasCycle());
        check("removeEdge", graph.removeEdge("D", "A"));
        check("cycle gone after removeEdge", !graph.hasCycle());
        check("removeVertex", graph.removeVertex("D"));
        check("D is gone", !graph.hasVertex("D"));
        eq("vertexCount after remove", 3, graph.vertexCount());
        throwsCheck("bfs from unknown vertex", IllegalArgumentException.class,
                () -> graph.bfs("Z"));
        // A forest: two disconnected components are each walked in turn.
        Graph<String> forest = new Graph<>();
        forest.addEdge("A", "B");
        forest.addEdge("C", "D");
        eq("dfsForest covers both components",
                Arrays.asList("A", "B", "C", "D"), forest.dfsForest());
        check("forest has no cycle", !forest.hasCycle());
        eq("connectedComponents splits the forest",
                Arrays.asList(Arrays.asList("A", "B"), Arrays.asList("C", "D")),
                forest.connectedComponents());
        check("hasPath stays inside its component", forest.hasPath("A", "B"));
        check("hasPath finds no cross-component route", !forest.hasPath("A", "C"));
        Graph<String> lone = new Graph<>();
        lone.addVertex("S");
        eq("isolated vertex is a component of one",
                Arrays.asList(Arrays.asList("S")), lone.connectedComponents());
        check("empty graph has no components",
                new Graph<String>().connectedComponents().isEmpty());
        // Directed edges go one way only.
        Graph<String> directed = new Graph<>(true);
        directed.addEdge("A", "B");
        check("directed edge exists", directed.hasEdge("A", "B"));
        check("directed edge has no reverse", !directed.hasEdge("B", "A"));
        eq("directed bfs", Arrays.asList("A", "B"), directed.bfs("A"));
        eq("directed bfs from B stops", Arrays.asList("B"), directed.bfs("B"));
        eq("directed edge is one weak component",
                Arrays.asList(Arrays.asList("A", "B")), directed.connectedComponents());
        // Topological sort: every edge points forward in the order.
        Graph<String> dag = new Graph<>(true);
        dag.addEdge("Intro", "Data Structures");
        dag.addEdge("Intro", "Databases");
        dag.addEdge("Data Structures", "Algorithms");
        dag.addEdge("Databases", "Web Development");
        List<String> topo = dag.topologicalSort();
        eq("topo order", Arrays.asList("Intro", "Data Structures", "Databases",
                "Algorithms", "Web Development"), topo);
        check("topo respects every edge", topo.indexOf("Intro") < topo.indexOf("Algorithms")
                && topo.indexOf("Data Structures") < topo.indexOf("Algorithms")
                && topo.indexOf("Databases") < topo.indexOf("Web Development"));
        Graph<String> cyclicTopo = new Graph<>(true);
        cyclicTopo.addEdge("X", "Y");
        cyclicTopo.addEdge("Y", "Z");
        cyclicTopo.addEdge("Z", "X");
        eq("cyclic graph has no topo order", Arrays.asList(), cyclicTopo.topologicalSort());
        eq("undirected graph has no topo order", Arrays.asList(), graph.topologicalSort());
        eq("empty graph topo order", Arrays.asList(), new Graph<String>().topologicalSort());
        graph.clear();
        check("clear empties the graph", graph.isEmpty()
                && graph.vertexCount() == 0 && graph.edgeCount() == 0);
        graph.addEdge("A", "B");
        eq("usable after clear", Arrays.asList("A", "B"), graph.bfs("A"));
    }

    private static void testWeightedGraph() {
        section("WeightedGraph (Dijkstra)");
        WeightedGraph<String> graph = new WeightedGraph<>();
        graph.addEdge("A", "B", 1.0);
        graph.addEdge("B", "C", 2.0);
        graph.addEdge("A", "C", 10.0);
        graph.addEdge("C", "D", 1.0);
        graph.addVertex("E");
        Map<String, Double> distances = graph.dijkstraDistances("A");
        eq("distance to A", 0.0, distances.get("A"));
        eq("distance to B", 1.0, distances.get("B"));
        // A->B->C (3.0) beats the direct A->C edge (10.0).
        eq("distance to C takes the cheap route", 3.0, distances.get("C"));
        eq("distance to D", 4.0, distances.get("D"));
        check("unreachable E is absent, not infinite", !distances.containsKey("E"));
        eq("dijkstraPath A->D", Arrays.asList("A", "B", "C", "D"), graph.dijkstraPath("A", "D"));
        eq("dijkstraPath to unreachable is empty", Arrays.asList(), graph.dijkstraPath("A", "E"));
        eq("dijkstraPath to self", Arrays.asList("A"), graph.dijkstraPath("A", "A"));
        eq("dijkstraDistance A->D", 4.0, graph.dijkstraDistance("A", "D"));
        check("dijkstraDistance to unreachable is NaN", Double.isNaN(graph.dijkstraDistance("A", "E")));
        eq("dijkstraDistance to self", 0.0, graph.dijkstraDistance("A", "A"));
        check("hasPath A -> D", graph.hasPath("A", "D"));
        check("hasPath A -> E is false", !graph.hasPath("A", "E"));
        check("hasPath to self", graph.hasPath("A", "A"));
        eq("weight(A, C)", 10.0, graph.weight("A", "C"));
        check("setWeight", graph.setWeight("A", "C", 2.0));
        eq("weight after setWeight", 2.0, graph.weight("A", "C"));
        eq("distance to C after setWeight", 2.0, graph.dijkstraDistances("A").get("C"));
        eq("distance to D after setWeight", 3.0, graph.dijkstraDistances("A").get("D"));
        eq("edgesFrom(A) covers both neighbours", 2, graph.edgesFrom("A").size());
        eq("edgeCount", 4, graph.edgeCount());
        check("removeEdge", graph.removeEdge("A", "C"));
        eq("distance to C falls back to A->B->C", 3.0, graph.dijkstraDistances("A").get("C"));
        throwsCheck("dijkstra from unknown vertex", IllegalArgumentException.class,
                () -> graph.dijkstraDistances("Z"));
        graph.clear();
        check("clear empties the graph", graph.isEmpty()
                && graph.vertexCount() == 0 && graph.edgeCount() == 0);
        graph.addEdge("A", "B", 2.0);
        eq("usable after clear", 2.0, graph.dijkstraDistances("A").get("B"));
    }
}
