import java.util.Scanner;

public class javabasics {
    public static void main(String[] args) {
        float radius;
        float area;
        Scanner SC = new Scanner(System.in);
        System.out.println("Enter ther radious of circle");
        radius = SC.nextFloat();
        area = 22 / 7 * radius * radius;
        System.out.println("Area of circle = " + area);
    }
}

