public class POLYMORPHISM {
    public static void main(String args[]){
        Calculator cal=new Calculator();
    System.out.println(cal.sum(5,6));
     System.out.println(cal.sum(6.4F,5.4F));
      System.out.println(cal.sum(3,4,5));
    }
}
class Calculator{
    int sum(int a,int b){
        return a+b;

    }
    float sum(float a,float b){
        return a+b;
    }
    int sum(int a, int b,int c){
        return a+b+c;
    }
}


class Animal{
    void eats(){
        System.out.println("eats everything");
    }
}

class Deer extends Animal{
    void eats(){
        System.out.println("eats grass");
    }
}