public class DoublyLinkedList {
    class Node{
        int data;
        Node next; // address of previous node
        Node prev; // address of next node
    }
    Node head;
    public void insertAtEnd(int data){
        Node newnode= new Node();
        newnode.data=data;
        // if list is empty
        if(head==null){
            head=newnode;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;// last node points FORWARD to new node
        newnode.prev=temp; // new node points BACKWARD to last node
    }
    public void insertAtFront(int data){
        Node newnode= new Node();
        newnode.data=data;
        newnode.next=head;// new node points FORWARD to old head
        head.prev=newnode;// old head points BACKWARD to new node
        head=newnode;// move head to new node
    }
    public void delete(int data){
        if(head==null){ // if the list is empty
            return;
        }
        if(head.data==data){
            //if the node to be deleted is the head
            head=head.next;
            if(head!=null){// to check if list has only one element i.e : head could be the only element in the list
                // then the head.next will be null   and head.next.prev will not be accessible
                head.prev=null;
                return;
            }
        }
        Node temp=head;
        while(temp!=null && temp.data!=data){
            temp=temp.next; // directly accessing the node which is to be deleted
        }
        if(temp==null){
            System.out.println("Element not found");
            return;
        }
        if(temp.prev!=null){
            temp.prev.next=temp.next;
        }
        if(temp.next!=null){
            temp.next.prev=temp.prev;
        }
    }
    public void display(){
        if(head==null){
            System.out.println("List is Empty");
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    public void displayBackward(){
        if(head==null){
            System.out.println("List is Empty");
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;// walk to the last node
        }
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.prev;
        }
    }
    public static void main(String[] args){
        DoublyLinkedList obj = new DoublyLinkedList();
        obj.insertAtEnd(5);
        obj.insertAtEnd(15);
        obj.insertAtEnd(25);
        obj.insertAtEnd(35);
        obj.insertAtFront(0);
        obj.delete(0);
        obj.displayBackward();
//        obj.display();
    }
}
