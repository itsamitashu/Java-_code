public class employecontructor {
    public static void main(String args[]){
    Employee e1=new Employee();
     e1.displayInfo();
    Employee e2=new Employee("amit",26);
    e2.displayInfo();
    Employee e3=new Employee("amit",25,52000);
    e3.displayInfo();
    }
}

class Employee{
    String name;
    int id;
    double salary;
    Employee(){
        System.out.println("constructor is called");

    }
    Employee(String name,int id){
        this.name=name;
        this.id=id;
    }
     Employee(String name,int id,double salary){
        this.name=name;
        this.id=id;
        this.salary=salary;
     }
      public void displayInfo(){
      
      System.out.println("Name   :"  +name);
      System.out.println("ID    "  +id);
      System.out.println("Salary   "  +salary);
}
}