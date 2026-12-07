package Exercise2;

public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        // Initial students start with grade 0 before grading
        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);

        // Keep all records in the doubly linked list
        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);

        // Add everyone to the grading queue in submission order
        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);

        waitingQueue.display();

        // Grade the first three students in FIFO order
        System.out.println("\n--- Grading Assignments ---");
        int[] newGrades = {80, 95, 65};

        for (int grade : newGrades) {
            Student gradedStudent = waitingQueue.dequeue();
            if (gradedStudent != null) {
                studentList.updateGrade(gradedStudent.studentId, grade);
                System.out.println(gradedStudent.name + " graded: " + gradedStudent.grade);
            }
        }

        // Show students still waiting to be graded
        waitingQueue.display();

        // Look up a specific student by ID
        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        // Remove Can from the record list
        System.out.println("\n--- Delete Student ---");
        boolean deleted = studentList.delete(24444005);
        if (deleted) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student 24444005 could not be found.");
        }

        studentList.displayForward();

        // Sort records by grade in ascending order
        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();

        System.out.println("\n--- Insertion Sort Result ---");
        studentList.insertionSort();
        studentList.displayForward();
    }
}