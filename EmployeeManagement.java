public class EmployeeManagement {
    public static void main(String[] args) {
        Employee emp1=new Employee();
        emp1.name="Rahul";
        emp1.id=101;
        EmployeeAdsress addr1=emp1.newAddress("Delhi","Delhi")
        addr1.displayAddress();
    }
}
class Address{
String name;
int id;

static class Company{
String companyName;
String location;

Company(String CompanyName,String location){
this.CompanyName=companyName;
this.location=location;

}
void displayAddress(){
    
    
      System.out.println("Company" +company);
       System.out.println("Location" +location);
}

}
