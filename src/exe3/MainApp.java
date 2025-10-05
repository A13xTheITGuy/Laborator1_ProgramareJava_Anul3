package exe3;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.math.*;
public class MainApp {
    public static void PrimeNumber(int n)
    {
        Boolean prime = true;

        for(int d = 1; d <= n; d++)
            if(n%d == 0) {
                System.out.println(" | OUTPUT | Divizor gasit: " + d);
                prime = false;
            }

        if(!prime)
            System.out.println(" | OUTPUT | Numarul introdus de dvs. nu este prim!");
    }

    public static void main(String[] args) throws IOException, InputMismatchException, InputMismatchException, IllegalStateException  {
        Scanner sc = new Scanner(System.in);

        System.out.print(" | INPUT | Introduceti numarul natural ( n ) = ");
        int n = sc.nextInt();
        PrimeNumber(n);

        sc.close();
    }
}
