package exe2;

import java.io.*;
public class MainApp {

    public static int ArraySum(int[] array, int dim) {
        int sum = 0;

        for(int i = 0; i < dim; i++)    sum+=array[i];

        return sum;
    }
    public static float ArrayArithmeticAvg(int[] array, int dim) {
        int sum = 0;
        for(int i = 0; i < dim; i++)    sum+=array[i];

        return (float)sum/dim;
    }

    public static int ArrayMinValue(int[] array, int dim) {
        int min = array[0];

        for(int i = 0; i < dim; i++)
            if(array[i] < min)  min = array[i];

        return min;
    }

    public static int ArrayMaxValue(int[] array, int dim) {
        int max = -1;

        for(int i = 0; i < dim; i++)
            if(array[i] > max)  max = array[i];

        return max;
    }
    public static void main(String[] args) throws IOException, NumberFormatException{
        String inputFileName = "src\\exe2\\in.txt";
        String outputFileName = "src\\exe2\\out.txt";
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream((inputFileName))));
        String line;

        int[] array = new int[256];
        int listIndex = 0;

        while((line = br.readLine()) != null)
        {
            array[listIndex++] = Integer.parseInt(line);
            System.out.println(" | OUTPUT | Numarul " + listIndex + " din fisierul de intrare este: " + array[listIndex - 1]);
        }

        if(listIndex>0)
        {
            PrintStream ps = new PrintStream(outputFileName);

            System.out.println("\n | OUTPUT | Sum: " + ArraySum(array, listIndex));
            System.out.println(" | OUTPUT | Avg: " + ArrayArithmeticAvg(array, listIndex));
            System.out.println(" | OUTPUT | Min: " + ArrayMinValue(array, listIndex));
            System.out.println(" | OUTPUT | Max: " + ArrayMaxValue(array, listIndex));

            ps.println("\n | OUTPUT | Sum: " + ArraySum(array, listIndex));
            ps.println(" | OUTPUT | Avg: " + ArrayArithmeticAvg(array, listIndex));
            ps.println(" | OUTPUT | Min: " + ArrayMinValue(array, listIndex));
            ps.println(" | OUTPUT | Max: " + ArrayMaxValue(array, listIndex));

            ps.close();
        }

        br.close();
    }
}
