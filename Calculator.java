import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Calculator (+ - * /)");

        int num1 = sc.nextInt();
        char operator = sc.next().charAt(0);
        int num2 = sc.nextInt();

        switch (operator) {
            case '+':
                System.out.println("=> " + (num1 + num2));
                break;

            case '-':
                System.out.println("=> " + (num1 - num2));
                break;

            case '*':
                System.out.println("=> " + (num1 * num2));
                break;

            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.");
                } else if (num1 % num2 == 0) {
                    System.out.println("=> " + (num1 / num2));
                } else {
                    System.out.println("=> " + ((double) num1 / num2));
                }
                break;

            default:
                System.out.println("Invalid operator.");
        }

        sc.close();
    }
}


// import java.util.Scanner; // Scanner class import kar rahe hain input lene ke liye

// class Calculator { // Calculator naam ki class bana rahe hain
//     public static void main(String[] args) { // program yahin se run hota hai (main method)

//         Scanner sc = new Scanner(System.in); // keyboard se input lene ke liye Scanner object banaya

//         System.out.println("Calculator (+ - * /)"); // user ko instruction dikhaya

//         int num1 = sc.nextInt(); // pehla number input liya (integer)

//         char operator = sc.next().charAt(0); 
//         // operator input liya (+, -, *, /)
//         // sc.next() string leta hai, charAt(0) first character nikalta hai

//         int num2 = sc.nextInt(); // dusra number input liya

//         switch (operator) { // operator ke basis par decision lena start

//             case '+': // agar operator + hai
//                 System.out.println("=> " + (num1 + num2)); // addition print karo
//                 break; // switch se bahar nikal jao

//             case '-': // agar operator -
//                 System.out.println("=> " + (num1 - num2)); // subtraction
//                 break;

//             case '*': // agar operator *
//                 System.out.println("=> " + (num1 * num2)); // multiplication
//                 break;

//             case '/': // agar operator /
//                 if (num2 == 0) { // check kar rahe hain division by zero to nahi
//                     System.out.println("Error: Division by zero is not allowed.");
//                 } else if (num1 % num2 == 0) { // check exact division hai ya nahi
//                     System.out.println("=> " + (num1 / num2)); // integer result
//                 } else {
//                     System.out.println("=> " + ((double) num1 / num2)); // decimal result
//                 }
//                 break;

//             default: // agar koi aur operator diya
//                 System.out.println("Invalid operator."); // error message
//         }

//         sc.close(); // Scanner band kar diya (memory free)
//     }
// }