

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.NoSuchElementException;

public class QueueStackPushFriendly<E> {

    private final Queue<E> queue = new ArrayDeque<>();

    public void push(E element) {
        queue.add(element);
    }

    public E pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }

        int count = queue.size() - 1;

        while (count > 0) {
            queue.add(queue.remove());
            count--;
        }

        return queue.remove();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    public static void main(String[] args) {
        QueueStackPushFriendly<Integer> stack =
                new QueueStackPushFriendly<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Size: " + stack.size());
    }
}


