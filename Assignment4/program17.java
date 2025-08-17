import java.util.*;

class program17
{
    public static void FactRev(int iNo)
    {
        for(int i = iNo/2; i>=1; i--)
        {
            if(iNo % i == 0)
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

        FactRev(iValue);
    }
}