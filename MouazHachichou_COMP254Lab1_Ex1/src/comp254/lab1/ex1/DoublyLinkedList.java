package comp254.lab1.ex1;

public class DoublyLinkedList<E> {

    // -------- nested Node class --------
    private static class Node<E> {
        private E element;
        private Node<E> prev;
        private Node<E> next;

        public Node(E e, Node<E> p, Node<E> n) {
            element = e;
            prev = p;
            next = n;
        }

        public E getElement() { return element; }
        public Node<E> getPrev() { return prev; }
        public Node<E> getNext() { return next; }
        public void setPrev(Node<E> p) { prev = p; }
        public void setNext(Node<E> n) { next = n; }
    }
    // -------- end of nested Node class --------

    private Node<E> header;
    private Node<E> trailer;
    private int size = 0;

    public DoublyLinkedList() {
        header = new Node<>(null, null, null);
        trailer = new Node<>(null, header, null);
        header.setNext(trailer);
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public E first() {
        if (isEmpty()) return null;
        return header.getNext().getElement();
    }

    public E last() {
        if (isEmpty()) return null;
        return trailer.getPrev().getElement();
    }

    public void addFirst(E e) {
        addBetween(e, header, header.getNext());
    }

    public void addLast(E e) {
        addBetween(e, trailer.getPrev(), trailer);
    }

    public E removeFirst() {
        if (isEmpty()) return null;
        return remove(header.getNext());
    }

    public E removeLast() {
        if (isEmpty()) return null;
        return remove(trailer.getPrev());
    }

    private void addBetween(E e, Node<E> predecessor, Node<E> successor) {
        Node<E> newest = new Node<>(e, predecessor, successor);
        predecessor.setNext(newest);
        successor.setPrev(newest);
        size++;
    }

    private E remove(Node<E> node) {
        Node<E> predecessor = node.getPrev();
        Node<E> successor = node.getNext();
        predecessor.setNext(successor);
        successor.setPrev(predecessor);
        size--;
        return node.getElement();
    }

    // ✅ REQUIRED METHOD (Exercise 1)
    // Concatenate list M to the end of this list (L), producing L' in this list.
    public void concatenate(DoublyLinkedList<E> M) {

        // If M is empty → nothing to append
        if (M == null || M.isEmpty()) {
            return;
        }

        // If L (this) is empty → just adopt M's nodes
        if (this.isEmpty()) {
            Node<E> mFirst = M.header.getNext();
            Node<E> mLast = M.trailer.getPrev();

            this.header.setNext(mFirst);
            mFirst.setPrev(this.header);

            this.trailer.setPrev(mLast);
            mLast.setNext(this.trailer);

            this.size = M.size;

        } else {
            // L is not empty and M is not empty
            Node<E> lLast = this.trailer.getPrev();
            Node<E> mFirst = M.header.getNext();
            Node<E> mLast = M.trailer.getPrev();

            lLast.setNext(mFirst);
            mFirst.setPrev(lLast);

            mLast.setNext(this.trailer);
            this.trailer.setPrev(mLast);

            this.size += M.size;
        }

        // Optional: clear M so it becomes empty after concatenation
        M.header.setNext(M.trailer);
        M.trailer.setPrev(M.header);
        M.size = 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> walk = header.getNext();
        while (walk != trailer) {
            sb.append(walk.getElement());
            walk = walk.getNext();
            if (walk != trailer) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
