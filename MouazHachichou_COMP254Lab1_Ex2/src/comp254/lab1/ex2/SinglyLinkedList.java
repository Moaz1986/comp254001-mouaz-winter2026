package comp254.lab1.ex2;

public class SinglyLinkedList<E> {

    // -------- nested Node class --------
    public static class Node<E> {
        private E element;
        private Node<E> next;

        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }

        public E getElement() { return element; }
        public Node<E> getNext() { return next; }
        public void setNext(Node<E> n) { next = n; }
    }
    // -------- end of nested Node class --------

    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public SinglyLinkedList() { }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public Node<E> firstNode() { return head; }
    public Node<E> lastNode() { return tail; }

    public void addFirst(E e) {
        head = new Node<>(e, head);
        if (size == 0) tail = head;
        size++;
    }

    public void addLast(E e) {
        Node<E> newest = new Node<>(e, null);
        if (isEmpty()) {
            head = newest;
        } else {
            tail.setNext(newest);
        }
        tail = newest;
        size++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> walk = head;
        while (walk != null) {
            sb.append(walk.getElement());
            walk = walk.getNext();
            if (walk != null) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    // Helper to find a node by value (for testing)
    public Node<E> findFirst(E value) {
        Node<E> walk = head;
        while (walk != null) {
            if ((value == null && walk.getElement() == null) ||
                (value != null && value.equals(walk.getElement()))) {
                return walk;
            }
            walk = walk.getNext();
        }
        return null;
    }

    // ✅ REQUIRED METHOD (Exercise 2)
    // Swap two nodes (NOT their contents) given references to node1 and node2
    public void swapNodes(Node<E> node1, Node<E> node2) {

        if (node1 == null || node2 == null) return;
        if (node1 == node2) return; // same node, nothing to do

        // Find previous nodes for node1 and node2 by traversing
        Node<E> prev1 = null, curr1 = head;
        while (curr1 != null && curr1 != node1) {
            prev1 = curr1;
            curr1 = curr1.getNext();
        }

        Node<E> prev2 = null, curr2 = head;
        while (curr2 != null && curr2 != node2) {
            prev2 = curr2;
            curr2 = curr2.getNext();
        }

        // If either node not found in the list, do nothing
        if (curr1 == null || curr2 == null) return;

        // If node1 is head
        if (prev1 == null) {
            head = curr2;
        } else {
            prev1.setNext(curr2);
        }

        // If node2 is head
        if (prev2 == null) {
            head = curr1;
        } else {
            prev2.setNext(curr1);
        }

        // If nodes are adjacent, handle carefully
        if (curr1.getNext() == curr2) {
            // node1 before node2
            Node<E> temp = curr2.getNext();
            curr2.setNext(curr1);
            curr1.setNext(temp);
        } else if (curr2.getNext() == curr1) {
            // node2 before node1
            Node<E> temp = curr1.getNext();
            curr1.setNext(curr2);
            curr2.setNext(temp);
        } else {
            // non-adjacent
            Node<E> temp = curr1.getNext();
            curr1.setNext(curr2.getNext());
            curr2.setNext(temp);
        }

        // Fix tail if needed
        if (tail == curr1) tail = curr2;
        else if (tail == curr2) tail = curr1;
    }
}
