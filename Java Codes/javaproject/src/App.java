import MyPackage.MyClass;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {

            System.out.println("---------------------------------------------");
            System.out.println("              MENU OPTIONS");
            System.out.println("---------------------------------------------");
            System.out.println("[1] - Temperature Converter");
            System.out.println("[2] - Even Number Checker");
            System.out.println("[3] - Inches to Centimeter Converter");
            System.out.println("[4] - Area of a Rectangle");
            System.out.println("[5] - Add Range of Numbers");
            System.out.println("[0] - Exit");

            try {
                System.out.print("\nEnter your Choice: ");
                choice = input.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Celsius: ");
                        double celsius = input.nextDouble();
                        System.out.println("Fahrenheit: " +
                                MyClass.celsiusToFahrenheit(celsius));
                        break;

                    case 2:
                        System.out.print("Enter a number: ");
                        int number = input.nextInt();
                        System.out.println("The number is " +
                                MyClass.isEven(number));
                        break;

                    case 3:
                        System.out.print("Enter inches: ");
                        double inches = input.nextDouble();
                        MyClass.InchesToCmConverter(inches);
                        break;

                    case 4:
                        System.out.print("Enter length: ");
                        double length = input.nextDouble();

                        System.out.print("Enter width: ");
                        double width = input.nextDouble();

                        System.out.println("Area of Rectangle: " +
                                MyClass.areaOfRectangle(length, width));
                        break;

                    case 5:
                        System.out.print("Enter starting number: ");
                        int start = input.nextInt();

                        System.out.print("Enter ending number: ");
                        int end = input.nextInt();

                        System.out.println("The sum of the numbers between "
                                + start + " and " + end + " is: "
                                + MyClass.addRangeOfNumbers(start, end));
                        break;

                    case 0:
                        System.out.println("Program Exited.");
                        break;

                    default:
                        System.out.println("Invalid choice! Please enter 0-5.");
                        choice = -1;
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Numbers only.");
                input.nextLine();
                choice = -1;
            }

            System.out.println();
        }

        input.close();
    }
}