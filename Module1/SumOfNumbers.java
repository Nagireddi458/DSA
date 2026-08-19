// Question 1 — Sum of Numbers in a Range

// Description:
// Write a program to find the sum of all the numbers in a given range.

// If the starting range is greater than the ending range, print INVALID RANGE.
// Otherwise, print the sum of all numbers in the given range.

// Input:

// First line contains an integer n representing the starting range.
// Second line contains an integer n1 representing the ending range.

// Output:

// Print the sum of all numbers in the given range.

// Example:

// Input:
// 10
// 20


// Output:
// 165

// Explanation:
// The sum of numbers from 10 to 20 is 165

import java.util.*;
class SumOfNumbers{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter n:");
        int n=sc.nextInt();
        System.out.print("enter n1:");
        int n1=sc.nextInt();
        if(n>n1){
            System.out.println("invalid range");
        }
        else{
            int sum=0;
            for(int i=n;i<=n1;i++){
                sum=sum+i;
                

            }
              System.out.println(sum);
        }

       

        
    }
}


