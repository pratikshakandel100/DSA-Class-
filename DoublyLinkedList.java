public class DoublyLinkedList {

    public static class Node {
        Node prev;
        Node next;
        int data;

        Node(int data) {
            this.data = data;
            prev = next = null;
        }
    }

    Node dummyhead = new Node(-1);
    Node dummytail = new Node(-1);

    // Constructor to connect dummyhead and dummytail
    DoublyLinkedList() {
        dummyhead.next = dummytail;
        dummytail.prev = dummyhead;
    }

    void addNode(int data) {
        Node newnode = new Node(data);

        Node prevNode = dummytail.prev;

        prevNode.next = newnode;
        newnode.prev = prevNode;
        newnode.next = dummytail;
        dummytail.prev = newnode;
    }

    void printList() {
        Node current = dummyhead.next;
        while (current != dummytail) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addNode(10);
        list.addNode(20);
        list.addNode(30);

        System.out.println("Doubly Linked List:");
        list.printList();
    }
}
