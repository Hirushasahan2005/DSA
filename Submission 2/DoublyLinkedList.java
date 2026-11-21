public class DoublyLinkedList {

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
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        size++;
    }

    // Insert at end
    public void insertEnd(int data) {
        Node newNode = new Node(data);

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        size++;
    }

    


    public void insertBefore(int data, int value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.data == value) {
            insertBeginning(data);
            return;
        }

        Node current = head;

        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Value not found");
            return;
        }

        Node newNode = new Node(data);

        newNode.next = current;
        newNode.prev = current.prev;

        current.prev.next = newNode;
        current.prev = newNode;

        size++;
    }

    // Insert after a specific value
    public void insertAfter(int data, int value) {
        Node current = head;

        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Value not found");
            return;
        }

        if (current == tail) {
            insertEnd(data);
            return;
        }

        Node newNode = new Node(data);

        newNode.prev = current;
        newNode.next = current.next;

        current.next.prev = newNode;
        current.next = newNode;

        size++;
    }

    // Delete a value
    public void delete(int data) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        while (current != null && current.data != data) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Value not found");
            return;
        }

        if (current == head) {
            head = head.next;
        } else {
            current.prev.next = current.next;
        }

        if (current == tail) {
            tail = tail.prev;
        } else {
            current.next.prev = current.prev;
        }

        if (head != null) {
            head.prev = null;
        }

        if (tail != null) {
            tail.next = null;
        }

        size--;
    }



    // Search
    public boolean search(int data) {
        Node current = head;

        while (current != null) {
            if (current.data == data) {
                return true;
            }

            current = current.next;
        }

        return false;
    }



    public void displayForward() {
        Node current = head;

        System.out.print("Forward: ");

        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }

        System.out.println("null");
    }

    // Display backward
    public void displayBackward() {
        Node current = tail;

        System.out.print("Backward: ");

        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }

        System.out.println("null");
    }

    public int size() {
        return size;
    }

   
    public boolean isEmpty() {
        return head == null;
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        list.insertBeginning(20);
        list.insertBeginning(10);
        list.insertEnd(50);
        list.insertBefore(30, 50);
        list.insertAfter(40, 30);

        list.displayForward();
        list.displayBackward();

        System.out.println("Search 40: " + list.search(40));

        list.delete(30);

        list.displayForward();
        list.displayBackward();

        System.out.println("Size: " + list.size());
    }
    
}