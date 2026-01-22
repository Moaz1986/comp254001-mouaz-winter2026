package comp254.lab1.ex3;

public class Lab1Ex3Test {

    public static void main(String[] args) {

        CircularlyLinkedList<Integer> list = new CircularlyLinkedList<>();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        System.out.println("Original: " + list);

        CircularlyLinkedList<Integer> copy = list.clone();
        System.out.println("Clone:    " + copy);

        // Modify original and show clone unaffected
        list.removeFirst();   // remove 10
        list.addLast(40);     // add 40

        System.out.println("\nAfter modifying original:");
        System.out.println("Original: " + list);
        System.out.println("Clone:    " + copy);

        // Rotate original to show it's still circular and valid
        list.rotate();
        System.out.println("\nAfter rotate original:");
        System.out.println("Original: " + list);
        System.out.println("Clone:    " + copy);
    }
}
