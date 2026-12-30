package com.azhruu.dsa.sort;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Random;

/**
 * Sorting utilities: merge sort, quick sort, heap sort, shell sort,
 * insertion sort, selection sort, bubble sort, comb sort,
 * pancake sort, gnome sort, odd-even sort, cycle sort, tim sort,
 * strand sort, bitonic sort, tree sort, cocktail shaker sort,
 * intro sort, stooge sort, slow sort, patience sort,
 * tournament sort and binary insertion sort
 * behind one API, plus a small benchmark helper that times each
 * algorithm on the same input so they can be compared honestly.
 *
 * <p>Merge sort is the default: it is stable (equal elements keep their
 * order) and always O(n log n), at the cost of O(n) extra space.
 * Quick sort is in place and usually the fastest of the twenty-three, with a
 * median-of-three pivot and an insertion-sort finish so sorted input
 * does not degrade it to O(n^2). Heap sort delegates to
 * {@link HeapSort}: in place, O(n log n) in every case, not stable.
 * Shell sort is insertion sort with a shrinking gap (halving gap
 * sequence): far-apart elements move into place early, so the final
 * gap-1 pass runs on a nearly sorted array. It is in place and not
 * stable; its cost is gap-dependent, O(n log n) best and O(n^2)
 * worst with this sequence. Insertion sort grows a sorted prefix one
 * element at a time, shifting larger elements right to make room:
 * stable, in place, O(n) on already-sorted input and O(n^2) in
 * general, which makes it the right tool for small or nearly sorted
 * arrays (and the finish quick sort uses on small partitions).
 * Selection sort repeatedly scans the unsorted tail for its smallest
 * element and swaps it into place: in place with at most n - 1 swaps,
 * but it always makes n(n - 1)/2 comparisons -- even on sorted input
 * -- and the long-range swap makes it unstable. Bubble sort swaps
 * neighbouring out-of-order pairs pass after pass, so the largest
 * remaining element bubbles to the end of each pass: stable and
 * in place, O(n) on already-sorted input thanks to the early exit
 * (a pass with no swap), but O(n^2) comparisons and swaps in
 * general -- the simplest sort here, and the slowest. Comb sort is
 * bubble sort with a wide comb: it compares elements a whole gap
 * apart first (the gap shrinks by a factor of 1.3 each pass), so
 * small values near the right end -- bubble sort's "turtles" --
 * jump home in a few swaps instead of crawling one step per pass.
 * Once the gap reaches 1 it is plain bubble sort, and a clean
 * gap-1 pass proves the array sorted. In place, not stable (the
 * long-range swaps can jump an element over an equal one), and
 * still O(n^2) in the worst case, but with far fewer comparisons
 * than bubble sort in practice; even sorted input costs
 * O(n log n), because the gap still shrinks through every pass.
 * Pancake sort allows itself only one move -- flipping a prefix of
 * the array (reversing it), like sliding a spatula under a stack of
 * pancakes. Each round scans the unsorted prefix for the element
 * that belongs at its end, flips it to the front, then flips the
 * whole prefix so it lands in place: at most two flips per element,
 * O(n^2) comparisons in every case (the scan never shortens), in
 * place and not stable. Gnome sort walks one index along the
 * array like a garden gnome sorting flower pots: if the pot in
 * hand belongs after the previous one, step forward; otherwise
 * swap the pair and step back to check the new neighbour. Equal
 * neighbours are never swapped, so it is stable and in place,
 * O(n) on already-sorted input (one forward walk) and O(n^2)
 * in general -- insertion sort's result, reached by swapping
 * instead of shifting. Odd-even sort alternates two phases over
 * disjoint neighbouring pairs -- pairs starting at even indices,
 * then pairs starting at odd indices -- swapping any pair that is
 * out of order, until a full round of both phases makes no swap.
 * Because the pairs in a phase never overlap, they could all be
 * compared at once, which makes this the parallel-friendly member
 * of the family. Equal neighbours are never swapped, so it is
 * stable and in place, O(n) on already-sorted input (one clean
 * round) and O(n^2) in general. Cycle sort writes each element
 * straight to its final position, following the cycle of displaced
 * elements until it closes: no element is ever written twice, so
 * it makes the fewest writes of any sort here -- the one to reach
 * for when writes are expensive (flash memory, say). The price is
 * O(n^2) comparisons in every case, because finding each final
 * position means counting how many elements belong before it, and
 * it is not stable. Tim sort is the adaptive hybrid behind
 * Python's and Java's object sorts: it finds natural runs that
 * are already in order (reversing strictly out-of-order runs),
 * extends short runs to a minimum length with insertion sort,
 * then merges runs together. Already-sorted input is a single
 * run, so it finishes in O(n); the worst case stays O(n log n).
 * Stable, at the cost of O(n) extra space. This version merges
 * runs pairwise and omits galloping. Strand sort repeatedly pulls
 * one in-order strand -- a subsequence that is already sorted --
 * out of what remains and merges it into the result, like pulling
 * one strand of sorted beads off a string at a time. Sorted input
 * is a single strand, so it finishes in O(n); reversed input makes
 * every strand one element long and each merge costs O(n), so the
 * worst case is O(n^2). Stable (equal elements join the strand and
 * ties in the merge go to the earlier strand), at the cost of O(n)
 * extra space; {@link #lastSwaps()} counts elements written into
 * the merged result. Bitonic sort (Batcher's network) builds
 * bitonic sequences -- one rising run followed by one falling
 * run -- and merges each with compare-exchanges a power-of-two
 * distance apart. The pairs compared never depend on the values,
 * so sorted input costs exactly as many comparisons as reversed
 * input: O(n log^2 n) in every case, more comparisons than merge
 * sort in serial, but every stage could run in parallel, which
 * is why it is the sort of GPUs and sorting networks. In place
 * apart from O(log n) recursion, and not stable. This version
 * handles any length, not just powers of two. Tree sort inserts
 * every element into a binary search tree, then writes an inorder
 * traversal (left, node, right) back over the array: the traversal
 * visits values in order, so the write-back is the sorted array.
 * Equal elements go right on insert, so they keep their original
 * order and the sort is stable. It costs O(n) extra space for the
 * tree, and it only stays O(n log n) while the tree stays balanced
 * -- sorted or reverse-sorted input builds a degenerate,
 * list-shaped tree and insertion degrades to O(n^2), which is why
 * a balanced tree (AVL, red-black) is the production version.
 * {@link #lastSwaps()} counts elements written back. Cocktail
 * shaker sort is bubble sort in both directions: a forward pass
 * bubbles the largest remaining element to the right end, then a
 * backward pass bubbles the smallest remaining element to the
 * left end, and the unsorted window shrinks from both sides.
 * Plain bubble sort moves a small value near the right end (a
 * "turtle") left by only one step per pass; the backward pass
 * carries it home in a single sweep, so turtles stop being the
 * worst case. Equal neighbours are never swapped, so it is stable
 * and in place, O(n) on already-sorted input (one clean forward
 * pass) and O(n^2) in general. Intro sort (introspective sort) is
 * the hybrid behind C++ std::sort: it starts as quick sort, but
 * watches its own recursion depth, and if partitioning keeps
 * splitting badly past a limit of 2*floor(log2 n) it finishes that
 * partition with heap sort instead, so the O(n^2) quick-sort worst
 * case can never happen; partitions of 16 or fewer are finished
 * with insertion sort, which is fastest at that size. The result
 * keeps quick sort's speed in practice with heap sort's O(n log n)
 * guarantee in every case, in place and not stable. Stooge sort
 * is the cautionary tale at the other end: swap the two ends if
 * they are out of order, then recursively sort the first two
 * thirds, the last two thirds, and the first two thirds again.
 * The overlap is what makes it correct -- the third pass repairs
 * whatever the second disturbed -- and also what makes it slow:
 * three recursive calls on 2n/3 elements give
 * O(n^(log(3)/log(1.5))) ~ O(n^2.71), worse than bubble sort,
 * in every case, sorted input included (it never checks whether
 * a range is already in order). In place apart from O(log n)
 * recursion, and not stable: the end swap can jump an element
 * over an equal one. It is here to be measured against the rest,
 * not to be used. Slow sort goes one step further: it is the
 * "multiply and surrender" parody of divide and conquer. To sort
 * a range it recursively sorts each half, compares the two half
 * maxima (the last element of each sorted half) and swaps the
 * larger one to the end of the range, then recursively sorts
 * everything except that last element -- which is the surrender:
 * all that work settles exactly one element, and the next round
 * re-sorts almost the whole range from scratch. The comparison
 * count depends only on n, never on the values, and grows faster
 * than any polynomial (roughly n^(log2 n / 2)): 100 elements
 * already need about 1.8 million comparisons, and 400 would
 * need over 12 billion. In place apart from O(n) recursion
 * (the surrender step only shortens the range by one), and not
 * stable. Like stooge sort, it is here to be measured, not used.
 * Patience sort is named after the card game: deal each element
 * onto the leftmost pile whose top card is larger than it (in the
 * chosen order), starting a new pile when no pile qualifies, then
 * repeatedly take the smallest pile top until the piles are gone.
 * The pile tops always stay in order left to right, so the pile
 * for each element is found by binary search, and a small heap
 * over the pile tops picks each next element: O(n log n) in
 * general. Input that runs against the chosen order (reversed,
 * for ascending) lands on a single pile and finishes in O(n),
 * while already-sorted input starts a new pile for every element
 * -- the mirror image of tim and strand sort, which love sorted
 * input. An element is only ever placed on a strictly larger top,
 * never on an equal one, and ties between pile tops go to the
 * leftmost pile, so equal elements keep their original order:
 * stable, at the cost of O(n) extra space for the piles.
 * {@link #lastSwaps()} counts elements written back. Tournament
 * sort runs a knockout bracket: the elements are the players,
 * neighbouring pairs play a match and the winner (the smaller
 * element, in the chosen order) advances, until one overall
 * champion sits at the top of the bracket. That champion is the
 * next element of the sorted array; it then retires, and only
 * the matches on its path to the top are replayed to crown the
 * next champion, so each element after the first costs
 * O(log n) comparisons and the whole sort is O(n log n) in
 * every case -- sorted input gets no discount, because the
 * bracket shape depends only on n. It is heap sort's close
 * relative (a winner tree instead of a heap: the bracket
 * remembers who won each match, so no element is ever compared
 * twice on the same path), and unlike heap sort it is stable
 * here: a match between equal elements goes to the one that
 * started earlier in the array. The price is O(n) extra space
 * for the bracket. {@link #lastSwaps()} counts elements
 * written back. Binary insertion sort is insertion sort with
 * the search replaced by a binary search: the sorted prefix is
 * already in order, so each new element's place in it is found
 * in O(log n) comparisons instead of a linear scan, cutting the
 * comparison count to O(n log n) in every case. The elements
 * between that place and the end of the prefix still have to
 * shift one slot right, so the moves stay O(n^2) -- it wins
 * when comparisons are expensive and moves are cheap. The
 * search finds the upper bound (the slot after any equal
 * elements), so equal elements keep their original order:
 * stable and in place. Unlike plain insertion sort it gets no
 * discount on sorted input, because the binary search runs in
 * full for every element.
 *
 * <p>Radix sort works on {@code int[]} only (it sorts digits, not
 * {@link Comparable} values): least-significant-digit, base 256, four
 * passes of one byte each, stable, O(4 * (n + 256)) time and O(n)
 * extra space, with the sign bit flipped so the full signed range --
 * negatives included -- sorts in the right order. It makes no
 * comparisons at all, so {@link #lastComparisons()} is 0 after a
 * radix sort and {@link #lastSwaps()} counts element writes.
 *
 * <p>Counting sort also works on {@code int[]} only: it counts how
 * often each value occurs instead of comparing values, so it runs in
 * O(n + k) time and O(n + k) extra space, where k is the value range
 * (max - min + 1). That is linear when the range is small and wasteful
 * when it is huge, so a range over {@link #MAX_COUNTING_RANGE} is
 * rejected with {@link IllegalArgumentException} -- use radix sort
 * there instead. It is stable and makes no comparisons.
 *
 * <p>Bucket sort also works on {@code int[]} only: it spreads the
 * values over n buckets by where each falls in the value range,
 * insertion-sorts each bucket, then reads the buckets back in order.
 * When the values are spread evenly each bucket holds about one
 * element and the whole sort is O(n) on average; when they cluster
 * into a few buckets the insertion sorts dominate and it degrades
 * to O(n^2) -- all values equal is the extreme. Unlike counting
 * sort it never allocates by value range, so the full signed range
 * (negatives included) is fine. Stable, O(n) extra space, and the
 * comparisons counted are the ones inside the buckets.
 *
 * <p>Comparison and swap counts for the most recent sort are available
 * through {@link #lastComparisons()} and {@link #lastSwaps()}. For
 * merge sort a "swap" is an element written back into the array, and
 * for quick sort's insertion-sort finish it is an element moved --
 * both are the honest cost of placing an element, just not a swap
 * between two positions.
 */
public final class Sorting {

    /** The algorithms this utility can run. */
    public enum Algorithm { MERGE, QUICK, HEAP, SHELL, INSERTION, SELECTION, BUBBLE, COMB, PANCAKE, GNOME, ODD_EVEN, CYCLE, TIM, STRAND, BITONIC, TREE, COCKTAIL, INTRO, STOOGE, SLOW, PATIENCE, TOURNAMENT, BINARY_INSERTION }

    /**
     * One timed run: which algorithm ran, how long it took, and what
     * it cost. Produced by {@link #benchmark(Algorithm, Comparable[])}.
     */
    public static final class Timing {
        public final Algorithm algorithm;
        public final long nanos;
        public final long comparisons;
        public final long swaps;

        private Timing(Algorithm algorithm, long nanos, long comparisons, long swaps) {
            this.algorithm = algorithm;
            this.nanos = nanos;
            this.comparisons = comparisons;
            this.swaps = swaps;
        }

        /** Elapsed time in milliseconds, with fractions. */
        public double millis() { return nanos / 1_000_000.0; }

        @Override
        public String toString() {
            return String.format("%-9s %8.2f ms  (comparisons=%,d, swaps=%,d)",
                    algorithm, millis(), comparisons, swaps);
        }
    }

    private static long comparisons;
    private static long swaps;

    /** Partitions smaller than this are finished with insertion sort. */
    private static final int QUICK_CUTOFF = 16;

    private Sorting() { }

    /**
     * Sort the array in ascending order with the given algorithm,
     * in place. MERGE, INSERTION, BUBBLE, GNOME, ODD_EVEN, TIM, STRAND, TREE, COCKTAIL, PATIENCE, TOURNAMENT and BINARY_INSERTION are stable;
     * QUICK, HEAP, SHELL, SELECTION, COMB, PANCAKE, CYCLE, BITONIC, INTRO, STOOGE and SLOW are not.
     */
    public static <T extends Comparable<T>> void sort(T[] array, Algorithm algorithm) {
        Objects.requireNonNull(algorithm, "algorithm must not be null");
        switch (algorithm) {
            case MERGE: mergeSort(array); break;
            case QUICK: quickSort(array); break;
            case HEAP: heapSort(array); break;
            case SHELL: shellSort(array); break;
            case INSERTION: insertionSort(array); break;
            case SELECTION: selectionSort(array); break;
            case BUBBLE: bubbleSort(array); break;
            case COMB: combSort(array); break;
            case PANCAKE: pancakeSort(array); break;
            case GNOME: gnomeSort(array); break;
            case ODD_EVEN: oddEvenSort(array); break;
            case CYCLE: cycleSort(array); break;
            case TIM: timSort(array); break;
            case STRAND: strandSort(array); break;
            case BITONIC: bitonicSort(array); break;
            case TREE: treeSort(array); break;
            case COCKTAIL: cocktailShakerSort(array); break;
            case INTRO: introSort(array); break;
            case STOOGE: stoogeSort(array); break;
            case SLOW: slowSort(array); break;
            case PATIENCE: patienceSort(array); break;
            case TOURNAMENT: tournamentSort(array); break;
            case BINARY_INSERTION: binaryInsertionSort(array); break;
            default: throw new IllegalArgumentException("unknown algorithm: " + algorithm);
        }
    }

    /** Sort the array in ascending order with the default algorithm (merge sort). */
    public static <T extends Comparable<T>> void sort(T[] array) {
        sort(array, Algorithm.MERGE);
    }

    /** Merge sort, ascending. Stable, O(n log n) time, O(n) extra space. */
    public static <T extends Comparable<T>> void mergeSort(T[] array) {
        mergeSort(array, true);
    }

    /** Merge sort, descending. Stable, O(n log n) time, O(n) extra space. */
    public static <T extends Comparable<T>> void mergeSortDescending(T[] array) {
        mergeSort(array, false);
    }

    private static <T extends Comparable<T>> void mergeSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        @SuppressWarnings("unchecked")
        T[] aux = (T[]) new Comparable[array.length];
        mergeSort(array, aux, 0, array.length, ascending);
    }

    private static <T extends Comparable<T>> void mergeSort(
            T[] a, T[] aux, int lo, int hi, boolean ascending) {
        if (hi - lo < 2) return;
        int mid = (lo + hi) / 2;
        mergeSort(a, aux, lo, mid, ascending);
        mergeSort(a, aux, mid, hi, ascending);
        merge(a, aux, lo, mid, hi, ascending);
    }

    /** Merge the sorted halves a[lo..mid) and a[mid..hi) back into a. */
    private static <T extends Comparable<T>> void merge(
            T[] a, T[] aux, int lo, int mid, int hi, boolean ascending) {
        int i = lo, j = mid, k = lo;
        while (i < mid && j < hi) {
            comparisons++;
            // "<=" (not "<") is what keeps merge sort stable: on a tie
            // the left half's element goes first.
            if (inOrder(a[i], a[j], ascending)) aux[k++] = a[i++];
            else aux[k++] = a[j++];
        }
        while (i < mid) aux[k++] = a[i++];
        while (j < hi) aux[k++] = a[j++];
        for (int t = lo; t < hi; t++) {
            a[t] = aux[t];
            swaps++;
        }
    }

    /** True when a should come no later than b in the sort order. */
    private static <T extends Comparable<T>> boolean inOrder(T a, T b, boolean ascending) {
        int cmp = a.compareTo(b);
        return ascending ? cmp <= 0 : cmp >= 0;
    }

    /** Quick sort, ascending. O(n log n) average, O(n) worst with a median-of-three pivot. */
    public static <T extends Comparable<T>> void quickSort(T[] array) {
        quickSort(array, true);
    }

    /** Quick sort, descending. O(n log n) average, O(n) worst with a median-of-three pivot. */
    public static <T extends Comparable<T>> void quickSortDescending(T[] array) {
        quickSort(array, false);
    }

    private static <T extends Comparable<T>> void quickSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        if (array.length > 1) {
            quickSort(array, 0, array.length - 1, ascending);
        }
    }

    private static <T extends Comparable<T>> void quickSort(
            T[] a, int lo, int hi, boolean ascending) {
        // Recurse on the smaller side and loop on the larger one, so the
        // recursion depth stays O(log n) even on adversarial input.
        while (hi - lo + 1 > QUICK_CUTOFF) {
            int pivotIndex = partition(a, lo, hi, ascending);
            if (pivotIndex - lo < hi - pivotIndex) {
                quickSort(a, lo, pivotIndex - 1, ascending);
                lo = pivotIndex + 1;
            } else {
                quickSort(a, pivotIndex + 1, hi, ascending);
                hi = pivotIndex - 1;
            }
        }
        insertionSort(a, lo, hi, ascending);
    }

    /** Lomuto partition around a median-of-three pivot. Returns the pivot's final index. */
    private static <T extends Comparable<T>> int partition(
            T[] a, int lo, int hi, boolean ascending) {
        int mid = lo + (hi - lo) / 2;
        int pivotIndex = medianOfThree(a, lo, mid, hi, ascending);
        swap(a, pivotIndex, hi);
        T pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            comparisons++;
            if (before(a[j], pivot, ascending)) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, hi);
        return i;
    }

    /** True when a should come strictly before b in the sort order. */
    private static <T extends Comparable<T>> boolean before(T a, T b, boolean ascending) {
        int cmp = a.compareTo(b);
        return ascending ? cmp < 0 : cmp > 0;
    }

    /** Index of the median of a[lo], a[mid], a[hi] under the sort order. */
    private static <T extends Comparable<T>> int medianOfThree(
            T[] a, int lo, int mid, int hi, boolean ascending) {
        if (compareInOrder(a[lo], a[mid], ascending) < 0) {
            if (compareInOrder(a[mid], a[hi], ascending) < 0) return mid;
            if (compareInOrder(a[lo], a[hi], ascending) < 0) return hi;
            return lo;
        }
        if (compareInOrder(a[lo], a[hi], ascending) < 0) return lo;
        if (compareInOrder(a[mid], a[hi], ascending) < 0) return hi;
        return mid;
    }

    /** Sign of the comparison between x and y in the sort order; counts as one comparison. */
    private static <T extends Comparable<T>> int compareInOrder(T x, T y, boolean ascending) {
        comparisons++;
        int cmp = x.compareTo(y);
        return ascending ? cmp : -cmp;
    }

    /** Insertion sort over a[lo..hi] -- fast on the small partitions quick sort leaves behind. */
    private static <T extends Comparable<T>> void insertionSort(
            T[] a, int lo, int hi, boolean ascending) {
        insertionSortFrom(a, lo, lo + 1, hi, ascending);
    }

    /** Insertion sort a[from..hi] into the already-sorted prefix a[lo..from). */
    private static <T extends Comparable<T>> void insertionSortFrom(
            T[] a, int lo, int from, int hi, boolean ascending) {
        for (int i = from; i <= hi; i++) {
            T key = a[i];
            int j = i - 1;
            // Shift right while a[j] belongs after the key; stop as soon
            // as a[j] is already in place (equal keys stop too, which
            // keeps the sort stable within this small range).
            while (j >= lo) {
                comparisons++;
                if (inOrder(a[j], key, ascending)) break;
                a[j + 1] = a[j];
                swaps++;
                j--;
            }
            a[j + 1] = key;
            swaps++;
        }
    }

    /** Heap sort, ascending, via {@link HeapSort}. O(n log n) in every case, in place. */
    public static <T extends Comparable<T>> void heapSort(T[] array) {
        Objects.requireNonNull(array, "array must not be null");
        HeapSort.sort(array);
        comparisons = HeapSort.lastComparisons();
        swaps = HeapSort.lastSwaps();
    }

    /** Heap sort, descending, via {@link HeapSort}. O(n log n) in every case, in place. */
    public static <T extends Comparable<T>> void heapSortDescending(T[] array) {
        Objects.requireNonNull(array, "array must not be null");
        HeapSort.sortDescending(array);
        comparisons = HeapSort.lastComparisons();
        swaps = HeapSort.lastSwaps();
    }

    /** Shell sort, ascending. In place, not stable; halving gap sequence. */
    public static <T extends Comparable<T>> void shellSort(T[] array) {
        shellSort(array, true);
    }

    /** Shell sort, descending. In place, not stable; halving gap sequence. */
    public static <T extends Comparable<T>> void shellSortDescending(T[] array) {
        shellSort(array, false);
    }

    private static <T extends Comparable<T>> void shellSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        // Halving gap sequence: insertion-sort each gap-spaced
        // subsequence, so far-apart elements move into place early
        // and the final gap-1 pass (plain insertion sort) runs on a
        // nearly sorted array. A shift counts as a move, the same
        // convention as the insertion-sort finish in quick sort.
        for (int gap = array.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < array.length; i++) {
                T key = array[i];
                int j = i;
                while (j >= gap) {
                    comparisons++;
                    if (inOrder(array[j - gap], key, ascending)) break;
                    array[j] = array[j - gap];
                    swaps++;
                    j -= gap;
                }
                array[j] = key;
                swaps++;
            }
        }
    }

    /** Insertion sort, ascending. Stable, in place, O(n) best / O(n^2) worst. */
    public static <T extends Comparable<T>> void insertionSort(T[] array) {
        insertionSort(array, true);
    }

    /** Insertion sort, descending. Stable, in place, O(n) best / O(n^2) worst. */
    public static <T extends Comparable<T>> void insertionSortDescending(T[] array) {
        insertionSort(array, false);
    }

    private static <T extends Comparable<T>> void insertionSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        // Grow a sorted prefix: take each element in turn and shift
        // the larger prefix elements one slot right until its place
        // is found. Equal elements are never shifted past, so the
        // sort is stable; a shift counts as a move, the same
        // convention as shell sort.
        for (int i = 1; i < array.length; i++) {
            T key = array[i];
            int j = i - 1;
            while (j >= 0) {
                comparisons++;
                if (inOrder(array[j], key, ascending)) break;
                array[j + 1] = array[j];
                swaps++;
                j--;
            }
            array[j + 1] = key;
            swaps++;
        }
    }

    /** Binary insertion sort, ascending. Stable, in place, O(n log n) comparisons, O(n^2) moves. */
    public static <T extends Comparable<T>> void binaryInsertionSort(T[] array) {
        binaryInsertionSort(array, true);
    }

    /** Binary insertion sort, descending. Stable, in place, O(n log n) comparisons, O(n^2) moves. */
    public static <T extends Comparable<T>> void binaryInsertionSortDescending(T[] array) {
        binaryInsertionSort(array, false);
    }

    private static <T extends Comparable<T>> void binaryInsertionSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        // Grow a sorted prefix like insertion sort, but find each
        // element's place in the prefix by binary search instead
        // of scanning: O(log n) comparisons per element. The
        // search is for the upper bound -- the first slot whose
        // element belongs strictly after the key -- so the key
        // lands behind any equal elements and the sort stays
        // stable. Shifting the elements after that slot one
        // place right is still O(n) moves per element, and a
        // shift counts as a move, the same convention as plain
        // insertion sort.
        for (int i = 1; i < array.length; i++) {
            T key = array[i];
            int lo = 0;
            int hi = i;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                comparisons++;
                if (inOrder(array[mid], key, ascending)) lo = mid + 1;
                else hi = mid;
            }
            for (int j = i; j > lo; j--) {
                array[j] = array[j - 1];
                swaps++;
            }
            array[lo] = key;
            swaps++;
        }
    }

    /** Selection sort, ascending. In place, not stable, O(n^2) comparisons, at most n - 1 swaps. */
    public static <T extends Comparable<T>> void selectionSort(T[] array) {
        selectionSort(array, true);
    }

    /** Selection sort, descending. In place, not stable, O(n^2) comparisons, at most n - 1 swaps. */
    public static <T extends Comparable<T>> void selectionSortDescending(T[] array) {
        selectionSort(array, false);
    }

    private static <T extends Comparable<T>> void selectionSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        // Grow a sorted prefix: scan the unsorted tail for its extreme
        // element and swap it into the next prefix slot. The scan never
        // short-circuits, so comparisons are always n(n - 1)/2 -- even
        // on sorted input -- but there is at most one swap per pass,
        // the fewest writes of any sort here. The long-range swap can
        // jump an element over an equal one, so it is not stable.
        for (int i = 0; i < array.length - 1; i++) {
            int extreme = i;
            for (int j = i + 1; j < array.length; j++) {
                comparisons++;
                if (before(array[j], array[extreme], ascending)) extreme = j;
            }
            swap(array, i, extreme);
        }
    }

    /** Bubble sort, ascending. Stable, in place, O(n) best (early exit) / O(n^2) worst. */
    public static <T extends Comparable<T>> void bubbleSort(T[] array) {
        bubbleSort(array, true);
    }

    /** Bubble sort, descending. Stable, in place, O(n) best (early exit) / O(n^2) worst. */
    public static <T extends Comparable<T>> void bubbleSortDescending(T[] array) {
        bubbleSort(array, false);
    }

    private static <T extends Comparable<T>> void bubbleSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        // Each pass swaps neighbouring out-of-order pairs, so the
        // extreme remaining element bubbles to the end of the pass
        // and the unsorted prefix shrinks by one. Equal neighbours
        // are never swapped, so the sort is stable; a pass with no
        // swap means the prefix is already sorted, so stop early --
        // that is what makes sorted input O(n) with n - 1 comparisons.
        for (int end = array.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                comparisons++;
                if (!inOrder(array[i], array[i + 1], ascending)) {
                    swap(array, i, i + 1);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    /** Comb sort, ascending. In place, not stable, O(n log n) best / O(n^2) worst; gap shrinks by 1.3. */
    public static <T extends Comparable<T>> void combSort(T[] array) {
        combSort(array, true);
    }

    /** Comb sort, descending. In place, not stable, O(n log n) best / O(n^2) worst; gap shrinks by 1.3. */
    public static <T extends Comparable<T>> void combSortDescending(T[] array) {
        combSort(array, false);
    }

    private static <T extends Comparable<T>> void combSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        // Bubble sort with a shrinking gap: compare elements a whole
        // gap apart first, so small values near the right end jump
        // home in a few swaps instead of crawling one step per pass
        // (bubble sort's "turtles"). The gap shrinks by 1.3 each
        // pass -- the factor found to work best in practice -- and
        // once it reaches 1 this is plain bubble sort, where a pass
        // with no swap proves the array sorted. The long-range
        // swaps can jump an element over an equal one, so unlike
        // bubble sort this is not stable.
        int gap = array.length;
        boolean sorted = false;
        while (gap > 1 || !sorted) {
            gap = Math.max(1, (int) (gap / 1.3));
            sorted = true;
            for (int i = 0; i + gap < array.length; i++) {
                comparisons++;
                if (!inOrder(array[i], array[i + gap], ascending)) {
                    swap(array, i, i + gap);
                    sorted = false;
                }
            }
        }
    }

    /** Pancake sort, ascending. In place, not stable, O(n^2) comparisons; sorts by prefix flips only. */
    public static <T extends Comparable<T>> void pancakeSort(T[] array) {
        pancakeSort(array, true);
    }

    /** Pancake sort, descending. In place, not stable, O(n^2) comparisons; sorts by prefix flips only. */
    public static <T extends Comparable<T>> void pancakeSortDescending(T[] array) {
        pancakeSort(array, false);
    }

    private static <T extends Comparable<T>> void pancakeSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        // Only one move is allowed: flip a prefix of the array
        // (reverse it), like sliding a spatula under a stack of
        // pancakes. Each round scans the unsorted prefix for the
        // element that belongs at its end -- the largest when
        // ascending, the smallest when descending -- flips it to
        // the front, then flips the whole prefix so it lands in
        // its final slot. At most two flips per element placed,
        // but the scan makes n(n - 1)/2 comparisons in every case,
        // sorted input included (it just needs no flips). The
        // reversals can jump an element over an equal one, so
        // this is not stable. Swap counts are the pairwise swaps
        // inside each flip.
        for (int size = array.length; size > 1; size--) {
            int extreme = 0;
            for (int j = 1; j < size; j++) {
                comparisons++;
                int cmp = array[j].compareTo(array[extreme]);
                if (ascending ? cmp > 0 : cmp < 0) extreme = j;
            }
            if (extreme != size - 1) {
                if (extreme != 0) flip(array, extreme);
                flip(array, size - 1);
            }
        }
    }

    /** Reverse array[0..end] in place -- one pancake flip. */
    private static <T> void flip(T[] array, int end) {
        for (int i = 0, j = end; i < j; i++, j--) swap(array, i, j);
    }

    /** Gnome sort, ascending. Stable, in place, O(n) best / O(n^2) worst; one walking index. */
    public static <T extends Comparable<T>> void gnomeSort(T[] array) {
        gnomeSort(array, true);
    }

    /** Gnome sort, descending. Stable, in place, O(n) best / O(n^2) worst; one walking index. */
    public static <T extends Comparable<T>> void gnomeSortDescending(T[] array) {
        gnomeSort(array, false);
    }

    private static <T extends Comparable<T>> void gnomeSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        // One index walks the array: if the element here belongs
        // after its predecessor, step forward; otherwise swap the
        // pair and step back, because the element just moved left
        // may still belong further left. Equal neighbours count
        // as in order and are never swapped, so the sort is
        // stable. Sorted input is a single forward walk of n - 1
        // comparisons; reversed input swaps at almost every step,
        // n(n - 1)/2 swaps in all -- the same work insertion sort
        // does by shifting, done here by swapping.
        int i = 1;
        while (i < array.length) {
            comparisons++;
            if (inOrder(array[i - 1], array[i], ascending)) {
                i++;
            } else {
                swap(array, i - 1, i);
                if (i > 1) i--;
            }
        }
    }

    /** Odd-even sort, ascending. Stable, in place, O(n) best / O(n^2) worst; alternating disjoint pairs. */
    public static <T extends Comparable<T>> void oddEvenSort(T[] array) {
        oddEvenSort(array, true);
    }

    /** Odd-even sort, descending. Stable, in place, O(n) best / O(n^2) worst; alternating disjoint pairs. */
    public static <T extends Comparable<T>> void oddEvenSortDescending(T[] array) {
        oddEvenSort(array, false);
    }

    private static <T extends Comparable<T>> void oddEvenSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        // Alternate phases over disjoint neighbouring pairs: first
        // (0,1), (2,3), ... then (1,2), (3,4), ... No pair in a
        // phase shares an element with another, so a phase could run
        // fully in parallel. A round of both phases with no swap
        // proves every neighbouring pair is in order. Equal
        // neighbours count as in order and are never swapped, so
        // the sort is stable; sorted input costs one clean round
        // of n - 1 comparisons.
        boolean swapped = true;
        while (swapped) {
            swapped = false;
            for (int start = 0; start <= 1; start++) {
                for (int i = start; i + 1 < array.length; i += 2) {
                    comparisons++;
                    if (!inOrder(array[i], array[i + 1], ascending)) {
                        swap(array, i, i + 1);
                        swapped = true;
                    }
                }
            }
        }
    }

    /** Cycle sort, ascending. Not stable, in place, O(n^2) comparisons, fewest possible writes. */
    public static <T extends Comparable<T>> void cycleSort(T[] array) {
        cycleSort(array, true);
    }

    /** Cycle sort, descending. Not stable, in place, O(n^2) comparisons, fewest possible writes. */
    public static <T extends Comparable<T>> void cycleSortDescending(T[] array) {
        cycleSort(array, false);
    }

    private static <T extends Comparable<T>> void cycleSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        // For each starting position, count how many later elements
        // belong before the element sitting there: that count is its
        // final position. Write it straight there, pick up the
        // element it displaced, and repeat until the cycle closes
        // back at the start. Every element is written at most once
        // -- already-placed elements are never touched again -- so
        // the write count (reported through lastSwaps) is the
        // minimum any in-place sort can manage, at the cost of
        // O(n^2) comparisons to keep finding final positions.
        // Duplicates are skipped over when placing, so equal
        // elements fill consecutive slots instead of looping.
        for (int start = 0; start < array.length - 1; start++) {
            T item = array[start];
            int pos = cyclePosition(array, start, item, ascending);
            if (pos == start) continue;
            while (true) {
                while (item.compareTo(array[pos]) == 0) pos++;
                T displaced = array[pos];
                array[pos] = item;
                swaps++;
                item = displaced;
                if (pos == start) break;
                pos = cyclePosition(array, start, item, ascending);
            }
        }
    }

    /** Final index for item, given that positions before start are already placed. */
    private static <T extends Comparable<T>> int cyclePosition(
            T[] array, int start, T item, boolean ascending) {
        int pos = start;
        for (int i = start + 1; i < array.length; i++) {
            comparisons++;
            int cmp = array[i].compareTo(item);
            if (ascending ? cmp < 0 : cmp > 0) pos++;
        }
        return pos;
    }

    /** Tim sort, ascending. Stable, adaptive: O(n) best / O(n log n) worst, O(n) extra space. */
    public static <T extends Comparable<T>> void timSort(T[] array) {
        timSort(array, true);
    }

    /** Tim sort, descending. Stable, adaptive: O(n) best / O(n log n) worst, O(n) extra space. */
    public static <T extends Comparable<T>> void timSortDescending(T[] array) {
        timSort(array, false);
    }

    /** Runs shorter than this are extended with insertion sort. */
    private static final int TIM_MIN_RUN = 32;

    private static <T extends Comparable<T>> void timSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        // Find natural runs: stretches already in order are kept as
        // they are, strictly out-of-order stretches are reversed
        // (strict, so equal elements are never reordered and the
        // sort stays stable). Short runs are extended to TIM_MIN_RUN
        // with insertion sort, which is fast at that size. Runs are
        // then merged pairwise with the same stable merge as merge
        // sort, so sorted input -- one run -- costs n - 1
        // comparisons and no merges at all.
        List<int[]> runs = new ArrayList<>();
        int start = 0;
        while (start < array.length) {
            int end = start + 1;
            if (end < array.length) {
                comparisons++;
                boolean reversed = before(array[end], array[start], ascending);
                end++;
                while (end < array.length) {
                    comparisons++;
                    boolean continues = reversed
                            ? before(array[end], array[end - 1], ascending)
                            : inOrder(array[end - 1], array[end], ascending);
                    if (!continues) break;
                    end++;
                }
                if (reversed) {
                    for (int i = start, j = end - 1; i < j; i++, j--) swap(array, i, j);
                }
            }
            int target = Math.min(array.length, start + TIM_MIN_RUN);
            if (end < target) {
                insertionSortFrom(array, start, end, target - 1, ascending);
                end = target;
            }
            runs.add(new int[] {start, end});
            start = end;
        }
        @SuppressWarnings("unchecked")
        T[] aux = (T[]) new Comparable[array.length];
        while (runs.size() > 1) {
            List<int[]> merged = new ArrayList<>();
            for (int r = 0; r < runs.size(); r += 2) {
                if (r + 1 >= runs.size()) {
                    merged.add(runs.get(r));
                    continue;
                }
                int lo = runs.get(r)[0];
                int mid = runs.get(r)[1];
                int hi = runs.get(r + 1)[1];
                merge(array, aux, lo, mid, hi, ascending);
                merged.add(new int[] {lo, hi});
            }
            runs = merged;
        }
    }

    /** Strand sort, ascending. Stable, adaptive: O(n) best / O(n^2) worst, O(n) extra space. */
    public static <T extends Comparable<T>> void strandSort(T[] array) {
        strandSort(array, true);
    }

    /** Strand sort, descending. Stable, adaptive: O(n) best / O(n^2) worst, O(n) extra space. */
    public static <T extends Comparable<T>> void strandSortDescending(T[] array) {
        strandSort(array, false);
    }

    private static <T extends Comparable<T>> void strandSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        // Each round pulls one strand out of the remaining elements:
        // start with the first, then keep every later element that
        // belongs after the last one taken (equal elements join, so
        // their order is kept). The strand is already in order, so
        // merging it into the result is a plain two-way merge, with
        // ties going to the result -- its elements came from earlier
        // strands, which is what keeps the sort stable. Sorted input
        // is one strand and one merge into an empty result: n - 1
        // comparisons. Reversed input makes every strand a single
        // element, so there are n rounds and the worst case is O(n^2).
        List<T> remaining = new ArrayList<>();
        for (T element : array) remaining.add(element);
        List<T> result = new ArrayList<>();
        while (!remaining.isEmpty()) {
            List<T> strand = new ArrayList<>();
            strand.add(remaining.remove(0));
            for (int i = 0; i < remaining.size(); ) {
                comparisons++;
                if (inOrder(strand.get(strand.size() - 1), remaining.get(i), ascending)) {
                    strand.add(remaining.remove(i));
                } else {
                    i++;
                }
            }
            List<T> merged = new ArrayList<>(result.size() + strand.size());
            int i = 0, j = 0;
            while (i < result.size() && j < strand.size()) {
                comparisons++;
                if (inOrder(result.get(i), strand.get(j), ascending)) {
                    merged.add(result.get(i++));
                } else {
                    merged.add(strand.get(j++));
                }
                swaps++;
            }
            while (i < result.size()) { merged.add(result.get(i++)); swaps++; }
            while (j < strand.size()) { merged.add(strand.get(j++)); swaps++; }
            result = merged;
        }
        for (int i = 0; i < array.length; i++) array[i] = result.get(i);
    }

    /** Bitonic sort, ascending. Not stable, O(n log^2 n) in every case, O(log n) stack. */
    public static <T extends Comparable<T>> void bitonicSort(T[] array) {
        bitonicSort(array, true);
    }

    /** Bitonic sort, descending. Not stable, O(n log^2 n) in every case, O(log n) stack. */
    public static <T extends Comparable<T>> void bitonicSortDescending(T[] array) {
        bitonicSort(array, false);
    }

    private static <T extends Comparable<T>> void bitonicSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        bitonicSort(array, 0, array.length, ascending);
    }

    private static <T extends Comparable<T>> void bitonicSort(
            T[] array, int lo, int n, boolean ascending) {
        if (n <= 1) return;
        // Sort the first half against the target direction and the
        // second half with it: together they form a bitonic
        // sequence, which one merge then puts in order.
        int half = n / 2;
        bitonicSort(array, lo, half, !ascending);
        bitonicSort(array, lo + half, n - half, ascending);
        bitonicMerge(array, lo, n, ascending);
    }

    private static <T extends Comparable<T>> void bitonicMerge(
            T[] array, int lo, int n, boolean ascending) {
        if (n <= 1) return;
        // Compare-exchange pairs a power-of-two step apart, then
        // merge both parts. Taking the largest power of two below
        // n (rather than n / 2) is what lets any length work, not
        // just powers of two. The pairs are fixed in advance, so
        // the comparison count depends only on n.
        int step = 1;
        while (step * 2 < n) step *= 2;
        for (int i = lo; i < lo + n - step; i++) {
            comparisons++;
            if (!inOrder(array[i], array[i + step], ascending)) {
                swap(array, i, i + step); // swap() counts it
            }
        }
        bitonicMerge(array, lo, step, ascending);
        bitonicMerge(array, lo + step, n - step, ascending);
    }

    /** Tree sort, ascending. Stable, O(n log n) average / O(n^2) worst, O(n) extra space. */
    public static <T extends Comparable<T>> void treeSort(T[] array) {
        treeSort(array, true);
    }

    /** Tree sort, descending. Stable, O(n log n) average / O(n^2) worst, O(n) extra space. */
    public static <T extends Comparable<T>> void treeSortDescending(T[] array) {
        treeSort(array, false);
    }

    private static final class TreeNode<T> {
        final T value;
        TreeNode<T> left;
        TreeNode<T> right;

        TreeNode(T value) { this.value = value; }
    }

    private static <T extends Comparable<T>> void treeSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        // Insert every element into a binary search tree. The side an
        // element belongs on flips with the direction, so one inorder
        // walk (left, node, right) always visits values in the target
        // order. Equal elements go right either way, which is what
        // keeps them in their original order (stable).
        TreeNode<T> root = new TreeNode<>(array[0]);
        for (int i = 1; i < array.length; i++) {
            TreeNode<T> node = new TreeNode<>(array[i]);
            TreeNode<T> cur = root;
            for (;;) {
                comparisons++;
                boolean goLeft = ascending
                        ? node.value.compareTo(cur.value) < 0
                        : node.value.compareTo(cur.value) > 0;
                if (goLeft) {
                    if (cur.left == null) { cur.left = node; break; }
                    cur = cur.left;
                } else {
                    if (cur.right == null) { cur.right = node; break; }
                    cur = cur.right;
                }
            }
        }
        // Iterative inorder traversal with an explicit stack: sorted
        // input makes a degenerate tree n deep, and recursion would
        // overflow the call stack long before the sort finished.
        List<TreeNode<T>> stack = new ArrayList<>();
        TreeNode<T> cur = root;
        int index = 0;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.add(cur);
                cur = cur.left;
            }
            cur = stack.remove(stack.size() - 1);
            array[index++] = cur.value;
            swaps++; // writes back into the array
            cur = cur.right;
        }
    }

    /** Cocktail shaker sort, ascending. Stable, in place, O(n) best (early exit) / O(n^2) worst. */
    public static <T extends Comparable<T>> void cocktailShakerSort(T[] array) {
        cocktailShakerSort(array, true);
    }

    /** Cocktail shaker sort, descending. Stable, in place, O(n) best (early exit) / O(n^2) worst. */
    public static <T extends Comparable<T>> void cocktailShakerSortDescending(T[] array) {
        cocktailShakerSort(array, false);
    }

    private static <T extends Comparable<T>> void cocktailShakerSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        // Bubble sort in both directions. A forward pass bubbles the
        // extreme remaining element to the right end of the unsorted
        // window; a backward pass then bubbles the opposite extreme
        // to the left end, so the window shrinks from both sides.
        // The backward pass is the point: a small value near the
        // right end (bubble sort's "turtle") crawls left one step
        // per forward pass, but one backward sweep carries it all
        // the way home. Equal neighbours are never swapped, so the
        // sort is stable; a pass with no swap proves the window is
        // already sorted, so sorted input costs one clean forward
        // pass -- O(n) with n - 1 comparisons.
        int start = 0;
        int end = array.length - 1;
        while (start < end) {
            boolean swapped = false;
            for (int i = start; i < end; i++) {
                comparisons++;
                if (!inOrder(array[i], array[i + 1], ascending)) {
                    swap(array, i, i + 1);
                    swapped = true;
                }
            }
            if (!swapped) break;
            end--; // the right end now holds its final element
            swapped = false;
            for (int i = end; i > start; i--) {
                comparisons++;
                if (!inOrder(array[i - 1], array[i], ascending)) {
                    swap(array, i - 1, i);
                    swapped = true;
                }
            }
            if (!swapped) break;
            start++; // the left end now holds its final element
        }
    }

    /** Intro sort, ascending. In place, not stable, O(n log n) in every case. */
    public static <T extends Comparable<T>> void introSort(T[] array) {
        introSort(array, true);
    }

    /** Intro sort, descending. In place, not stable, O(n log n) in every case. */
    public static <T extends Comparable<T>> void introSortDescending(T[] array) {
        introSort(array, false);
    }

    private static <T extends Comparable<T>> void introSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        // Depth limit 2*floor(log2 n): a balanced quick sort never
        // recurses deeper than about log2 n, so twice that means
        // partitioning is going badly and heap sort should take over.
        int depthLimit = 2 * (31 - Integer.numberOfLeadingZeros(array.length));
        introSort(array, 0, array.length - 1, depthLimit, ascending);
    }

    private static <T extends Comparable<T>> void introSort(
            T[] a, int lo, int hi, int depthLimit, boolean ascending) {
        while (hi - lo + 1 > QUICK_CUTOFF) {
            if (depthLimit == 0) {
                // Partitioning has split badly too many times in a
                // row: heap sort finishes this range in O(k log k)
                // whatever the values are, which is the guarantee
                // plain quick sort cannot make.
                heapSortRange(a, lo, hi, ascending);
                return;
            }
            depthLimit--;
            int pivotIndex = partition(a, lo, hi, ascending);
            // Recurse on the smaller side, loop on the larger, so
            // the call stack stays O(log n); the depth limit is
            // spent on every partition either way.
            if (pivotIndex - lo < hi - pivotIndex) {
                introSort(a, lo, pivotIndex - 1, depthLimit, ascending);
                lo = pivotIndex + 1;
            } else {
                introSort(a, pivotIndex + 1, hi, depthLimit, ascending);
                hi = pivotIndex - 1;
            }
        }
        insertionSort(a, lo, hi, ascending);
    }

    /** Heap sort over a[lo..hi] only -- intro sort's fallback. */
    private static <T extends Comparable<T>> void heapSortRange(
            T[] a, int lo, int hi, boolean ascending) {
        int n = hi - lo + 1;
        // Build the heap bottom-up: the root is the element that
        // belongs at the end of the range (largest ascending,
        // smallest descending).
        for (int i = n / 2 - 1; i >= 0; i--) siftDown(a, lo, i, n, ascending);
        for (int end = n - 1; end > 0; end--) {
            swap(a, lo, lo + end);
            siftDown(a, lo, 0, end, ascending);
        }
    }

    private static <T extends Comparable<T>> void siftDown(
            T[] a, int lo, int root, int size, boolean ascending) {
        int i = root;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int latest = i;
            if (left < size && compareInOrder(a[lo + left], a[lo + latest], ascending) > 0) {
                latest = left;
            }
            if (right < size && compareInOrder(a[lo + right], a[lo + latest], ascending) > 0) {
                latest = right;
            }
            if (latest == i) return;
            swap(a, lo + i, lo + latest);
            i = latest;
        }
    }

    /** Stooge sort, ascending. In place, not stable, O(n^2.71) in every case. */
    public static <T extends Comparable<T>> void stoogeSort(T[] array) {
        stoogeSort(array, true);
    }

    /** Stooge sort, descending. In place, not stable, O(n^2.71) in every case. */
    public static <T extends Comparable<T>> void stoogeSortDescending(T[] array) {
        stoogeSort(array, false);
    }

    private static <T extends Comparable<T>> void stoogeSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        stoogeSort(array, 0, array.length - 1, ascending);
    }

    private static <T extends Comparable<T>> void stoogeSort(
            T[] a, int lo, int hi, boolean ascending) {
        // The ends first: after this swap a[lo] is no larger (in the
        // chosen order) than a[hi], which is all a two-element range
        // needs and what the recursive passes below build on.
        comparisons++;
        if (!inOrder(a[lo], a[hi], ascending)) swap(a, lo, hi);
        int length = hi - lo + 1;
        if (length > 2) {
            // Sort the first two thirds, then the last two thirds,
            // then the first two thirds again. The second pass can
            // push a small element into the first third's territory
            // after the first pass has finished with it, so the
            // third pass is not optional -- it is the one that
            // leaves the whole range in order. Three calls on 2n/3
            // elements is also why this costs O(n^2.71): every level
            // of recursion does 3 * (2/3)^2.71 = 1 times the work of
            // the level above, with log_{1.5}(n) levels of it.
            int third = length / 3;
            stoogeSort(a, lo, hi - third, ascending);
            stoogeSort(a, lo + third, hi, ascending);
            stoogeSort(a, lo, hi - third, ascending);
        }
    }

    /** Slow sort, ascending. In place, not stable, superpolynomial in every case. */
    public static <T extends Comparable<T>> void slowSort(T[] array) {
        slowSort(array, true);
    }

    /** Slow sort, descending. In place, not stable, superpolynomial in every case. */
    public static <T extends Comparable<T>> void slowSortDescending(T[] array) {
        slowSort(array, false);
    }

    private static <T extends Comparable<T>> void slowSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        slowSort(array, 0, array.length - 1, ascending);
    }

    private static <T extends Comparable<T>> void slowSort(
            T[] a, int lo, int hi, boolean ascending) {
        if (lo >= hi) return;
        int mid = lo + (hi - lo) / 2;
        // Multiply: sort each half on its own. Afterwards the
        // element that belongs last in the whole range is one of
        // the two half-ends, a[mid] and a[hi].
        slowSort(a, lo, mid, ascending);
        slowSort(a, mid + 1, hi, ascending);
        comparisons++;
        if (!inOrder(a[mid], a[hi], ascending)) swap(a, mid, hi);
        // Surrender: a[hi] is settled, but instead of merging the
        // two sorted halves (which is what merge sort does, and
        // why it is fast), slow sort throws that structure away
        // and re-sorts the rest of the range from scratch. One
        // element per round, each round almost as big as the
        // last, is what makes the cost superpolynomial.
        slowSort(a, lo, hi - 1, ascending);
    }

    /** Patience sort, ascending. Stable, O(n) on reversed input, O(n log n) in general, O(n) extra space. */
    public static <T extends Comparable<T>> void patienceSort(T[] array) {
        patienceSort(array, true);
    }

    /** Patience sort, descending. Stable, O(n) on ascending input, O(n log n) in general, O(n) extra space. */
    public static <T extends Comparable<T>> void patienceSortDescending(T[] array) {
        patienceSort(array, false);
    }

    private static <T extends Comparable<T>> void patienceSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        // Deal the elements onto piles, like the card game. Each
        // element goes on the leftmost pile whose top is strictly
        // larger (in the chosen order); if no pile qualifies it
        // starts a new pile on the right. Strictly larger matters:
        // an element never lands on an equal one, so equal elements
        // end up in piles left to right in their original order and
        // the sort is stable. The pile tops stay in order left to
        // right throughout -- everything left of the chosen pile
        // has a top no larger than the element, everything right of
        // it has a top larger than the old top, hence larger than
        // the element -- so the pile is found by binary search.
        List<List<T>> piles = new ArrayList<>();
        for (T element : array) {
            int lo = 0;
            int hi = piles.size();
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                List<T> pile = piles.get(mid);
                if (compareInOrder(pile.get(pile.size() - 1), element, ascending) > 0) {
                    hi = mid;
                } else {
                    lo = mid + 1;
                }
            }
            if (lo == piles.size()) piles.add(new ArrayList<>());
            piles.get(lo).add(element);
        }
        // Take the piles apart: repeatedly lift the smallest top
        // (in the chosen order) and write it back. A heap over the
        // pile indices keeps each pick at O(log piles); ties go to
        // the leftmost pile, which is where the earlier of two
        // equal elements sits, keeping the sort stable. Each pile
        // is a stack -- elements come off in the reverse of the
        // order they were dealt, which is sorted order within the
        // pile because every card dealt onto it was smaller than
        // the one below.
        PriorityQueue<Integer> tops = new PriorityQueue<>((p, q) -> {
            List<T> pileP = piles.get(p);
            List<T> pileQ = piles.get(q);
            int cmp = compareInOrder(pileP.get(pileP.size() - 1),
                    pileQ.get(pileQ.size() - 1), ascending);
            return cmp != 0 ? cmp : Integer.compare(p, q);
        });
        for (int i = 0; i < piles.size(); i++) tops.add(i);
        int out = 0;
        while (!tops.isEmpty()) {
            int p = tops.poll();
            List<T> pile = piles.get(p);
            array[out++] = pile.remove(pile.size() - 1);
            swaps++;
            if (!pile.isEmpty()) tops.add(p);
        }
    }

    /** Tournament sort, ascending. Stable, O(n log n) in every case, O(n) extra space. */
    public static <T extends Comparable<T>> void tournamentSort(T[] array) {
        tournamentSort(array, true);
    }

    /** Tournament sort, descending. Stable, O(n log n) in every case, O(n) extra space. */
    public static <T extends Comparable<T>> void tournamentSortDescending(T[] array) {
        tournamentSort(array, false);
    }

    private static <T extends Comparable<T>> void tournamentSort(T[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        checkElements(array);
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        // A knockout bracket (winner tree) over the elements. The
        // leaves are the players -- each leaf holds the index of
        // one element in the copy below, or -1 for a bye (padding
        // up to a power of two) or a player who has retired. Every
        // internal node holds the winner of the match between its
        // two children: the smaller element in the chosen order,
        // with ties going to the player who started earlier in
        // the array, which is what makes the sort stable. The
        // champion at the root is the next element of the sorted
        // array; retiring it and replaying only the matches on
        // its path to the root crowns the next champion in
        // O(log n) comparisons, so the whole sort is O(n log n)
        // in every case -- the bracket shape depends only on n,
        // so sorted input gets no discount.
        T[] players = array.clone();
        int size = 1;
        while (size < players.length) size *= 2;
        int[] bracket = new int[2 * size];
        for (int i = 0; i < size; i++) {
            bracket[size + i] = i < players.length ? i : -1;
        }
        for (int node = size - 1; node >= 1; node--) {
            bracket[node] = winner(players, bracket[2 * node], bracket[2 * node + 1], ascending);
        }
        for (int out = 0; out < players.length; out++) {
            int champion = bracket[1];
            array[out] = players[champion];
            swaps++;
            // Retire the champion and replay its path to the root.
            int node = size + champion;
            bracket[node] = -1;
            for (node /= 2; node >= 1; node /= 2) {
                bracket[node] = winner(players, bracket[2 * node], bracket[2 * node + 1], ascending);
            }
        }
    }

    /** Winner of one tournament match: the earlier of two equal players, byes always lose. */
    private static <T extends Comparable<T>> int winner(T[] players, int p, int q, boolean ascending) {
        if (p < 0) return q;
        if (q < 0) return p;
        int cmp = compareInOrder(players[p], players[q], ascending);
        if (cmp != 0) return cmp < 0 ? p : q;
        return Math.min(p, q);
    }

    /** Radix sort for int arrays, ascending. Stable, O(4 * (n + 256)) time, O(n) extra space. */
    public static void radixSort(int[] array) {
        radixSort(array, true);
    }

    /** Radix sort for int arrays, descending. Stable within equal values, O(4 * (n + 256)) time. */
    public static void radixSortDescending(int[] array) {
        radixSort(array, false);
    }

    private static void radixSort(int[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        // Least-significant-digit radix sort, base 256: four passes, one
        // per byte. Flipping the sign bit makes the unsigned byte order
        // match signed int order, so negatives (including
        // Integer.MIN_VALUE) sort correctly, and each pass is a stable
        // counting sort on one byte: O(n + 256) time, O(n) extra space.
        int[] aux = new int[array.length];
        int[] src = array;
        int[] dst = aux;
        for (int pass = 0; pass < 4; pass++) {
            int[] count = new int[256];
            for (int value : src) count[digit(value, pass)]++;
            // Prefix sums: count[d] becomes the end position of digit d.
            for (int d = 1; d < 256; d++) count[d] += count[d - 1];
            // Walk right to left so equal values keep their order.
            for (int i = src.length - 1; i >= 0; i--) {
                dst[--count[digit(src[i], pass)]] = src[i];
                swaps++;
            }
            int[] tmp = src;
            src = dst;
            dst = tmp;
        }
        // Four (even) passes put the sorted data back in `array`.
        if (src != array) System.arraycopy(src, 0, array, 0, array.length);
        if (!ascending) {
            for (int i = 0, j = array.length - 1; i < j; i++, j--) {
                int tmp = array[i];
                array[i] = array[j];
                array[j] = tmp;
                swaps++;
            }
        }
    }

    /** The pass-th byte of value, with the sign bit flipped so signed order matches byte order. */
    private static int digit(int value, int pass) {
        return ((value ^ Integer.MIN_VALUE) >>> (pass * 8)) & 0xFF;
    }

/** Largest value range counting sort will allocate a count array for. */
    public static final int MAX_COUNTING_RANGE = 10_000_000;

    /** Counting sort for int arrays, ascending. Stable, O(n + k) time and space, k = value range. */
    public static void countingSort(int[] array) {
        countingSort(array, true);
    }

    /** Counting sort for int arrays, descending. Stable within equal values, O(n + k) time and space. */
    public static void countingSortDescending(int[] array) {
        countingSort(array, false);
    }

    private static void countingSort(int[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        int min = array[0];
        int max = array[0];
        for (int value : array) {
            if (value < min) min = value;
            if (value > max) max = value;
        }
        // k is the value range; the count array is O(k), so refuse a
        // range that would dwarf the input instead of allocating it.
        long range = (long) max - min + 1;
        if (range > MAX_COUNTING_RANGE) {
            throw new IllegalArgumentException(
                    "counting sort value range " + range + " exceeds MAX_COUNTING_RANGE ("
                            + MAX_COUNTING_RANGE + "); use radixSort for wide ranges");
        }
        int[] count = new int[(int) range];
        for (int value : array) count[value - min]++;
        // Prefix sums: count[v] becomes the end position of value v + min.
        for (int i = 1; i < count.length; i++) count[i] += count[i - 1];
        // Walk right to left so equal values keep their order (stable).
        int[] aux = new int[array.length];
        for (int i = array.length - 1; i >= 0; i--) {
            aux[--count[array[i] - min]] = array[i];
            swaps++;
        }
        System.arraycopy(aux, 0, array, 0, array.length);
        if (!ascending) {
            for (int i = 0, j = array.length - 1; i < j; i++, j--) {
                int tmp = array[i];
                array[i] = array[j];
                array[j] = tmp;
                swaps++;
            }
        }
    }


    /** Bucket sort for int arrays, ascending. Stable, O(n) average / O(n^2) worst, O(n) extra space. */
    public static void bucketSort(int[] array) {
        bucketSort(array, true);
    }

    /** Bucket sort for int arrays, descending. Stable within equal values, O(n) average / O(n^2) worst. */
    public static void bucketSortDescending(int[] array) {
        bucketSort(array, false);
    }

    private static void bucketSort(int[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        int min = array[0];
        int max = array[0];
        for (int value : array) {
            if (value < min) min = value;
            if (value > max) max = value;
        }
        // One bucket per element, each covering an equal slice of the
        // value range. The index maths is done in long so the full
        // signed range (min = Integer.MIN_VALUE, max = MAX_VALUE)
        // cannot overflow; unlike counting sort nothing is allocated
        // by range, so wide ranges are fine -- they just leave most
        // buckets empty. Values are appended in input order and each
        // bucket is insertion-sorted stably, so equal values keep
        // their order.
        int bucketCount = array.length;
        long range = (long) max - min + 1;
        List<List<Integer>> buckets = new ArrayList<>(bucketCount);
        for (int i = 0; i < bucketCount; i++) buckets.add(new ArrayList<>());
        for (int value : array) {
            int index = (int) (((long) value - min) * bucketCount / range);
            buckets.get(index).add(value);
        }
        int position = 0;
        for (List<Integer> bucket : buckets) {
            // Insertion sort inside the bucket: with evenly spread
            // values a bucket holds about one element, so this is
            // nearly free; clustered values make it O(k^2) per bucket.
            for (int i = 1; i < bucket.size(); i++) {
                int key = bucket.get(i);
                int j = i - 1;
                while (j >= 0) {
                    comparisons++;
                    if (bucket.get(j) <= key) break;
                    bucket.set(j + 1, bucket.get(j));
                    swaps++;
                    j--;
                }
                bucket.set(j + 1, key);
            }
            for (int value : bucket) {
                array[position++] = value;
                swaps++;
            }
        }
        if (!ascending) {
            for (int i = 0, j = array.length - 1; i < j; i++, j--) {
                int tmp = array[i];
                array[i] = array[j];
                array[j] = tmp;
                swaps++;
            }
        }
    }

    /** Largest value range pigeonhole sort will allocate one hole per value for. */
    public static final int MAX_PIGEONHOLE_RANGE = 10_000_000;

    /** Pigeonhole sort for int arrays, ascending. Stable, O(n + k) time and space, k = value range. */
    public static void pigeonholeSort(int[] array) {
        pigeonholeSort(array, true);
    }

    /** Pigeonhole sort for int arrays, descending. Stable within equal values, O(n + k) time and space. */
    public static void pigeonholeSortDescending(int[] array) {
        pigeonholeSort(array, false);
    }

    private static void pigeonholeSort(int[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        comparisons = 0;
        swaps = 0;
        if (array.length < 2) return;
        int min = array[0];
        int max = array[0];
        for (int value : array) {
            if (value < min) min = value;
            if (value > max) max = value;
        }
        // One hole per value in the range, so the holes are O(k) and a
        // range that would dwarf the input is refused, exactly as in
        // counting sort. The difference: each hole stores the elements
        // themselves (in input order, so the sort is stable) instead
        // of a count, which is what makes pigeonhole sort the natural
        // fit when records carry more than just their key. No element
        // is ever compared with another.
        long range = (long) max - min + 1;
        if (range > MAX_PIGEONHOLE_RANGE) {
            throw new IllegalArgumentException(
                    "pigeonhole sort value range " + range + " exceeds MAX_PIGEONHOLE_RANGE ("
                            + MAX_PIGEONHOLE_RANGE + "); use radixSort for wide ranges");
        }
        List<List<Integer>> holes = new ArrayList<>((int) range);
        for (int i = 0; i < range; i++) holes.add(null);
        for (int value : array) {
            int index = value - min;
            List<Integer> hole = holes.get(index);
            if (hole == null) {
                hole = new ArrayList<>();
                holes.set(index, hole);
            }
            hole.add(value);
        }
        // Collect the holes in order (reverse order for descending);
        // inside a hole the input order is kept either way.
        int position = 0;
        for (int i = 0; i < holes.size(); i++) {
            List<Integer> hole = holes.get(ascending ? i : holes.size() - 1 - i);
            if (hole == null) continue;
            for (int value : hole) {
                array[position++] = value;
                swaps++;
            }
        }
    }

    /** Flash sort for int arrays, ascending. Not stable, O(n) average / O(n^2) worst, O(m) extra space. */
    public static void flashSort(int[] array) {
        flashSort(array, true);
    }

    /** Flash sort for int arrays, descending. Not stable, O(n) average / O(n^2) worst, O(m) extra space. */
    public static void flashSortDescending(int[] array) {
        flashSort(array, false);
    }

    private static void flashSort(int[] array, boolean ascending) {
        Objects.requireNonNull(array, "array must not be null");
        comparisons = 0;
        swaps = 0;
        int n = array.length;
        if (n < 2) return;
        int min = array[0];
        int max = array[0];
        int maxIndex = 0;
        for (int i = 0; i < n; i++) {
            if (array[i] < min) min = array[i];
            if (array[i] > max) {
                max = array[i];
                maxIndex = i;
            }
        }
        if (min == max) return;
        // Flash sort (Neubert, 1998) assumes the values are spread
        // roughly evenly over [min, max], so each value's rank can be
        // estimated by linear interpolation instead of by comparing.
        // The range is split into m ~ 0.45n classes; counting how many
        // values fall in each class and prefix-summing the counts
        // gives every class its slice of the array. One permutation
        // pass then moves each element into its own class's slice --
        // after that every element is already close to home, and a
        // plain insertion sort finishes in near-linear time. When
        // values cluster into a few classes the estimate is poor and
        // the insertion finish degrades towards O(n^2); unlike bucket
        // sort no per-bucket lists are allocated, only the m counters.
        // The class maths is done in long so the full signed range
        // (min = Integer.MIN_VALUE, max = MAX_VALUE) cannot overflow.
        int m = Math.max(1, (int) (0.45 * n));
        // The permutation below starts from the maximum parked at
        // index 0: the maximum belongs to the last class, whose slice
        // ends at n, so the first cycle always has somewhere to go.
        int tmp = array[0];
        array[0] = array[maxIndex];
        array[maxIndex] = tmp;
        if (maxIndex != 0) swaps++;
        int[] limit = new int[m];
        for (int value : array) limit[flashClass(value, min, max, m)]++;
        for (int i = 1; i < m; i++) limit[i] += limit[i - 1];
        // limit[k] is now the end (exclusive) of class k's slice.
        // Walk the array; whenever the element at j sits in a slice
        // that is already finished, step on, otherwise follow the
        // cycle: carry the element to the last free slot of its own
        // class's slice, pick up whatever was displaced, repeat until
        // the cycle closes back at j. Each element moves at most
        // once in this pass, so it is O(n) with tiny constants.
        int move = 0;
        int j = 0;
        int k = m - 1;
        while (move < n - 1) {
            while (j > limit[k] - 1) {
                j++;
                k = flashClass(array[j], min, max, m);
            }
            int flash = array[j];
            while (j != limit[k]) {
                k = flashClass(flash, min, max, m);
                int displaced = array[--limit[k]];
                array[limit[k]] = flash;
                swaps++;
                flash = displaced;
                move++;
            }
        }
        // Insertion-sort finish over the whole array: elements are
        // inside (or next to) their class slice, so each one only
        // walks a short distance left when the spread is even.
        for (int i = 1; i < n; i++) {
            int key = array[i];
            int p = i - 1;
            while (p >= 0) {
                comparisons++;
                if (array[p] <= key) break;
                array[p + 1] = array[p];
                swaps++;
                p--;
            }
            array[p + 1] = key;
        }
        if (!ascending) {
            for (int i = 0, p = n - 1; i < p; i++, p--) {
                int t = array[i];
                array[i] = array[p];
                array[p] = t;
                swaps++;
            }
        }
    }

    /** Which of the m flash-sort classes a value falls in, by linear interpolation over [min, max]. */
    private static int flashClass(int value, int min, int max, int m) {
        if (m == 1) return 0;
        return (int) (((long) value - min) * (m - 1) / ((long) max - min));
    }

    /**
     * Return a new array with the elements sorted in ascending order
     * by the given algorithm. The input array is copied, never modified.
     */
    public static <T extends Comparable<T>> T[] sortedCopy(T[] array, Algorithm algorithm) {
        Objects.requireNonNull(array, "array must not be null");
        T[] copy = array.clone();
        sort(copy, algorithm);
        return copy;
    }

    /** Return a new array with the elements sorted in ascending order (merge sort). */
    public static <T extends Comparable<T>> T[] sortedCopy(T[] array) {
        return sortedCopy(array, Algorithm.MERGE);
    }

    /** True if the array is sorted in ascending order. O(n). */
    public static <T extends Comparable<T>> boolean isSorted(T[] array) {
        Objects.requireNonNull(array, "array must not be null");
        for (int i = 1; i < array.length; i++) {
            if (array[i - 1].compareTo(array[i]) > 0) return false;
        }
        return true;
    }

    /** True if the array is sorted in descending order. O(n). */
    public static <T extends Comparable<T>> boolean isSortedDescending(T[] array) {
        Objects.requireNonNull(array, "array must not be null");
        for (int i = 1; i < array.length; i++) {
            if (array[i - 1].compareTo(array[i]) < 0) return false;
        }
        return true;
    }

    /**
     * Return a shuffled copy of the array (Fisher-Yates, seeded so the
     * same seed always gives the same shuffle -- handy for repeatable
     * benchmarks). The input array is untouched.
     */
    public static <T> T[] shuffledCopy(T[] array, long seed) {
        Objects.requireNonNull(array, "array must not be null");
        T[] copy = array.clone();
        Random random = new Random(seed);
        for (int i = copy.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            T tmp = copy[i];
            copy[i] = copy[j];
            copy[j] = tmp;
        }
        return copy;
    }

    /**
     * Sort a copy of the array with the given algorithm and time it.
     * The input array is untouched; the returned {@link Timing} carries
     * the elapsed time and the comparison / swap counts of that run.
     */
    public static <T extends Comparable<T>> Timing benchmark(Algorithm algorithm, T[] array) {
        Objects.requireNonNull(array, "array must not be null");
        T[] copy = array.clone();
        long start = System.nanoTime();
        sort(copy, algorithm);
        long nanos = System.nanoTime() - start;
        return new Timing(algorithm, nanos, comparisons, swaps);
    }

    /** Comparisons made by the most recent sort() / benchmark() call. */
    public static long lastComparisons() { return comparisons; }

    /** Swaps (or element moves, see class javadoc) made by the most recent sort() / benchmark() call. */
    public static long lastSwaps() { return swaps; }

    // -- internals -------------------------------------------------------

    private static <T> void swap(T[] a, int i, int j) {
        if (i == j) return;
        swaps++;
        T tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }

    private static <T extends Comparable<T>> void checkElements(T[] array) {
        for (T element : array) {
            Objects.requireNonNull(element, "array elements must not be null");
        }
    }
}
