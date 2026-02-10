import java.util.Scanner;

public class BasicCal {

    /**
     *
     * Djiakeng Siani
     * Esaie Franck
     * @param args
     */
    static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);
        boolean keepGoing = true;

        while(keepGoing){
        System.out.println("Enter the value of the first number: ");
        double a = kbd.nextDouble();
        System.out.println("Choose an operator: +, -, *, /");
        char ops = kbd.next().charAt(0);
        System.out.println("Enter the value of the second number: ");
        double b = kbd.nextDouble();

            double result;
            switch (ops) {
                case '+':
                    result = a + b;
                    System.out.println("The result is: " + result);
                    break;
                case '-':
                    result = a - b;
                    System.out.println("The result is: " + result);
                    break;
                case '*':
                    result = a * b;
                    System.out.println("The result is: " + result);
                    break;
                case '/':
                    if (b == 0) {
                        System.out.println("The result is: 0");
                    } else if (b == 1) {
                        System.out.println("The result is: " + a);
                    } else if (a != 0) {
                        result = (double) a / b;
                        System.out.println("The result is: " + result);
                    }
                    break;
                default:
                    System.out.println("Invalid input");
            }
            System.out.println("Do you want to Calculate again? (Yes/No)");
            String answer = String.valueOf(kbd.next().toLowerCase().charAt(0));
            if (!answer.equals("n") &&  !answer.equals("no")) {
                keepGoing = true;
            }else {
                keepGoing = false;
            }
            System.out.println();
        }
        kbd.close();
    }
}
