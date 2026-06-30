import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {

            System.out.println("""
                     Main Menu
                    1) Triangle Problem
                    2) Feet to Inches Problem
                    3) Exit
                    
                    Choose an option.
                    
                    """);

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    triangleProblem();
                    break;
                case "2":
                    feet2inches();
                    break;
                case "3":
                    running = false;
                    break;
                default:
                    System.err.println("no valid");
            }
        }
    }

    private static void feet2inches() {
        boolean running = true;

        while (running) {
            try {
                System.out.println("What is the number of feet?: ");
                double feet = scanner.nextDouble();
                scanner.nextLine();

                double result = calcInches(feet);
                System.out.println("The feet to inches is: " + result);

                System.out.println("Do you want to continue? Y/N");
                String answer = scanner.nextLine();

                if (answer.equalsIgnoreCase("n")) {
                    running = false;
                }

            } catch (InputMismatchException ime) {
                System.err.println("Enter valid input please");
                scanner.nextLine();
            }
        }
    }

    private static double calcInches(double feet) {
        return feet * 12;
    }

    private static void triangleProblem() {
        boolean running = true;

        while (running) {
            try {
                System.out.println("What is the base/length?");
                double length = scanner.nextDouble();

                System.out.println("What is the height/width?");
                double width = scanner.nextDouble();
                scanner.nextLine();

                double result = calculateArea(length, width);

                System.out.println("The area is: " + result);

                System.out.println("Do you want to continue? Y/N");
                String answer = scanner.nextLine();

                if (answer.equalsIgnoreCase("N")) {
                    running = false;
                }

            } catch (InputMismatchException ime) {
                System.err.println("Enter valid input please");
                scanner.nextLine();
            }
        }
    }

    private static double calculateArea(double length, double width) {
        return (length * width) / 2;
    }
}