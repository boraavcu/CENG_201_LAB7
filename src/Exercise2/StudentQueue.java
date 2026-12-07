package Exercise2;

public class StudentQueue {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    public boolean isEmpty() {
        return front == null;
    }

    // Adds a student to the back of the waiting queue
    public void enqueue(Student s) {
        Node newNode = new Node(s);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Removes and returns the student at the front of the queue
    public Student dequeue() {
        if (isEmpty()) {
            return null;
        }

        Student removedStudent = front.data;
        front = front.next;

        // Avoid keeping a stale rear reference when the queue becomes empty
        if (front == null) {
            rear = null;
        }

        return removedStudent;
    }

    public void display() {
        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}