package SingleLinkedList;
import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;

    }
}
public class SLLInsertLast {
    Node head=null;
    static Scanner in=new Scanner(System.in);
    public static void main(String[] args) {
        SLLInsertLast List1=new SLLInsertLast();
        List1.insertAtLast();
        List1.DeleteAtFIrst();
        List1.DeleteAtLast();


    }
    private void insertAtLast(){
        System.out.println("Enter new node data");
        Node newNode=new Node(in.nextInt());
        if(head==null){
            head=newNode;
        }
        else {
            Node curr=head;
            while(curr.next!=null){
                curr=curr.next;
            }
            curr.next=newNode;
        }
    }
   private void insertAtFirst(){
        System.out.println("Enter new node data ");
        Node newNode=new Node(in.nextInt());
        if(head==null){
            head=newNode;
        }
        else {
            newNode.next=head;
            head=newNode;

           
    }
}
private void DeleteAtFIrst(){
        System.out.println("Enter new node data to delete");
        Node newNode=new Node(in.nextInt());
        if(head==null){
            System.out.println("The list is null20");
        }
        else {
           
            head=head.next;
}
}
private void DeleteAtLast(){
        System.out.println("Enter new node data to delete at last");
        Node newNode=new Node(in.nextInt());
        if(head==null){
            head=newNode;
        }
         else {
            Node curr=head;
            while(curr.next!=null){
                curr=curr.next;
            }
            curr.next=null;
        }
}
}
