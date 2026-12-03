package assignments.datastructures;
import adt.PriorityQueue;

public class PriorityDequeuer<T extends Comparable<T>> implements PriorityQueue<T> {
    private Vector<T> items;
 
    public PriorityDequeuer() {
        this.items = new Vector<>();
    }
 /** 
  * Remove an item from the queue. Pre-condition: the queue is not empty.
  * @return the smallest item left in the queue
  */
    public T dequeue() {
        if (this.items.isEmpty()) {
            return null;
        }
        return this.items.delete(this.items.length() - 1);
    }
    /**
     * Add an item to the queue.
     * @param value - the value to add
     * 
     */
    public void enqueue(T value) {
        // Walk toward the front past every item that is <= value,
        // then insert at that spot. Vector grows on its own.
        int spot = this.items.length();
        while (spot > 0 && this.items.at(spot - 1).compareTo(value) <= 0) {
            spot--;
        }
        this.items.insert(spot, value);
    }
    /**
     * Check if the queue is empty.
     * @return true iff the queue has no more items
     */
    public boolean isEmpty() {
        return this.items.isEmpty();
    }
 /**
  * Report the next item to be removed from the queue. Pre-condition: the queue is not empty.
  * @return the next value to be dequeued
  */
    public T peek() {
        if (this.items.isEmpty()) {
            return null;
        }
        return this.items.at(this.items.length() - 1);
    }
 
    public static void main(String[] args) {
        PriorityQueue.validate(new PriorityDequeuer<>());
        System.out.println("Priority Dequeuer passes all tests");
    }
}