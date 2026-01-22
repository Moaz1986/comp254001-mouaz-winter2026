package comp254.lab1.ex1;

public class Lab1Ex1Test {

    public static void main(String[] args) {

        DoublyLinkedList<Integer> L = new DoublyLinkedList<>();
        DoublyLinkedList<Integer> M = new DoublyLinkedList<>();

        // Add items to L
        L.addLast(1);
        L.addLast(2);
        L.addLast(3);

        // Add items to M
        M.addLast(4);
        M.addLast(5);
        M.addLast(6);

        System.out.println("L before: " + L);
        System.out.println("M before: " + M);

        L.concatenate(M);

        System.out.println("\nAfter concatenation:");
        System.out.println("L after:  " + L);
        System.out.println("M after:  " + M);
    }
}
