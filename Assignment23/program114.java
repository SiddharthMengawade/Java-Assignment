import java.util.*;

class program114
{
    public static boolean ChkSmall(char ch)
    {
        if(ch>='a' && ch<='z')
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

        boolean bRet = ChkSmall(cValue);

        if(bRet == true)
        {
            System.out.println("It is small case character");
        }
        else
        {
            System.out.println("It is not small case character");
        }
    }
}