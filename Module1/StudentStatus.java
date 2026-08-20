// public Question 3 — Student Status

// Write a Java program that:

// Takes an integer as input.
// Checks whether the number is in the range 0–100.

// If it is outside the range, print:

// INVALID INPUT
// Otherwise:
// 91–100 → SUPER SMART
// 81–90 → SMART
// 71–80 → SMART ENOUGH
// 61–70 → JUST SMART
// 36–60 → NO SMART
// 0–35 → DUMB
// Examples
// Input:
// 95


// Output:
// SUPER SMART
// Input:
// 75


// Output:
// SMART ENOUGH
// Input:
// 25


// Output:
// DUMB
// Input:
// 105


// Output:
// INVALID INPUT {
    
// }

import java.util.Scanner;

class StudentStatus{
    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          int n=sc.nextInt();


          if (n>100 || n<0) {
            System.out.println("invalid range");
              
          }
         

          else if(n>=91){
            System.out.println("super smart");
          }
          
          else if(n>=81){
            System.out.println("smart");
          }
          else if(n>=71){
            System.out.println("smart enough");
          }
          else if(n>=61){
            System.out.println("just smart");
          }
          else if(n>=36){
            System.out.println("no smart");
          }
          else{
            System.out.println("dumb");
          }


        
    }
    


}