import java.util.*;

class program113
{
    public static boolean ChkDigit(char ch)
    {
        if(ch>='0' && ch<='9')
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

        System.out.println("Enter the character:");
        char cValue = sc.next().charAt(0);

        boolean bRet = ChkDigit(cValue);

        if(bRet == true)
        {
            System.out.println("It is digit");
        }
        else
        {
            System.out.println("It is not digit");
        }
    }
}