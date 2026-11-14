
import java.util.Stack;

public class StackQueueEnqueueFriendly {

    Stack<Integer> stack1 = new Stack<>();
    Stack<Integer> stack2 = new Stack<>();

 
    public void enqueue(int value) {
        stack1.push(value);
    }

   
    public int dequeue() {
        if (stack1.isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }

        while (!stack1.isEmpty()) {
            stack2.push(stack1.pop());
        }

        int value = stack2.pop();

        while (!stack2.isEmpty()) {
            stack1.push(stack2.pop());
        }

        return value;
    }

    public static void main(String[] args) {

        StackQueueEnqueueFriendly queue =
                new StackQueueEnqueueFriendly();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println("Size: " + queue.stack1.size());
    }
}
