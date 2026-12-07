package Exercise2;

public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    // Appends a student node to the end of the list
    public void insertEnd(Student student) {
        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Linear search through the list by student ID
    public Student search(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);

        if (student != null) {
            student.grade = newGrade;
            return true;
        }

        return false;
    }

    // Finds the matching node and updates neighboring links before removing it
    public boolean delete(int studentId) {
        Node current = head;

        while (current != null && current.data.studentId != studentId) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        // Handle head deletion vs. middle/tail deletion
        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        // Handle tail deletion vs. head/middle deletion
        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }

    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void displayBackward() {
        Node current = tail;

        System.out.println("\nStudent Records (Backward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.prev;
        }
    }

    // Sorts by grade (ascending) by swapping Student objects instead of relinking nodes
    public void selectionSort() {
        for (Node current = head; current != null; current = current.next) {
            Node minNode = current;

            for (Node runner = current.next; runner != null; runner = runner.next) {
                if (runner.data.grade < minNode.data.grade) {
                    minNode = runner;
                }
            }

            if (minNode != current) {
                Student temp = current.data;
                current.data = minNode.data;
                minNode.data = temp;
            }
        }
    }

    // Sorts by grade (ascending) by shifting larger grades to the right
    public void insertionSort() {
        if (head == null || head.next == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Student key = current.data;
            Node prevNode = current.prev;

            // Shift elements with higher grades one node forward
            while (prevNode != null && prevNode.data.grade > key.grade) {
                prevNode.next.data = prevNode.data;
                prevNode = prevNode.prev;
            }

            // Place the key into its sorted spot
            if (prevNode == null) {
                head.data = key;
            } else {
                prevNode.next.data = key;
            }

            current = current.next;
        }
    }
}