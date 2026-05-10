class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    // Insert at end
    void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Delete by value
    void deleteByValue(int data) {
        if (head == null) {
            return;
        }

        // If head node contains data
        if (head.data == data) {
            head = head.next;
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.data != data) {
            temp = temp.next;
        }

        // If value found
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    // Reverse linked list
    void reverse() {
        Node prev = null;
        Node current = head;
        Node next;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        head = prev;
    }

    // Print list
    void printList() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }
}

public class LinkedListPrblm {
    public static void main(String[] args) {

        LinkedList list = new LinkedList();

        // Insert elements
        list.insertAtEnd(1);
        list.insertAtEnd(2);
        list.insertAtEnd(3);
        list.insertAtEnd(4);
        list.insertAtEnd(5);

        System.out.print("After insert: ");
        list.printList();

        // Delete 3
        list.deleteByValue(3);

        System.out.print("After delete 3: ");
        list.printList();

        // Reverse list
        list.reverse();

        System.out.print("After reverse: ");
        list.printList();
    }
}