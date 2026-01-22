package comp254.lab1.ex2;

public class Lab1Ex2Test {

    public static void main(String[] args) {

        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);

        System.out.println("Before: " + list);

        // Get references to nodes (for testing)
        SinglyLinkedList.Node<Integer> node2 = list.findFirst(2);
        SinglyLinkedList.Node<Integer> node4 = list.findFirst(4);

        list.swapNodes(node2, node4);

        System.out.println("After swap(2,4): " + list);

        // Test adjacent swap (3 and 4)
        SinglyLinkedList.Node<Integer> node3 = list.findFirst(3);
        SinglyLinkedList.Node<Integer> node4new = list.findFirst(4);

        list.swapNodes(node3, node4new);

        System.out.println("After swap(3,4): " + list);

        // Test head swap (1 and 5)
        SinglyLinkedList.Node<Integer> node1 = list.findFirst(1);
        SinglyLinkedList.Node<Integer> node5 = list.findFirst(5);

        list.swapNodes(node1, node5);

        System.out.println("After swap(1,5): " + list);
    }
}
