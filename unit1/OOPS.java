public class OOPS {
    public static void main(String args[]){
        Pen p1=new Pen();
        p1.color="yellow";
        p1.tip=5;
        System.out.println(p1.color);
        p1.changeColor("Blue");
        System.out.println(p1.color);

        Student s1=new Student();
        s1.name="Amit";
        s1.age=21;
        System.out.println(s1.name);
        s1.changeName("Kumar");
        System.out.println(s1.name);



    }
    
}
class Pen{
    String color;
    int tip;
    void changeColor(String changecolor){
        color=changecolor;

    }
    void changeTip(int newtip){
        tip=newtip;

    }
}
class Student{
    String name;
    int age;
    void changeName(String changename){
        name=changename;

    }
    void changeAge(int changeage){
        age=changeage;

    }

}
 class Employee{
    String name;
    int id;
    double salary;
    String department;
    int leavebalance;
    

 }
 void changeSalary(int changesalary){
    salary=changesalary;
 }

  void changeDesignation(int changedesignation){
    designation=changedesignation;
 }

