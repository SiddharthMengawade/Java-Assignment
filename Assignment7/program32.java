import java.util.*;

class program32
{
    public static int DollerToINR(int iNo)
    {
        int USD = 70;
        int IND = 0;

        IND = USD * iNo;

        return IND;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number of USD:");
        int iValue = sc.nextInt();

        int iRet = DollerToINR(iValue);

        System.out.println("Value in INR is :"+iRet);
    }
}