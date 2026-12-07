## Exercise 2 - Part D: Time Complexity Analysis

### Time Complexity Table

| Data Structure / Algorithm | Operation | Best Case | Worst Case |
| :--- | :--- | :---: | :---: |
| **Queue** | Enqueue (with `rear`) | $O(1)$ | $O(1)$ |
| **Queue** | Dequeue | $O(1)$ | $O(1)$ |
| **Doubly Linked List** | Insert at end (with `tail`) | $O(1)$ | $O(1)$ |
| **Doubly Linked List** | Search by ID | $O(1)$ | $O(n)$ |
| **Doubly Linked List** | Delete by ID | $O(1)$ | $O(n)$ |
| **Selection Sort** | Sorting | $O(n^2)$ | $O(n^2)$ |
| **Insertion Sort** | Sorting | $O(n)$ | $O(n^2)$ |

---

### Why do the sorting algorithms have different complexities?

* **Selection Sort:** **$O(n^2)$** in all cases.  
  Even if the list is already sorted, Selection Sort has no way of knowing this. In every pass, it must still scan the entire unsorted portion of the list to find the minimum element, always performing $\frac{n(n-1)}{2}$ comparisons.

* **Insertion Sort:** Best case: **$O(n)$** (Worst case: **$O(n^2)$**).  
  Insertion Sort is adaptive. When the list is already sorted (best case), each element is compared only once with its immediate predecessor, and the inner shifting loop does not execute. This results in linear time $O(n)$. In the worst case (reverse-sorted list), every element must be shifted all the way to the beginning, resulting in $O(n^2)$.