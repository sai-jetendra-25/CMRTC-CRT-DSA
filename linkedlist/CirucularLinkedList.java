package linkedlist;

import java.util.Scanner;

class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class    CirucularLinkedList {
    Node head=null; Node last=null;
     static Scanner in=new Scanner(System.in);
    public static void main(String[] args) {
        
    }
   
    void  inssertAtfirst(){
         Node newNode =new Node(in.nextInt());
         if(head==null){
            head=newNode;
            newNode.next=newNode;
            return;
         }
         else  {
             Node curr=head;
            while(curr.next!=head){
                curr=curr.next;
            }
            newNode.next=head;
            curr.next=newNode;
            head=newNode;
         }
    }
void insertAtLast(){
    Node newNode=new Node (in.nextInt());
    if(head==null){

    }
    
    else {
       newNode.next=head;
       last.next=newNode;
       last=newNode;
    }

}
void DeleteAtFIrst(){
    if(head==null){
        System.out.println("List is empty");

    }
    else {
        Node curr=head;
        while(curr.next!=head){
            curr=curr.next;
        }
        head=head.next;
        curr.next=head;
    }

}
void DeleteAtLast(){
    if(head==null){
        System.out.println("List is empty");
    }
    else {
        Node curr=head;
        while(curr.next.next!=head){
            curr=curr.next;
        }
        curr.next=head;
        

    }
}
    
}

