package exe5;

import java.util.Random;
public class MainApp {
    public static boolean FibonacciSeriesChecker(int n)
    {
        int nr1 = 0, nr2 = 1;
        int currentNr;
        do
        {
            currentNr = nr1 + nr2;
            nr1 = nr2;
            nr2 = currentNr;

            if(currentNr == n)
                return true;
        } while (currentNr<n);

        return false;
    }
    public static void main(String[] args) throws IllegalArgumentException {
        Random rand = new Random();

        int randNr = rand.nextInt(0, 21);
        System.out.println(" | OUTPUT | Numarul generat aleatoriu intre 0 si 20 este: " + randNr);

        System.out.print(" | OUTPUT | Numarul generat " + randNr + " ");
        if(FibonacciSeriesChecker(randNr))
            System.out.println("apartine sirului Fibonacci.");
        else
            System.out.println("nu apartine sirului Fibonacci.");
    }
}
