public class employeeclass {
    class Employee{
    private double salary;          
    String department = "IT";       
    protected String name;           
    public int id;  

    
   public void setSalary(double salary) {
        this.salary = salary;
    }

      private void showSalary() {
        System.out.println("Salary: ₹" + salary);
    }

      public void displayFullDetails() {
        
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        showSalary(); 
       
    }


    }
}
