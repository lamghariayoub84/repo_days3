//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("la somme des carrés des nombres de 1 à 5");
        int i=1;
        int sum=0;
        while (i <= 5) {
             sum+=i*i;
            i++;
            System.out.println(sum);
        }
    }
}