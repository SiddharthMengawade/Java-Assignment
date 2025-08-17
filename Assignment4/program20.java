import java.util.*;

class program20
{
    public static int FactDiff(int iNo)
    {
        int FactSum = 0, NonFact = 0;
        for(int i = 1; i<=iNo/2; i++)
        {
            if(iNo % i == 0)
            {
                FactSum = FactSum + i;
                
            }
        }
        for(int i = 1; i<=iNo; i++)
        {
            if(iNo % i != 0)
            {
                NonFact = NonFact + i;
                
            }
        }
        return FactSum - NonFact;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        int iRet = FactDiff(iValue);

        System.out.println(iRet);

    }
}