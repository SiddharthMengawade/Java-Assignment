import java.util.*;

class program33
{
    public static int EvenFactorial(int iNo)
    {
        if(iNo<=0)
        {
            iNo = -iNo;
        }
        int iMult = 1;
        for(int i = 1; i<=iNo; i++)
        {
            if(i % 2 == 0)
            {
                iMult = iMult * i;
            }
        }
        return iMult;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue = sc.nextInt();

        int iRet = EvenFactorial(iValue);

        System.out.println("Even Factorial of number is :"+iRet);
    }
}