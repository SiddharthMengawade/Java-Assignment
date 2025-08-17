import java.util.*;

class program35
{
    public static int FactorialDiff(int iNo)
    {
        if(iNo<=0)
        {
            iNo = -iNo;
        }
        int iFact = 1;
        int iNonFact = 1;

        for(int i =1; i<=iNo; i++)
        {
            if(i % 2 ==0)
            {
                iFact = iFact * i;
            }
            else
            {
                iNonFact = iNonFact * i;
            }
        }
        return iFact - iNonFact;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int iValue = sc.nextInt();

        int iRet = FactorialDiff(iValue);

        System.out.println("Factorial Difference is :"+iRet);
    }
}