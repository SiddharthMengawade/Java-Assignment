import java.util.*;

class program111
{
    public static boolean ChkAlpha(char ch)
    {
    
        if((ch >= 'A' && ch <= 'Z') || (ch >='a' && ch<='z'))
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

        boolean bRet = ChkAlpha(cValue);

        if(bRet == true)
        {
            System.out.println("It is character");
        }
        else
        {
            System.out.println("It is not character");
        }
    }
}