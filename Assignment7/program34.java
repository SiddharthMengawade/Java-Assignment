import java.util.*;

class program34
{
    public static int OddFactorial(int iNo)
    {
        if(iNo<=0)
        {
            iNo = -iNo;
        }
        int iMult = 1;
        for(int i = 1; i<=iNo; i++)
        {
            if(i % 2 != 0)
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

        int iRet = OddFactorial(iValue);

        System.out.println("Odd Factorial of number is:"+iRet);

    }

}