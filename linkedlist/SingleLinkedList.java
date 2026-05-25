package linkedlist;
import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;

    }
}
public class SingleLinkedList{
    Node head=null;
    static Scanner in=new Scanner(System.in);
    public static void main(String[] args) {
        SingleLinkedList List1=new SingleLinkedList();
        List1.insertAtFirst();
        List1.insertAtFirst();
        List1.insertAtFirst();
        List1.insertAtFirst();
        List1.insertAtFirst();
        List1.display();
        List1.insertAtLast();
        List1.display();
        List1.DeleteAtFIrst();
        List1.display();
        List1.DeleteAtLast();
        List1.display();
        List1.deleteAtpos(2);
        List1.display();
        List1.insertAtpos(2);
        List1.display();




    }
    private void insertAtLast(){
        System.out.println("Enter new node data last");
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
    System.out.println("Delete at First");
        
       
        if(head==null){
            System.out.println("The list is null");
        }
        else {
           
            head=head.next;
}
}
private void DeleteAtLast(){
     
      
        if(head==null){
           System.out.println("The list if null");
        }
         else {
            Node curr=head;
            while(curr.next.next!=null){
                curr=curr.next;
            }
            curr.next=null;
        }
}
private void insertAtpos(int pos){
    System.out.println("Enter data of node: insert at pos");
    Node newNode = new Node(in.nextInt());
    if(pos<=1 || head ==null){
        newNode.next=head;
        head = newNode;
    }
    else {
        Node curr=head;
        int count=1;
        while( curr.next!=null && count<pos-1){
        
            curr =curr.next;
            count++;
        }
        newNode .next=curr.next;
        curr.next=newNode;

    }
}
private void deleteAtpos(int pos){
    if(head ==null){
        System.out.println("Linked List is empty");
        return;
    }
    if(pos==1){
        head=head.next;
        return;
    }
    int count =1;
    Node curr=head;
    while(curr.next!=null && count <pos-1){
        curr=curr.next;
        count ++;

    }
    if(curr.next==null){
        System.out.println("pos is not availabe");
        return;
    }
    curr.next=curr.next.next;
}

private void display(){
    if(head==null){
        System.out.println("The list in null");
    }
    else {
        Node curr=head;
        while(curr!=null){
      System.out.print(curr.data+"->");
      curr=curr.next;
        }
      System.out.println("NULL");
    }
}

}
