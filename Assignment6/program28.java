import java.util.*;

class program28
{
    public static int Factorial(int iNo)
    {
        if(iNo<=0)
        {
            iNo = -iNo;
        }
        int iMult = 1;
        for(int i = 1; i<=iNo; i++)
        {
            iMult = iMult * i;
        }
        return iMult;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        int iRet = Factorial(iValue);

        System.out.println(iRet);
    }
}