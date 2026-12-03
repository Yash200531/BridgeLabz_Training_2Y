public class Basic02_CircularQueueImplementation {
    
    static class CircularQueue {
        private int[] data;
        private int head, tail, size, capacity;
        
        public CircularQueue(int k) {
            capacity = k;
            data = new int[k];
            head = 0;
            tail = 0;
            size = 0;
        }
        
        public boolean enqueue(int value) {
            if (isFull()) return false;
            data[tail] = value;
            tail = (tail + 1) % capacity;
            size++;
            return true;
        }
        
        public boolean dequeue() {
            if (isEmpty()) return false;
            head = (head + 1) % capacity;
            size--;
            return true;
        }
        
        public int front() {
            return isEmpty() ? -1 : data[head];
        }
        
        public int rear() {
            return isEmpty() ? -1 : data[(tail - 1 + capacity) % capacity];
        }
        
        public boolean isEmpty() {
            return size == 0;
        }
        
        public boolean isFull() {
            return size == capacity;
        }
        
        public void display() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return;
            }
            System.out.print("Queue: ");
            for (int i = 0; i < size; i++) {
                System.out.print(data[(head + i) % capacity] + " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        CircularQueue cq = new CircularQueue(5);
        
        cq.enqueue(10);
        cq.enqueue(20);
        cq.enqueue(30);
        cq.display();
        
        System.out.println("Front: " + cq.front());
        System.out.println("Rear: " + cq.rear());
        
        cq.dequeue();
        cq.enqueue(40);
        cq.enqueue(50);
        cq.display();
        
        cq.enqueue(60);
        cq.display();
        
        System.out.println("Is full? " + cq.isFull());
        System.out.println("Try enqueue 70: " + cq.enqueue(70));
    }
}
