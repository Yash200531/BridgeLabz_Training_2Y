import java.util.*;
class MyQueue {
    private Deque<Integer> inbox;
    private Deque<Integer> outbox;

    public MyQueue() {
        inbox  = new ArrayDeque<>();
        outbox = new ArrayDeque<>();
    }

    public void push(int x) {
        inbox.push(x);
    }

    public int pop() {
        transfer();
        return outbox.pop();
    }

    public int peek() {
        transfer();
        return outbox.peek();
    }

    public boolean empty() {
        return inbox.isEmpty() && outbox.isEmpty();
    }

    private void transfer() {
        if (outbox.isEmpty()) {
            while (!inbox.isEmpty()) outbox.push(inbox.pop());
        }
    }
}
