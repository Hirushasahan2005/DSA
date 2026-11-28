public class CircularDoublyLinkedList {

    class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    // Insert at beginning
    public void insertBeginning(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            head.next = head;
            head.prev = head;
        } else {
            newNode.next = head;
            newNode.prev = tail;

            head.prev = newNode;
            tail.next = newNode;

            head = newNode;
        }

        size++;
    }

    // Insert at end
    public void insertEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            insertBeginning(data);
            return;
        }

        newNode.prev = tail;
        newNode.next = head;

        tail.next = newNode;
        head.prev = newNode;

        tail = newNode;
        size++;
    }

    // Insert after a specific value
    public void insertAfter(int data, int value) {
        Node current = head;

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        do {
            if (current.data == value) {
                if (current == tail) {
                    insertEnd(data);
                    return;
                }

                Node newNode = new Node(data);

                newNode.next = current.next;
                newNode.prev = current;

                current.next.prev = newNode;
                current.next = newNode;

                size++;
                return;
            }

            current = current.next;

        } while (current != head);

        System.out.println("Value not found");
    }

    // Delete a value
    public void delete(int data) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {
            if (current.data == data) {

                if (head == tail) {
                    head = tail = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;

                    if (current == head) {
                        head = current.next;
                    }

                    if (current == tail) {
                        tail = current.prev;
                    }
                }

                size--;
                return;
            }

            current = current.next;

        } while (current != head);

        System.out.println("Value not found");
    }

    // Search
    public boolean search(int data) {
        if (head == null) {
            return false;
        }

        Node current = head;

        do {
            if (current.data == data) {
                return true;
            }

            current = current.next;

        } while (current != head);

        return false;
    }

    // Display forward
    public void displayForward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        System.out.print("Forward: ");

        do {
            System.out.print(current.data + " <-> ");
            current = current.next;
        } while (current != head);

        System.out.println("(back to head)");
    }

    // Display backward
    public void displayBackward() {
        if (tail == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = tail;

        System.out.print("Backward: ");

        do {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        } while (current != tail);

        System.out.println("(back to tail)");
    }

    // Get size
    public int size() {
        return size;
    }

    // Check empty
    public boolean isEmpty() {
        return head == null;
    }

    public static void main(String[] args) {
        CircularDoublyLinkedList list =
                new CircularDoublyLinkedList();

        list.insertBeginning(20);
        list.insertBeginning(10);
        list.insertEnd(40);
        list.insertAfter(30, 20);

        list.displayForward();
        list.displayBackward();

        System.out.println("Search 30: " + list.search(30));

        list.delete(20);

        list.displayForward();
        list.displayBackward();

        System.out.println("Size: " + list.size());
    }
}