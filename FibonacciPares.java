import java.util.Scanner;

public class FibonacciPares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Cantidad de términos (N >= 2): ");
        int n = sc.nextInt();
        
        if (n < 2) {
            System.out.println("N debe ser mayor o igual a 2.");
        } else {
            int a = 0;
            int b = 1;
            int sumaPares = 0;
            
            System.out.print("Serie: ");
            for (int i = 1; i <= n; i++) {
                System.out.print(a + " ");
                
                if (a % 2 == 0) {
                    sumaPares += a;
                }
                
                int siguiente = a + b;
                a = b;
                b = siguiente;
            }
            
            System.out.println("\nSuma de términos pares: " + sumaPares);
        }
        
        sc.close();
    }
}