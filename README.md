# Data Structures from Scratch · Java

Core data structures written by hand in Java, with no `java.util` collections, so I understand how they work underneath. Each file has a `main` method that demonstrates its operations.

## Implemented

| Structure | File | Operations |
| :--- | :--- | :--- |
| Singly linked list | [`src/Linkedlist_implement.java`](src/Linkedlist_implement.java) | insert at front / end, search, delete, display, **reverse in place** |
| Doubly linked list | [`src/DoublyLinkedList.java`](src/DoublyLinkedList.java) | insert at front / end, delete, display forward and **backward** |
| Binary search tree | [`src/trees/BinaryTree.java`](src/trees/BinaryTree.java) | insert, search, find minimum, **delete (0, 1 or 2 children)**, in-order / pre-order / post-order traversal |

## Complexity

| Operation | Linked list | BST (average) | BST (worst, skewed) |
| :--- | :--- | :--- | :--- |
| Insert at front | O(1) | - | - |
| Insert at end | O(n) | O(log n) | O(n) |
| Search | O(n) | O(log n) | O(n) |
| Delete | O(n) | O(log n) | O(n) |

## Run

```bash
javac src/DoublyLinkedList.java && java -cp src DoublyLinkedList
javac src/Linkedlist_implement.java && java -cp src Linkedlist_implement
javac -d out src/trees/BinaryTree.java && java -cp out trees.BinaryTree
```

## Related

- [neetcode-submissions](https://github.com/Neerad079/neetcode-submissions): problem solutions using these ideas
- [java-dsa-practice](https://github.com/Neerad079/java-dsa-practice): Java Collections practice
