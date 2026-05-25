package productsearch;

public class Student {
    private String Name,roll,email;
    private int s1,s2,s3;
    private double Percentage;
    public Student(String name,String roll,String email,int s1,int s2,int s3,double Percentage){
        Name=name;
        this.roll=roll;
        this.email=email;
        this.s1=s2;
        this.s2=s2;
        this.s3=s3;
        this.Percentage=calculatePercentage();
    }
       private double calculatePercentage{

    }
    public void setName(String name){
        Name=name;
    }
    public void serRoll(String roll){
        this.roll=roll;
    }
    public void setEmail(String eamil){
        this.email=email;
    }
    public void setS1(int s1){
        this.s1=s1;
    }
    public void setS2(int s2){
        this.s2=s2;
    }
    public void setS3(int s3){
        this.s3=s3;
    }
    public String getName(){
        return Name;
    }
    public String getRoll(){
        return roll;
    }
    public String getEmail(){
        return email;
    }
    public int getS1(){
        return s1;
    }
    public int getS2(){
        return s2;
    }
public int getS3(){
        return s3;
    }
    public double getPercentage(){
        return Percentage;
    }
    public String toString(){
         return "Student [Name=" + Name +", Roll=" + roll +", EmailId=" + email +", SubMarks1=" + s1 +", SubMarks2=" + s2 + ", SubMarks3=" +s3 + ", Percentage=" + Percentage +
                "]";
    }

    
}
