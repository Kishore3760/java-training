import java.util.Scanner;
class Recursion {
    // static void counting(int n)
    // {
    //     if (n==0) {
    //         return;}
    //     else{
            
    //         System.out.println(n+" ");
    //     counting(n-1);
    //     }
    // }
    //         public static void main(String[] args) {
    //             Scanner sc = new Scanner(System.in);
    //             System.out.println("Enter the number to be recursive");
    //             int n = sc.nextInt();
    //             counting(n); 
    //         }


    // factoial problem


    // static int factorial(int n)
    // {
    //     if (n==0 || n==1){
    //         return 1;}
    //     else{
    //         return  n *factorial(n-1);
           
        
    //     }
    // }
    //         public static void main(String[] args) {
    //             Scanner sc = new Scanner(System.in);
    //             System.out.println("Enter the number to be recursive");
    //             int n = sc.nextInt();
    //             System.out.println("Factorial :" + factorial(n));

    //             sc.close();
    //         }
    
    // fibonacci problem

    // static int fibonacci(int n)
    // {
    //     if (n==0)
    //         {return 0;}
    //     else if (n == 1)
    //         {return 1;}
    //     else{
    //         return  fibonacci(n-1)+ fibonacci(n-2);
           
        
    //     }
    // }
    //          public static void main(String[] args)
    //          {
    //             Scanner sc = new Scanner(System.in);
    //             System.out.println("Enter the number to be fibonacci");
    //             int n = sc.nextInt();
            
    //             System.out.println("Fibonacci :" + fibonacci(n));

    //             sc.close();
    //         }
    // Print 1 to n
    static void printNumbers(int n) {

        if (n == 0) {
            return;
        }
        else {
            printNumbers(n - 1);
            System.out.println(n);
        }
    }

    // Sum of digits
    static int sum(int n) {

        if (n == 0) {
            return 0;
        }
        else {
            return (n % 10) + sum(n / 10);
        }
    }

    // Count number of digits
    static int count(int n) {

        if (n < 10) {
            return 1;
        }
        else {
            return 1 + count(n / 10);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int n = sc.nextInt();

        System.out.println("Numbers from 1 to n:");
        printNumbers(n);

        System.out.println("Sum of digits: " + sum(n));

        System.out.println("Count of digits: " + count(n));

        sc.close();
    }
    
                
}