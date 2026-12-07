# Lab 7: Recursive Algorithms and Sorting Algorithms

---

## Exercise 1 - Questions

### 1. What would happen if we placed `queue2.enqueue(value)` before the recursive call?
If `queue2.enqueue(value)` were placed **before** the recursive call, the queue would **not be reversed**. Instead, the elements would be copied into `queue2` in their original order (`10 -> 20 -> 30 -> 40 -> 50`).

**Reason:** Reversing relies on the **LIFO (Last-In, First-Out)** behavior of the recursion call stack. Placing `enqueue()` *after* the recursive call ensures that elements are added to `queue2` while the recursion unwinds (from the last dequeued element to the first). Placing it *before* the recursive call immediately enqueues each element in the same FIFO order it was dequeued from `queue1`.

### 2. What is the time complexity?
The time complexity of the `reverseQueue` method is **$O(n)$**, where $n$ is the number of elements in `queue1`.

**Reason:** Each element is dequeued once ($O(1)$), processed by one recursive call, and enqueued once into `queue2` ($O(1)$). Since these constant-time operations are performed $n$ times, the total time complexity is linear: $O(n)$. *(Note: The auxiliary space complexity is also $O(n)$ due to the recursion call stack and the temporary queue.)*

---