import java.util.*;

public class Basic05_QueueUsingTwoStacks {
    
    static class QueueWith2Stacks {
        private Deque<Integer> inbox;
        private Deque<Integer> outbox;
        
        public QueueWith2Stacks() {
            inbox = new ArrayDeque<>();
            outbox = new ArrayDeque<>();
        }
        
        public void enqueue(int x) {
            inbox.push(x);
        }
        
        public int dequeue() {
            transfer();
            return outbox.pop();
        }
        
        public int front() {
            transfer();
            return outbox.peek();
        }
        
        public boolean isEmpty() {
            return inbox.isEmpty() && outbox.isEmpty();
        }
        
        private void transfer() {
            if (outbox.isEmpty()) {
                while (!inbox.isEmpty()) {
                    outbox.push(inbox.pop());
                }
            }
        }
    }
    
    public static void main(String[] args) {
        QueueWith2Stacks queue = new QueueWith2Stacks();
        
        System.out.println("=== Queue Using Two Stacks ===");
        
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        
        System.out.println("Front: " + queue.front());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Dequeue: " + queue.dequeue());
        
        queue.enqueue(40);
        System.out.println("Front after enqueue 40: " + queue.front());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Dequeue: " + queue.dequeue());
        
        System.out.println("Is empty? " + queue.isEmpty());
    }
}
