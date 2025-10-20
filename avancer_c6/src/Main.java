//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Liste des nombres de 1 à 10 :");

        for(int i=1;i<=10;i++)
        {
            if(i%2==0)
             {
            System.out.println(i+ "odd ");
             }
       else
             {
            System.out.println(i+ "even ");
             }
        }

    }
}