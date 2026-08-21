// public Question 7 — Range, Even/Odd and Remainder

// Marks: +1 / 0

// Description:
// Write a Java program that performs the following steps:

// Store an integer in a variable.
// Check whether the number is within the range 100 to 1000.
// If the number is outside this range, print WRONG NUMBER.
// Otherwise, check whether the number is even or odd.
// If the number is even, divide it by 3 and print the remainder.
// If the number is odd, divide it by 2 and print the remainder.

// Input:
// The first line contains an integer n.

// Example:

// Input:

// 498

// Output:

// 0

// Explanation:
// 498 is within the range 100–1000 and is even. Therefore, divide 498 by 3 and print the remainder. {
    
// }

import java.util.Scanner;

class Range{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n>=100&&n<=1000){
            if(n%2==0){
                System.out.println(n%3);
                
            }
            else{
                System.out.println(n%2);
            }
        }
        else{
            System.out.println("wrong number");
        }




    }
}
