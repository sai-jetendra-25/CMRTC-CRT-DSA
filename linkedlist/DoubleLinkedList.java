package linkedlist;

import java.util.Scanner;

class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
        this.data=data;
        this.prev=null;
        this.next=null;

    }
}

public class DoubleLinkedList {
    
    Node head=null; Node last=null;
    static Scanner in=new Scanner(System.in);
    public static void main(String[] args) {
        DoubleLinkedList dd1= new DoubleLinkedList();
        dd1.insertAtLast();
        dd1.insertAtLast();
        dd1.display();
        dd1.insertAtFirst();
        dd1.insertAtFirst();
        dd1.display();
    }
    private void insertAtLast(){
        
        System.out.println("Enter new node data(last)");
        Node newNode=new Node(in.nextInt());
        
        if(head==null){
            head=newNode;
            last =newNode;
        }
        else {
            last.next=newNode;
            newNode.prev=last;
            last=newNode;

    }
    }
    private void insertAtFirst(){
        Node newNode =new Node(in.nextInt());
        if(head==null){
            head=newNode;
            last=newNode;
        }
        else {
            
            newNode.next=head;
            head.prev=newNode;
            head=newNode;
        }
    }
    private void deleteAtlast(){
        if(head== null){
           System.out.println("the list is empty");
        }
        else if(head!=null){
            last=last.prev;
            last.next.prev=null;
            last.next=null;
        }
        else {
            head=null;
            last=null;
        }
    }
     private void DeleteAtFirst(){
        if(head== null){
           System.out.println("the list is empty");
        }
        else if( head != last){
            head=head.next;
            head.prev=null;
        }
        else{
            head=null;
            last =null;
        }
    }
        private void display(){
    if(head==null || last==null){
        System.out.println("The list in null");
    }
    else {
        Node curr=head;
        while(curr!=null){
      System.out.print(curr.data+"<->");
      curr=curr.next;
        }
      System.out.println("NULL");
    }
    }
    void insertAtpos(int pos){
        System.out.println(" Enter the data:");
        Node newNode=new Node(in.nextInt());
        if(pos<=1 || head == null){
            if(head==null){
                head =newNode;
                last=newNode;
            }else {
                newNode.next=head;
                head.prev=newNode;
                head = newNode;
            }
            return ;
        }
        Node temp = head;
        int count = 1;
        while(temp.next!=null && count <pos-1){
            temp =temp.next;
            count++;

        }
        newNode.next =temp.next;
        newNode.prev=temp;
        if(temp.next!=null){
            temp.next.prev = newNode;
        }
        temp.next= newNode;
        if(newNode.next== null){
            last = newNode;
        }
    }
    void deleteAtpos(int pos){
        if(head==null){
            System.out.println("list is empty");
            return ;
        }
        if(pos ==1){
            this.DeleteAtFirst();
            return ;
        }
        Node temp=head;
        int count =1;
        while(temp.next!= null && count<pos){
            temp =temp.next;
            count++;
        }
        if(temp == null){
            System.out.println("Pos not available");
            return;
        }
        if(temp.prev!=null){
            temp.prev.next=temp.next;
        }
        if(temp.next!=null){
            temp.next.prev=temp.prev;

        }
        
    }
   

    }       
    

