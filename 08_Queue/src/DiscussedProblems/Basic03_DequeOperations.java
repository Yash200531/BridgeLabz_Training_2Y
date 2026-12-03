import java.util.*;

public class Basic03_DequeOperations {
    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();
        
        System.out.println("=== Double-Ended Queue (Deque) Operations ===");
        
        deque.offerLast(10);
        deque.offerLast(20);
        System.out.println("After adding 10, 20 at rear: " + deque);
        
        deque.offerFirst(5);
        System.out.println("After adding 5 at front: " + deque);
        
        System.out.println("Front element: " + deque.peekFirst());
        System.out.println("Rear element: " + deque.peekLast());
        
        System.out.println("Remove from front: " + deque.pollFirst());
        System.out.println("Remove from rear: " + deque.pollLast());
        System.out.println("After removals: " + deque);
        
        System.out.println("\n=== Using Deque as Stack ===");
        deque.push(100);
        deque.push(200);
        System.out.println("After push 100, 200: " + deque);
        System.out.println("Pop: " + deque.pop());
        System.out.println("After pop: " + deque);
    }
}
