package assignments.sorting;
 
import java.util.Vector;
 
public class MergeSort<T extends Comparable<T>> extends SortingAlgorithm<T> {
 
    /**
     * 
     * @param array the array to be sorted
     */
    public void sort(T[] array) {
        // If there are less than 2 elements it will just return
        if (array == null || array.length < 2) {
            return;
        }
 
        // Copy the array into a vector, sort it, then copy the result back.
        Vector<T> list = new Vector<>();
        for (T item : array) {
            list.add(item);
        }
 
        //Allocating
        Vector<T> temp = new Vector<>(list);

        mergeSort(list, temp, 0, list.size()-1);
 
        for (int i = 0; i < array.length; i++) {
            array[i] = list.get(i);
        }
    }
    
    /**
     * 
     * @param list the array
     * @param temp a temporary hold for the array
     * @param low the low index
     * @param high the high index
     */
    private void mergeSort(Vector<T> list, Vector<T> temp, int low, int high) {
        if (low >= high) {
            return;
        }
 
        // Finding the midpoint and splitting the vector into 2.
        int mid = (low + high) / 2;

        mergeSort(list, temp, low, mid);
        mergeSort(list, temp, mid + 1, high);
        merge(list, temp, low, mid, high);
    }
    /**
     * 
     * @param list the array to be merged back into one
     * @param temp the array that holds one half
     * @param low the low index
     * @param mid the mid point of the array
     * @param high the high index of the array
     */
    private void merge(Vector<T> list, Vector<T> temp, int low, int mid, int high) {
        for(int k = low; k <= high; k++)
        {
            temp.set(k, list.get(k));
        }
        int i = low;
        int j = mid + 1;
        int k = low;

        while( i <= mid && j <= high)
        {
            //Using compareTo for generic object comparison
            // <= keeps equal items in their original order
            if(temp.get(i).compareTo(temp.get(j)) <= 0)
            {
                list.set(k++, temp.get(i++));
            }
            else
            {
                list.set(k++, temp.get(j++));
            }
        }
        /**
         * copying over anything left over from the array.
         */
        while(i <= mid)
        {
            list.set(k++, temp.get(i++));
        }
    }
 
    public static void main(String[] args) {
        SortingAlgorithm.validate(new MergeSort<Integer>());
        System.out.println("Merge sort passes all tests");
    }
}