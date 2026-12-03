import java.util.*;

public class Basic04_PriorityQueueBasics {
    public static void main(String[] args) {
        System.out.println("=== Min-Heap Priority Queue (default) ===");
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        minHeap.offer(30);
        minHeap.offer(10);
        minHeap.offer(20);
        minHeap.offer(5);
        
        System.out.println("Elements inserted: 30, 10, 20, 5");
        System.out.print("Dequeue order: ");
        while (!minHeap.isEmpty()) {
            System.out.print(minHeap.poll() + " ");
        }
        System.out.println();
        
        System.out.println("\n=== Max-Heap Priority Queue (custom comparator) ===");
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        
        maxHeap.offer(30);
        maxHeap.offer(10);
        maxHeap.offer(20);
        maxHeap.offer(5);
        
        System.out.println("Elements inserted: 30, 10, 20, 5");
        System.out.print("Dequeue order: ");
        while (!maxHeap.isEmpty()) {
            System.out.print(maxHeap.poll() + " ");
        }
        System.out.println();
        
        System.out.println("\n=== Priority Queue with Custom Objects ===");
        PriorityQueue<Task> taskQueue = new PriorityQueue<>((a, b) -> a.priority - b.priority);
        
        taskQueue.offer(new Task("Low priority task", 3));
        taskQueue.offer(new Task("High priority task", 1));
        taskQueue.offer(new Task("Medium priority task", 2));
        
        System.out.println("Processing tasks by priority:");
        while (!taskQueue.isEmpty()) {
            Task t = taskQueue.poll();
            System.out.println("  Priority " + t.priority + ": " + t.name);
        }
    }
    
    static class Task {
        String name;
        int priority;
        Task(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }
    }
}
