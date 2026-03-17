import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input base and height in cm
        System.out.print("Enter base (cm): ");
        double base = input.nextDouble();
        System.out.print("Enter height (cm): ");
        double height = input.nextDouble();

        // Calculation in sq cm
        double areaCm = 0.5 * base * height;
        
        // Calculation in sq inches (1 inch = 2.54 cm, so 1 sq inch = 6.4516 sq cm)
        double areaIn = areaCm / (2.54 * 2.54);

        // Final output
        System.out.println("The Area of the triangle in sq in is " + areaIn + " and sq cm is " + areaCm);
        
        input.close();
    }
}