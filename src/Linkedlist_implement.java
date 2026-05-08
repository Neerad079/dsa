class Node{
    int data;
    Node next;
}

public class Linkedlist_implement {
    Node head;

    public void insertAtEnd(int data) {
        Node newnode = new Node();
        newnode.data = data;
        newnode.next = null;
        if (this.head == null) {
            this.head = newnode;
        } else {
            Node temp;
            for(temp = this.head; temp.next != null; temp = temp.next) {
            }

            temp.next = newnode;
        }
    }

    public void insertAtFront(int data) {
        Node newnode = new Node();
        newnode.data = data;
        Node temp = this.head;
        this.head = newnode;
        newnode.next = temp;
    }

    public void search(int element) {
        Node temp = this.head;

        for(int count = 0; temp != null; ++count) {
            if (temp.data == element) {
                System.out.println("Element found at index " + count);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Element Not Found");
    }

    public void delete(int element) {
        Node temp;
        for(temp = this.head; temp.next != null && temp.next.data != element; temp = temp.next) {
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
        }

    }

    public void display() {
        for(Node temp = this.head; temp != null; temp = temp.next) {
            System.out.println(temp.data);
        }

    }

    public void reverse() {
        Node next = null;
        Node curr = this.head;

        Node prev;
        for(prev = null; curr != null; curr = next) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
        }

        this.head = prev;
    }

    public static void main(String[] args) {
        Linkedlist_implement obj = new Linkedlist_implement();
        obj.insertAtEnd(1);
        obj.insertAtEnd(2);
        obj.insertAtEnd(3);
        obj.insertAtFront(0);
        obj.delete(2);
        obj.reverse();
        obj.display();
    }

}
