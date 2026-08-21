// Question 6 — Calculator Using Switch

// Marks: +1 / 0

// Description:
// Write a Java program to perform Addition, Subtraction, Multiplication, Division, and Modulus of two numbers based on the operator entered by the user. Use a switch statement.

// Input:

// First line: An integer.
// Second line: An integer.
// Third line: An operator.

// Allowed Operators: +, -, *, /, %

// Output:
// Print the result of the selected operation.

// Example:

// Input:

// 30
// 10
// +

// Output:

// 40

import java.util.Scanner;

class CalculatorUsingSwitch{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        char operator=sc.next().charAt(0);


        switch(operator){
            case '+':
            System.out.println(n1+n2);
            break;

            case '-':
            System.out.println(n1-n2);
            break;

            case '*':
            System.out.println(n1*n2);
            break;

            case '%':
            System.out.println(n1%n2);
            case '/':
                System.err.println(n1/n2);

            default:
                System.out.println("invalid");

        }



    }
}





// Moder java Switch Syntax

// int day = 2;

// switch (day) {

//     case 1 -> System.out.println("Monday");

//     case 2 -> System.out.println("Tuesday");

//     case 3 -> System.out.println("Wednesday");

//     default -> System.out.println("Invalid");
// }
// Why doesn't arrow syntax need break?

// Because each arrow case is an independent rule.

// case 1 -> ...
// case 2 -> ...
// case 3 -> ...

// If:

// day = 2

// Java executes only:

// case 2 -> ...

// It doesn't fall through to case 3.

// This eliminates a common source of bugs.