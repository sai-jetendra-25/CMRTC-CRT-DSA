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

public class QueueImp {
    Node head=null;
    Node last=null;
    void choice(Scanner sc){
        while (true) { 
            System.out.println("1.offer\t2.poll\t3.peek\t4.search ");
            switch (sc.nextInt()) {
                case 1 : offer(sc);
                         break;
                    
                case 2 : poll();
                         break;
                case 3 : peek();
                         break;

                case 4 : search(sc);
                         break;
                default:
                    System.out.println("Invalid input");
            }
                
        }
        
        
        
    }
    private void offer(Scanner sc){
        System.out.println("Enter the data:");
        Node newNode=new Node(sc.nextInt());
        if(head==null){
            last=newNode;
            head=newNode;
            
        }
        else{
            head.next=newNode;
            head=newNode;
        }

    }private void poll(){
        if(head==null){
            System.out.println("Queue is empty");

        }
        else{
            System.out.println("The last element"+head.data);
           last=last.next;

        
        if(head==null){
            last=null;
        }

        }


    }
     private void peek(){
            if(head==null){
                System.out.println("Stack is empty");
            }
            else {
                System.out.println("LI :"+head.data);
                
            }
        }
        private void search( Scanner sc){
        if(last==null){
            System.out.println("The stack is empty");

        }
        else {
            System.out.println("ENter element to search");
            int ele=sc.nextInt();

            Node temp=last;
            while(temp!=null){
                if(temp.data == ele){
                    System.out.println("Elements is present");
                }
                return ;
            }
            temp=temp.next;
        }
        System.out.println("Element is not present");


    }
        



    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
QueueImp Qu1=new QueueImp();
    Qu1.choice(sc);

}
}
