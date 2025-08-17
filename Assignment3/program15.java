import java.util.*;

class program15
{
    public static boolean Chkvowel(char ch)
    {
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'||
           ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')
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

        System.out.println("Enter the Character");
        char  cValue= sc.next().charAt(0);

        boolean bRet = Chkvowel(cValue);

        if(bRet == true)
        {
            System.out.println("It is vowel");
        }
        else
        {
            System.out.println("It is not vowel");
        }

    }
}