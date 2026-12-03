import assignments.algorithms.GraphRepresentations;
import assignments.datastructures.*;
import assignments.sorting.*;

public class Test {
    public static void main(String[] args) {
        if (!checkAssertions()) {
            System.err.println("""
            ERROR: Some tests rely on assertions. Please run java with the -ea option, e.g.

                java -cp lib/* -ea src/Test.java
            """);
            System.exit(1);
        }

        assert runTests(args);
        System.out.println("All tests have passed without error.");
        System.exit(0);
    }

    private static boolean checkAssertions() {
        try {
            assert false;
        } catch (AssertionError e) {
            return true;
        }
        return false;
    }

    private static boolean runTests(String[] args) {
        // Test sorting algorithms.
        BubbleSort.main(args);

        SelectionSort.main(args);

        InsertionSort.main(args);
        /* Call additional main routines here as you create new sorting algorithms. */
        
        // Test data structures.
        KeyValuePair.main(args);
        LinkedList.main(args);
        CircularLinkedList.main(args);
        BucketSort.main(args);
        HeapSort.main(args);
        QuickSort.main(args);
        MergeSort.main(args);
        TreeSort.main(args);
        /* Call additional main routines as you create new data strutures. */
        Vector.main(args);
        VectorSet.main(args);
        
        PriorityDequeuer.main(args);
        PriorityEnqueuer.main(args);
        MinHeap.main(args);
        HashSet.main(args);
        BinarySearchTree.main(args);
        TreeSet.main(args);

        return true;
    }
}
