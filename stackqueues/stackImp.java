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
public class stackImp{
    Node top = null;
    void choice(Scanner sc){
        while (true) { 
            System.out.println("1.push\t2.pop\t3.peek\t4.search ");
            switch (sc.nextInt()) {
                case 1 : push(sc);
                         break;
                    
                case 2 : pop();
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
    private void push(Scanner sc){
        
        System.out.println("Enter data");
        Node newNode= new Node(sc.nextInt());
        if(top==null){
            newNode.next=top;
            top=newNode;

        }
        else {
            newNode.next=top;
            top=newNode;

        }
    }
        private void pop(){
            if( top==null){
                System.out.println("Stack is empty");
            }
            else {
                System.out.println("LI :"+top.data);
                top = top.next;
            }
        }
        private void peek(){
            if( top==null){
                System.out.println("Stack is empty");
            }
            else {
                System.out.println("LI :"+top.data);
                
            }
        }
        

    private void search( Scanner sc){
        if(top==null){
            System.out.println("The stack is empty");

        }
        else {
            System.out.println("ENter element to search");
            int ele=sc.nextInt();

            Node temp=top;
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
    stackImp st1=new stackImp();
    st1.choice(sc);

    
}


        
        }
    
    



   


