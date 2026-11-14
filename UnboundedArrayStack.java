
import java.util.NoSuchElementException;

public class UnboundedArrayStack<E> {

    private Object[] array = new Object[2];
    private int size = 0;

    public void push(E element) {
        if (size == array.length) {
            resize(array.length * 2);
        }

        array[size] = element;
        size++;
    }

    @SuppressWarnings("unchecked")
    public E pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }

        E element = (E) array[size - 1];
        array[size - 1] = null;
        size--;

        if (array.length > 2 && size <= array.length / 4) {
            resize(array.length / 2);
        }

        return element;
    }

    private void resize(int capacity) {
        Object[] newArray = new Object[capacity];
        int i = 0;

        while (i < size) {
            newArray[i] = array[i];
            i++;
        }

        array = newArray;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return array.length;
    }

    public static void main(String[] args) {
        UnboundedArrayStack<Integer> stack =
                new UnboundedArrayStack<>();

        System.out.println("Initial capacity: " + stack.capacity());

        stack.push(10);
        stack.push(20);
        System.out.println("After 2 pushes: " + stack.capacity());

        stack.push(30);
        System.out.println("After 3 pushes: " + stack.capacity());

        stack.pop();
        stack.pop();
        System.out.println("After 2 pops: " + stack.capacity());

        stack.pop();
        System.out.println("Final size: " + stack.size());
        System.out.println("Final capacity: " + stack.capacity());
    }
}
