// Question 5 — Convert Kilograms to Grams

// Write a Java program to convert a given weight from kilograms (kg) to grams (g).

// Formula
// grams = kilograms × 1000
// Input
// First line contains a decimal value representing weight in kilograms.
// Example 1
// Input:
// 5.6


// Output:
// 5600 Grams
// Example 2
// Input:
// 2.5


// Output:
// 2500 Grams
import java.util.*;
class Convert{
    public static void main(String[] args){

    Scanner sc=new Scanner(System.in);
    float f=sc.nextFloat();
    int grams=(int)(1000*f);
    System.out.println(grams);




    }



    
}
