import java.util.Scanner;

public class TemperatureConversion {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // a. Create a celsius variable and take user input
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        // b. Use the Formula and assign to fahrenheitResult
        double fahrenheitResult = (celsius * 9 / 5) + 32;

        // O/P => Print the result in the requested format
        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");

        input.close();
    }
}