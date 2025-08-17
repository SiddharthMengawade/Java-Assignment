import java.util.*;

class program13
{
    public static void DisplayEvenFactor(int iNo)
    {
        if(iNo<=0)
        {
            System.exit(0);
        }

        for(int i = 1; i<=iNo/2; i++)
        {
            if(i % 2 == 0 && iNo % i ==0)
            {
                System.out.println(i);
            }
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        DisplayEvenFactor(iValue);
    }
}