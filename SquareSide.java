import java.util.Scanner;

public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input perimeter
        System.out.print("Enter the perimeter: ");
        double perimeter = input.nextDouble();

        // Calculate side (Side = Perimeter / 4)
        double side = perimeter / 4;

        // Final output
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        
        input.close();
    }
}