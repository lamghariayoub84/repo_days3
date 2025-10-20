import java.util.Scanner;

import static java.lang.Integer.sum;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int n = sc.nextInt();

        long factorial = 1;
        int i;
        for(i=1;i<=n;i++){
            factorial*=i;
        }
        System.out.println("Factorial of "+n+" is "+factorial);
sc.close();


    }
}