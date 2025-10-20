import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Please enter number:");
        String  n=input.nextLine().trim();
        if(n.isEmpty() || !n.matches("\\d+"))
        {
            System.out.println("Please enter a valid number");
        }
        int a=Integer.parseInt(n);

        if(a%2==0)
        {
            System.out.println( a+" is even");
        }
        else
        {
            System.out.println( a+" is odd");
        }
    }
}