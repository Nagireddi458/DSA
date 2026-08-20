// public Question 2 — Numbers Divisible by 11

// Write a program to print all numbers that are divisible by 11 within a given range.

// If the starting range is greater than the ending range, print INVALID RANGE.
// If there are no numbers divisible by 11, print NO NUMBERS.

// Input:

// First line: Starting range
// Second line: Ending range

// Example:

// Input:
// 30
// 100


// Output:
// 33 44 55 66 77 88 99 {
    
// }

// import java.util.*;
// class NumberDivisibleBy11{
//      public static void main(String[] args) {


//     Scanner sc=new Scanner(System.in);
//     System.out.print("Enter n1 value");
//     int n1=sc.nextInt();
//     System.out.print("Enter n2 value");
//     int n2=sc.nextInt();


//     for(int i=n1;i<=n2;i++){
//         if(i%11==0){
//             System.out.print(i+" ");
//         }
//     }



   



        
//     }
// }

import java.util.*;
class NumberDivisibleBy11{
     public static void main(String[] args) {


    Scanner sc=new Scanner(System.in);
    System.out.print("Enter n1 value");
    int n1=sc.nextInt();
    System.out.print("Enter n2 value");
    int n2=sc.nextInt();

    if(n1>n2){
        System.out.println("invalid range");
        return;

    }
    else{

        boolean found=false;


    for(int i=11;i<=n2;i=i+11){
        if(i>=n1){
            System.out.print(i+" ");
            found=true;
        }
        
    }



   if(!found){
        System.out.println("no numbers are divisible by 11 in between range");
    }



        
    }
}
}