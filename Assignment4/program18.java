import java.util.*;

class program18
{
    public static void NonFact(int iNo)
    {
        for(int i = 1; i<=iNo; i++)
        {
            if(iNo % i != 0)
            {
                System.out.println(i);
            }
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number: ");
        int iValue = sc.nextInt();

        NonFact(iValue);
    }
}