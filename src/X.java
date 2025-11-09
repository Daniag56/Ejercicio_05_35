import java.util.Scanner;

public class X {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            int altura;

            do {
                System.out.println("Ingrese un numero impar mayor que 3: ");
                altura = sc.nextInt();
            } while ((altura % 2 == 0) || (altura < 3));

            for (int i = 0; i < altura; i++) {
                for (int j = 0; j < altura; j++) {
                    if (j == i || j == altura - i - 1) {
                        System.out.print("*");
                    }else{
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
    }
}
