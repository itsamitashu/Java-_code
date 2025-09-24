public class memeorydemo {
   static int schoolcode=101;
   int rollno;
   static void showSchool(){
    System.out.println(schoolcode);

   }
   void showRoll(){
    System.out.println(rollno);
   }
   public static void main(String[] args) {
    showSchool();
    memorydemo m1=new memeorydemo();
    m1.rollno=12;
    m1.showRoll();
   }
}
