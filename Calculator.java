package Question;

import java.util.Scanner;


public class Calculator {public static void main(String[] args) {



    Scanner input = new Scanner(System.in);

    while(true){

        System.out.println("\n===== JAVA CALCULATOR =====");

        System.out.print("First number: ");
        double first = input.nextDouble();

        System.out.print("Operator (+, -, *, /,%): ");
        String operator = input.next();

        System.out.print("Second number: ");
        double second = input.nextDouble();

        switch (operator) {
            case "+":
                System.out.println("Result: " + (first + second));
                break;


            case "-":
                System.out.println("Result: " + (first - second));
                break;


            case "*":
                System.out.println("Result: " + (first * second));
                break;


            case "%":
                if(second ==0){
                    System.out.println("Cannot calculate modulus by zero.");
                } else {
                    System.out.println("Result : " + (first % second ));

                }
                break;
                

            case "/":
                if (second == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    System.out.println("Result: " + (first / second));
                }
                break;


            default:
                System.out.println("Invalid operator.");
        }
                System.out.println("Do you want to calculate again? (yes/no):");

            String choice = input.next();

             if(choice.equalsIgnoreCase("no")){

                System.out.println("Calculator closed. Goodbye!");

                  break;
             }
            
    

            }
            input.close();
}



}


        





































 
    




