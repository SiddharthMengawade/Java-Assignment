import java.util.*;

class program43
{
    public static int RangeSum(int iNo1, int iNo2)
    {
        int iSum = 0;
        if(iNo1>iNo2)
        {
            System.out.println("Invalid range");
            System.exit(0);

        }
        else if(iNo1<=0)
        {
            System.out.println("Invalid Range");
            System.exit(0);
        }

        for(int i = iNo1; i<=iNo2; i++)
        {
            iSum = iSum + i;
        }
        return iSum;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Statrting  Number :");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the Ending Number :");
        int iValue2 = sc.nextInt();

        int iRet = RangeSum(iValue1, iValue2);

        System.out.println(iRet);
    }
}