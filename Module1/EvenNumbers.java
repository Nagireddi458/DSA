// public Question 4 — Print Even Numbers in a Range

// Write a Java program to print all even numbers within a given range.

// Requirements
// Take the starting range as input.
// Take the ending range as input.

// If the starting range is greater than the ending range, print:

// INVALID RANGE
// Otherwise, print all even numbers in the range, separated by spaces.
// Example 1

// Input:

// 1
// 10

// Output:

// 2 4 6 8 10
// Example 2

// Input:

// 10
// 20

// Output:

// 10 12 14 16 18 20
// Example 3

// Input:

// 20
// 10

// Output:

// INVALID RANGE {
    
// }

import java.util.*;
class EvenNumbers{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int n1=sc.nextInt();

        if(n>n1){
            System.err.println("invalid range");
            return;
        }
        for(int i=n;i<=n1;i++){
            if(i%2==0){
                System.out.print(i +" ");
            }
        }
    }
        
    }
    

