import java.util.*;

class program51
{
    public static int CountEven(int iNo)
    {
        if(iNo<0)
        {
            iNo = -iNo;
        }

        int iDigit = 0;
        int iCnt = 0;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            if(iDigit % 2 == 0)
            {
                iCnt++;
            }
            iNo = iNo / 10;
        }
        return iCnt;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        int iRet = CountEven(iValue);

        System.out.println("Even Digit Count is "+iRet);
    }
}