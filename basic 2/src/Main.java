import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your Firstname: ");
        String firstname = sc.nextLine().trim();
        System.out.println("Please enter your Lastname: ");
        String lastname = sc.nextLine().trim();
        if(firstname.isEmpty() || lastname.isEmpty()){
            System.out.println("Please enter your Firstname and Lastname: ");
        }
        System.out.println("Bonjour "+firstname+" "+lastname);

    }
}