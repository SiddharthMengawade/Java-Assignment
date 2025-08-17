import java.util.*;

class program112
{
    public static boolean ChkCapital(char ch)
    {
        if(ch>='A' && ch<='Z')
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public static  void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the character:");
        char cValue = sc.next().charAt(0);

        boolean bRet = ChkCapital(cValue);

        if(bRet == true)
        {
            System.out.println("It is capital character");
        }
        else
        {
            System.out.println("it is not capital chracter");
        }
    }
}