import java.util.*;

public class Basic01_QueueBasicOperations {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        
        System.out.println("=== Basic Queue Operations ===");
        
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        System.out.println("After enqueue 10, 20, 30: " + queue);
        
        System.out.println("Front element (peek): " + queue.peek());
        System.out.println("Queue size: " + queue.size());
        
        System.out.println("Dequeue: " + queue.poll());
        System.out.println("After dequeue: " + queue);
        
        System.out.println("Is empty? " + queue.isEmpty());
        
        queue.poll();
        queue.poll();
        System.out.println("After dequeuing all: " + queue);
        System.out.println("Is empty now? " + queue.isEmpty());
    }
}
