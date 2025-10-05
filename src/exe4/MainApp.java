package exe4;

import java.util.Random;
public class MainApp {
    public static int cmmdc(int nr1, int nr2)
    {
        while(nr2 != 0) {
            int r = nr1 % nr2;
            nr1 = nr2;
            nr2 = r;
        }

        return nr1;
    }
    public static void main(String[] args) throws IllegalArgumentException {
        Random rand = new Random();

        int randNr1 = rand.nextInt(31);
        System.out.println(" | OUTPUT | Numarul 1 generat aleatoriu pana la 30 este: " + randNr1);
        int randNr2 = rand.nextInt(31);
        System.out.println(" | OUTPUT | Numarul 2 generat aleatoriu pana la 30 este: " + randNr2);

        System.out.println(" | OUTPUT | Cmmdc: " + cmmdc(randNr1, randNr2));
    }
}
