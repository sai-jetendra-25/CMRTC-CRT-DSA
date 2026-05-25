package stackqueues;
import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class Queue2 {
    Node first,last;
    int Maxsize, size;
    public Queue2 (int Maxsize){
        this.first = last= null;
        this.Maxsize = Maxsize;
        this.size=0;
    }

    public Queue2() {
        first = last =null;
        this.Maxsize=Integer.MAX_VALUE;
        this.Maxsize= 0;

        
    }
    void choice(Scanner sc){
        while (true) { 
            System.out.println( "1.offer/Enqueue\n"+"2.poll/Dequeue\n3.peek\n4.Search:");
            switch(sc.nextInt()){
                case 1:
                    offer(sc);
                    break;
                case 2:
                    poll();
                    break;
                case 3:
                    peek();
                    break;
                case 4:
                    search(sc);
                    break;
                    default:
                        return;
            }
        }}
        private void search(Scanner sc){
            if(first==null | size==0){
                System.out.println("Queue os Empty");
            }
            else {
                System.out.println("Enter Elements to search:");
                int ele=sc.nextInt();
                Node temp=first;
                while(temp!=null){
                    if(temp.data==ele){
                        System.out.println("Elenents Found");
                        return;
                    }
                    temp=temp.next;

                }
                System.out.println("Elements not present");
            }
        }
        private void peek(){
            if(first==null){
                System.out.println("Queue is Empty");
            }
            else {
                System.out.println("Peek Element :"+first.data);

            }
        }
        private void poll(){
            if(first==null|| size==0){
                System.out.println("Queue is Empty");
            }
            else {System.out.println("Queue is full");
            return;


            }

        }
        private void offer(Scanner sc){
        Node newNode = new Node(sc.nextInt());
        if(first == null){
            first = last =newNode;
            size++;
    }
    else {
        last.next=newNode;
        last=newNode;
        size++; 
    }
    }
}
    

