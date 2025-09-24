public class constructor {
    public static void main(String args[]){
    Student s1=new Student();
    Student s2=new Student("amit");
    Student s3=new Student(23);
    //Student s4=Student("amit,23");
    
}
class Student{
    String name;
    int roll;
    Student(){
        System.out.println("contructor s called");
    }
    Student(String name){
        this.name = name;
    }
    Student(int roll){
        this.roll=roll;
    }
    
}