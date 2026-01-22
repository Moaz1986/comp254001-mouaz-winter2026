package comp254.lab1.ex3;

public class CircularlyLinkedList<E> implements Cloneable {

    // -------- nested Node class --------
    private static class Node<E> {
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

    private Node<E> tail = null;   // store tail
    private int size = 0;

    public CircularlyLinkedList() { }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public E first() {
        if (isEmpty()) return null;
        return tail.getNext().getElement();
    }

    public E last() {
        if (isEmpty()) return null;
        return tail.getElement();
    }

    public void addFirst(E e) {
        if (isEmpty()) {
            tail = new Node<>(e, null);
            tail.setNext(tail);
        } else {
            Node<E> newest = new Node<>(e, tail.getNext());
            tail.setNext(newest);
        }
        size++;
    }

    public void addLast(E e) {
        addFirst(e);
        tail = tail.getNext();
    }

    public E removeFirst() {
        if (isEmpty()) return null;

        Node<E> head = tail.getNext();
        if (head == tail) {
            tail = null;
        } else {
            tail.setNext(head.getNext());
        }
        size--;
        return head.getElement();
    }

    public void rotate() {
        if (tail != null) tail = tail.getNext();
    }

    // ✅ REQUIRED METHOD (Exercise 3)
    @Override
    public CircularlyLinkedList<E> clone() {
        try {
            @SuppressWarnings("unchecked")
            CircularlyLinkedList<E> other = (CircularlyLinkedList<E>) super.clone();

            if (this.size == 0) {
                other.tail = null;
                other.size = 0;
                return other;
            }

            // Clone the circular chain
            Node<E> oldHead = this.tail.getNext();
            Node<E> newHead = new Node<>(oldHead.getElement(), null);
            Node<E> newPrev = newHead;

            Node<E> walk = oldHead.getNext();
            while (walk != oldHead) {
                Node<E> newest = new Node<>(walk.getElement(), null);
                newPrev.setNext(newest);
                newPrev = newest;
                walk = walk.getNext();
            }

            // Close the circle
            newPrev.setNext(newHead);

            // Set other.tail to the corresponding last node
            other.tail = newPrev;
            other.size = this.size;

            return other;

        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Cloning not supported", e);
        }
    }

    @Override
    public String toString() {
        if (isEmpty()) return "[]";

        StringBuilder sb = new StringBuilder("[");
        Node<E> head = tail.getNext();
        Node<E> walk = head;

        do {
            sb.append(walk.getElement());
            walk = walk.getNext();
            if (walk != head) sb.append(", ");
        } while (walk != head);

        sb.append("]");
        return sb.toString();
    }
}
