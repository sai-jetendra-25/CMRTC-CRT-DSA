package productsearch;
import java.util.*;

public class Student1 {
    class Node{
        Student1 student;
        Node next;
    }
    Node(Student1 student){
        this.Student1 = student;
        this.next = null;
    }
    
}
public class MianStudent{
    static Node headNode = null;
    static Scanner sc=new Scanner(System.in);
     public static void main(String[] args){
        while(true){
            System.out.println("1.Onboare a new Student\n"+"2.Delete a studnet"+
                "3.retrive Student info\n"+"4.show all students\n" );
                switch(Integer.parseInt(sc.nextLine())){
                    case 1: 
                    Student1 newStudent=getNewStudnet();
                    if(headNode==null){
                        headNode=new Node(newStudnet);
                    }else {
                        Node temp=headNode;
                        while(temp.next!=null){
                            temp=temp.next;
                        }
                        temp.next=Node(newStudent);
                    }
                    break;
                    case 4:
                        showAllStudnet();
                        break;

                }
        }
     }
     private static void showAllStudnet(){
        if(headNode==null)
            System.out.println("No Stduent Available");
        else {
            Node temp=headNode;
            while(temp!=null){
                System.out.println(temp.student.toString());
                temp=temp.next;
            }
        }
     }
     private static Student getNewStudent(){
        int s1,s2,s3;
        String email,roll;
        System.out.println("Enter Name:");
        String name=sc.nextLine();
        while (true) { 
            System.out.println("Enter roll");
            roll=sc.nextLine();
            if(roll.length()==10){
                break;
            }else {
                System.out.println("Invalid roll");
            }


            
        }
        while(true){
            System.out.println("Enter Email");
            email=sc.nextLine();
           
            if(email.contains("@")&& email.contains("."))&&(email.indexOf(".">email.indexOf("@")))
       
       break;
         }else {
            System.out.println("Invalid Email");
         }
    
    while(true){
        System.out.println("ENter sub1 mark");
        s1=Integer.parseInt(sc.nextLine());
        if(s1<0||s1>100)
            System.out.println("invalide marks");
        else 
            break;

    }
 while(true){
        System.out.println("ENter sub1 mark");
        s2=Integer.parseInt(sc.nextLine());
        if(s2<0||s3>100)
            System.out.println("invalide marks");
        else 
            break;

    }
     while(true){
        System.out.println("ENter sub1 mark");
        s3=Integer.parseInt(sc.nextLine());
        if(s3<0||s3>100)
            System.out.println("invalide marks");
        else 
            break;

    }
       return new Student1(name,roll,email,s1,s2,s3);
}
     }

    
