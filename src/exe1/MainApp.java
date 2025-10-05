package exe1;

import java.util.*;
public class MainApp {
    public static int CalcArieDreptunghi(int L, int l)
    {
        return L * l;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print(" | INPUT | Introduceti lungimea dreptunghiului ( L ) = ");
        int L = sc.nextInt();

        System.out.print(" | INPUT | Introduceti latimea dreptunghiului ( l ) = ");
        int l = sc.nextInt();

        int arie = CalcArieDreptunghi(L, l);

        System.out.println(" | OUTPUT | Aria dreptunghiului este: " + arie);

        sc.close();
    }
}
