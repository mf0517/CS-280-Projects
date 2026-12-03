package assignments.datastructures;
import adt.PriorityQueue;


public class PriorityEnqueuer<T extends Comparable<T>> implements PriorityQueue<T> {
    private Vector<T> vector;

    public PriorityEnqueuer()
    {
        this.vector = new Vector<>();

    }
    /**
     * Remove an item from the queue. Pre-condition: the queue is not empty.
     * @return the smallest item left in the queue
     */
    public T dequeue()
    {
        int smallest = 0;

        for(int i = 1; i < vector.length(); i++)
        {
            if(vector.at(i).compareTo(vector.at(smallest)) < 0)
            {
                smallest = i;
            }
        }
        return vector.delete(smallest);


    }
    /**
     * Add an item to the queue
     * @param value - the value to add
     */
    public void enqueue(T value)
    {
        vector.push(value);
    }
    /**
     * Check if the queue is empty.
     * @return true iff the queue has no more items
     */
    public boolean isEmpty()
    {
        return vector.isEmpty();
    }
    /**
     * Report the next item to be removed from the queue. Pre-condition: the queue is not empty.
     * @return the next value to be dequeued
     */
    public T peek()
    {
       int index = 0;
       //Find the index with the smallest value
       for(int i = 1; i < vector.length(); i++)
       {
        if(vector.at(i).compareTo(vector.at(index)) < 0)
        {
            index = i;
        }
       }
       return vector.at(index);
    }

    /**
     * Run validation tests
     * @param args - command-line args
     */
    public static void main(String[] args) {
        PriorityQueue.validate(new PriorityEnqueuer<>());
        System.out.println("Priority Enqueue passes all tests");
    }
    
}
