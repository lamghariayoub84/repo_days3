
        public class Main {
            public static void main(String[] args) {
                int n1 = 0, n2 = 1;
                int n3;

                System.out.println("The first 10 numbers of the Fibonacci series:");

                System.out.print(n1 + " " + n2 + " ");

                for (int i = 3; i <= 10; i++) {
                    n3 = n1 + n2;
                    System.out.print(n3 + " ");
                    n1 = n2;
                    n2 = n3;
                }
            }
        }


