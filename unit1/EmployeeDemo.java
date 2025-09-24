public class EmployeeDemo {
    class Employee {
        String name;
        int id;
        double salary;
        String department;
        String designation;
        int leaveBalance;

         public static void main(String[] args){
        Employee emp1=new Employee;
        emp1.name="Alice";
        emp1.id=101;
        emp1.salary=5000;
        emp1.department="IT";
        emp1.designation="Software Engineer";
        emp1.leaveBalance=15;

        //display info
        emp1.displayInfo();

        //salary increment
        emp1.increaseSalary(amount:500);
        emp1.increaseSalary(percentage:10, is Percentage:true);
    }

        public void displayInfo(){
            System.out.println(x:"====Employee detals");
             System.out.println("Name   :"  +name);
              System.out.println("ID    "  +id);
               System.out.println("Department  : " + department);
                System.out.println("Designation   :" +designation);
                 System.out.println("Salary  :"  +salary);
                  System.out.println("Leave Bal.: "+leaveBalance + "days");
                  System.out.println("============================\n");

        }
    }

   
}
