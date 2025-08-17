import java.util.*;

class program119
{
    public static boolean ChkSpecial(char ch)
    {
        if(ch=='!' || ch=='@' || ch=='#' || ch=='$' || ch=='%' || ch=='^' || ch=='&' || ch=='*')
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

        boolean bRet = ChkSpecial(cValue);

        if(bRet == true)
        {
            System.out.println("It is special character");
        }
        else
        {
            System.out.println("It is not special character");
        }
    }
}