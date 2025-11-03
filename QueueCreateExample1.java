import java.util.*;

public class QueueCreateExample1 {
    public static void main(String args[]) {
        Queue<String> queue = new PriorityQueue<>();

        queue.add("one");
        queue.add("two");
        queue.add("three");
        queue.add("four");

        System.out.println(queue);

        queue.remove("three");
        System.out.println(queue);

        System.out.println("Queue size: " + queue.size());
        System.out.println("Front element: " + queue.peek());
    }
}
