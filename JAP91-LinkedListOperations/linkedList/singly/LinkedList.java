package singly;

public class LinkedList {

    Node head = null;

    // Insert at beginning
    public void insertAtBeginning(int item) {
        Node newNode = new Node(item);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head; // Fixed: head.next ki jagah head hoga
        head = newNode;
    }

    // Insert at last
    public void insertAtLast(int item) {
        Node newNode = new Node(item);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next; // Fixed: spelling 'teemp' se 'temp' ki
        }
        temp.next = newNode;
    }

    // Insert at specific position
    public void insertAtPosition(int item, int position) {
        if (position < 0) {
            System.out.println("Invalid Position");
            return;
        }

        Node newNode = new Node(item);

        // Position 0 par insert karne ke liye
        if (position == 0) {
            newNode.next = head;
            head = newNode;
            return; // Fixed: return lagana zaroori hai
        }

        // Specific position se ek step pehle tak jaane ke liye
        Node temp = head;
        int index = 0;
        while (temp != null && index < position - 1) {
            temp = temp.next;
            index++;
        }

        if (temp == null) {
            System.out.println("Position out of bounds");
            return;
        }

        // Insert
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Print LinkedList
    public void printData() {
        if (head == null) {
            System.out.println("List is empty!");
            return; // Fixed: return bahar nikala
        }
        Node temp = head; // Fixed: extra 'c' hataya
        while (temp != null) { // Fixed: '==' ko '!=' kiya
            System.out.print(temp.data + " => ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

