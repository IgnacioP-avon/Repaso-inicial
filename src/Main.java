import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        int[] num = new int[3];
        Scanner s = new Scanner(System.in);
        int tot = 0;
        for(int i=0;i<num.length; i++)
        {
            System.out.println("Ingrese un numero");
            num[i]= s.nextInt();
            tot = tot + num[i];

        }
        System.out.println("Este el total de los tres numero enteros= "+ tot);
    }
}