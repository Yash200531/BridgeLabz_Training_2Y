# Queue - Comprehensive Notes & Techniques

## 1. Core Concepts
- **FIFO (First-In, First-Out):** The first element added is the first one removed.
- Core operations: `enqueue` (add to rear), `dequeue` (remove from front), `peek`/`front`, `isEmpty`, `size` — all **O(1)**.
- In Java, use `LinkedList<>`, `ArrayDeque<>`, or `Queue<>` interface implementations.

## 2. Types of Queues

### Linear Queue (Standard Queue)
- Simple FIFO structure with front and rear pointers.
- **Problem:** In array-based implementation, dequeuing from the front leaves unused space at the beginning, requiring periodic shifting or wasted memory.

### Circular Queue
- Uses modulo arithmetic to wrap indices: `(index + 1) % capacity`.
- **Benefit:** Reuses freed space at the front, maximizing array utilization without shifting.
- **Implementation:** Track `head`, `tail`, `size`, and `capacity`. Use `(tail - 1 + capacity) % capacity` for rear.

### Double-Ended Queue (Deque)
- Allows insertion/deletion at **both** front and rear.
- **Use Cases:** Sliding window maximum/minimum, palindrome checking, implementing stack/queue with a single data structure.
- In Java: `ArrayDeque<>` or `LinkedList<>`.

### Priority Queue
- Elements are dequeued in **priority order** (min-heap or max-heap), not FIFO order.
- **Use Cases:** Dijkstra's algorithm, Huffman coding, task scheduling, kth largest/smallest element problems.
- In Java: `PriorityQueue<>` (min-heap by default, use custom `Comparator` for max-heap).

## 3. Essential Techniques

### Basic Queue Operations
- **Enqueue:** Add element to rear — O(1).
- **Dequeue:** Remove element from front — O(1).
- **Peek/Front:** Return front element without removal — O(1).
- **isEmpty / Size:** Check if queue is empty or get current size — O(1).

### Circular Buffer Pattern
- Fixed-size array with wrap-around using modulo.
- Used in producer-consumer scenarios, streaming data buffers, and resource pools.

### Queue with Two Stacks
- Implement queue using two stacks (inbox/outbox pattern).
- **Amortized O(1)** for all operations: elements move from inbox to outbox at most once.

### Sliding Window with Deque
- Maintain a deque of indices in increasing/decreasing order to track min/max in a sliding window.
- **Example:** Maximum of all subarrays of size k — O(n) using monotonic deque.

### Level-Order Traversal (BFS)
- Use queue to visit tree/graph nodes level by level.
- **Pattern:** Enqueue root, then repeatedly dequeue, process, and enqueue children.

### Interleaving / Reordering Problems
- Use queue to simulate processes like task scheduling, printer queues, or round-robin allocation.

## 4. Common Pitfalls
- Calling `poll()` / `remove()` / `peek()` on an empty queue without checking `isEmpty()` → `NoSuchElementException` or `null`.
- In circular queue, confusing full vs empty state: use a `size` counter or leave one slot empty.
- Forgetting to use modulo arithmetic in circular queue index updates → array index out of bounds.
- Using `LinkedList` as a stack (instead of `ArrayDeque`) → slower due to linked overhead.

## 5. Complexity Summary

| Operation | Linear Queue | Circular Queue | Deque | Priority Queue |
|---|---|---|---|---|
| Enqueue | O(1) | O(1) | O(1) front/rear | O(log n) |
| Dequeue | O(1) | O(1) | O(1) front/rear | O(log n) |
| Peek | O(1) | O(1) | O(1) front/rear | O(1) |
| Space | O(n) | O(capacity) | O(n) | O(n) |

## 6. Real-World Applications
- **Operating Systems:** Process scheduling (round-robin), print spoolers, keyboard buffers.
- **Networking:** Packet buffering, message queues (AMQP, Kafka).
- **Gaming:** Event queues, turn-based mechanics.
- **Web Servers:** Request queues, rate limiting with token bucket.
- **Data Structures:** BFS in graphs/trees, sliding window algorithms, LRU cache (queue + hashmap).
