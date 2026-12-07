package Exercise1;

public class ReverseQueueDemo {

    // Uses the call stack to hold elements until queue1 is empty,
    // then pushes them into queue2 on the way back up
    public static void reverseQueue(Queue queue1, Queue queue2) {
        if (queue1.isEmpty()) {
            return;
        }

        int value = queue1.dequeue();

        reverseQueue(queue1, queue2);

        // Adding after the recursive call puts the elements in reverse order
        queue2.enqueue(value);
    }

    public static void main(String[] args) {
        Queue queue1 = new Queue();
        Queue queue2 = new Queue();

        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);

        System.out.println("Original Queue:");
        queue1.display();

        reverseQueue(queue1, queue2);

        System.out.println("\nReversed Queue:");
        queue2.display();
    }
}