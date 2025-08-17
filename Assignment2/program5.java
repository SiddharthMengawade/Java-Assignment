import java.util.*;

class program5
{
    public static boolean ChkEven(int iNo)
    {
        if(iNo % 2 == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        boolean bRet = ChkEven(iValue);

        if(bRet == true)
        {
            System.out.println("Number is even");
        }
        else
        {
            System.out.println("Number is not even");
        }
    }
}