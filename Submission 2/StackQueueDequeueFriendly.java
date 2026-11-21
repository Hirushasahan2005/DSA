import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class StackQueueDequeueFriendly<E> {

    private final Deque<E> stack1 = new ArrayDeque<>();
    private final Deque<E> stack2 = new ArrayDeque<>();


    public void enqueue(E element) {
        stack1.push(element);

        while (!stack2.isEmpty()) {
            stack1.push(stack2.pop());
        }

        while (!stack1.isEmpty()) {
            stack2.push(stack1.pop());
        }
    }

    // Dequeue an element
    public E dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        return stack2.pop();
    }

  

    public E peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        return stack2.peek();
    }

    // Check whether the queue is empty
    public boolean isEmpty() {
        return stack2.isEmpty();
    }



    // Get the queue size
    public int size() {
        return stack2.size();
    }

    public static void main(String args []) {
        StackQueueDequeueFriendly <Integer> queue =
                new StackQueueDequeueFriendly<>();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Front: " + queue.peek());
        System.out.println("Size: " + queue.size());
    }


    
}