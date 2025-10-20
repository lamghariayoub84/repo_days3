import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter celsiusTemperature :");
        String celsiusTemperature = sc.nextLine().trim();
        if(celsiusTemperature.isEmpty()){
            System.out.println("Please enter a valid celsius temperature");
        }

        double temperature = Double.parseDouble(celsiusTemperature);

        double  temperatureFahrenheit = (temperature * 9/5) + 32;
        System.out.println("The temperature is " + temperatureFahrenheit);

       sc.close();
    }
}