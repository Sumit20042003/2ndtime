///  pepcoding video 12
/// question how to check whether a number is prime or not

import java.util.Scanner;

public class pepcoding_baisc_java {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Take the value of numbers: ");
        double t = sc.nextInt();
        double n;
        for (int i = 1;i<=t;i++){
            System.out.println("Take the "+ i + " number:");
            n = sc.nextInt();
            if (n%2==0){
                System.out.println("The number "+n +" is even number");
            }
            else {
                System.out.println("The number "+n +" is odd number");
            }
        }


    }
}
