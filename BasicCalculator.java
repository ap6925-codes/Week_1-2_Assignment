import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Taking user inputs
        System.out.print("Enter number1: ");
        double number1 = input.nextDouble();
        System.out.print("Enter number2: ");
        double number2 = input.nextDouble();

        // Performing operations
        double add = number1 + number2;
        double sub = number1 - number2;
        double mult = number1 * number2;
        double div = number1 / number2;

        // Final output
        System.out.println("The addition, subtraction, multiplication, and division value of 2 numbers " 
            + number1 + " and " + number2 + " is " + add + ", " + sub + ", " + mult + ", and " + div);
        
        input.close();
    }
}