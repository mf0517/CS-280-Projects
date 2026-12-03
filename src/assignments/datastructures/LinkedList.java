package assignments.datastructures;

import java.util.Iterator;
import adt.List;
import adt.Stack;

/// An extensible list backed by a chain of nodes.
/// 
/// The idea here is to wrap each datum in a larger structure, a *node*,
/// which also contains a pointer to the node containing the *next* element in the list.
/// This structure permits efficient insertion and deletion,
/// in the sense that it only requires rearranging pointers nearby where the change takes place.
/// 
/// However, this structure foregoes *random access*, i.e. easy access to arbitrary locations in the list.
/// In order to make any changes to a location in the middle of the list,
/// one must first traverse through the chain of nodes from the beginning of the list.
/// 
/// @param <T> the type of each element
public class LinkedList<T> implements List<T>, Iterable<T>, Stack<T> {
    private Node head;
    private int size;

    /**
     * Creating an iterator method
     */
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node cursor = head;

            public boolean hasNext() {
                return cursor != null;
            }

            public T next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                T temp = cursor.data;
                cursor = cursor.link;
                return temp;
            }
        };
    }

    /**
     * Initialize an empty linked list.
     */
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Compute the number of items in this list.
     * @return the number of items
     */
    public int length() {
        return size;
    }
    
    /**
     * Fetch an item from the list.
     * @param index the location of the item - a nonnegative integer less than the length of the list
     * @return the value stored at the given location
     */
    public T at(int index) {
        assert 0 <= index && index < this.size;
        Node cursor = head;
        for (int i = 0; i < index; i++) {
            cursor = cursor.link;
        }
        return cursor.data;
    }
    
    /**
     * Change an item in the list.
     * @param index the location of the item - a nonnegative integer less than the length of the list
     * @param value the new value to assign at the given location
     */
    public void set(int index, T value) {
        assert 0 <= index && index < this.size;
        Node cursor = head;
        for (int i = 0; i < index; i++) {
            cursor = cursor.link;
        }
        cursor.data = value;
    }
    
    /**
     * Check if the list contains a given value.
     * @param value the value to look for
     * @return true iff the collection contains value
     */
    public boolean contains(T value) {
        Node cursor = head;
        while (cursor != null) {
            if (cursor.data == value || (value != null && value.equals(cursor.data))) {
                return true;
            }
            cursor = cursor.link; // Advances the cursor to avoid an infinite loop
        }
        return false;
    }
    
    /**
     * Insert an item into the list.
     * @param index the location of where to put the item - a nonnegative integer less than or equal to the length of the list
     * @param value the new value to put at the given location
     */
    public void insert(int index, T value) {
        assert 0 <= index && index <= this.size;
        if (index == 0) {
            head = new Node(value, head);
        } else {
            Node cursor = head;
            for (int i = 0; i < index - 1; i++) {
                cursor = cursor.link;
            }
            Node add = new Node(value, cursor.link);
            cursor.link = add;
        }
        this.size++;
    }
    
    /**
     * Remove an item from the list.
     * @param index the location to delete from - a nonnegative integer less than the length of the list
     * @return the value which was removed
     */
    public T delete(int index) {
        assert 0 <= index && index < this.size;
        T deleted;
        Node cursor = head;
        if (index == 0) {
            deleted = head.data;
            head = head.link;
        } else {
            for (int i = 0; i < index - 1; i++) {
                cursor = cursor.link;
            }
            Node target = cursor.link;
            deleted = target.data;
            cursor.link = target.link;
        }
        this.size--;
        return deleted;
    }

    /**
     * Implementing Stack
     * 
     */
    /**
     * Check if the stack is empty.
     * @return true iff the stack has no more items
     * 
     */
    public boolean isEmpty()
    {
        if(head == null)
        {
            return true;
        }
        return false;
    }
    /**
     * Report the next item to be removed from the stack. Pre-condition: the stack is not empty.
     * @return the next value to be popped
     * 
     */
    public T peek()
    {
        if(isEmpty())
        {
            return null;
        }
        return head.data;
    }
    /**
     * 
     * Remove an item from the stack. Pre-condition: the stack is not empty.
     * @return the last item to be added to the stack
     */
    public T pop()
    {
        if(isEmpty())
        {
            return null;
        }

        T cursor = head.data;
        head = head.link;

        this.size--;

        return cursor;
    }
    /**
     * 
     * 
     * @param value the value to add
     * Add an item to the stack.     */
    public void push(T value)
    {
        head = new Node(value, head);
        this.size++;
    }


    /**
     * An encapsulation of a value with a pointer, allowing us to chain to another value.
     */
    private class Node {
        T data;
        Node link;

        /**
         * Initialize a node with no children.
         * @param data the data value
         * @param link the next node in the chain
         */
        Node(T data, Node link) {
            this.data = data;
            this.link = link;
        }
    }

    /**
     * Run validation tests.
     * @param args command-line args
     */
    public static void main(String[] args) {
        List.validate(new LinkedList<>());
        Stack.validate(new LinkedList<>());
        //Test iterator.
        LinkedList<Integer> list = new LinkedList<>();
        for(int i = 0; i < 5; i++)
        {
            Iterator<Integer> iter = list.iterator();
            for(int j = 5; j > 0; j--)
            {
                assert !iter.hasNext();
            }
        }
        System.out.println("LinkedList passes all tests.");
    }
}