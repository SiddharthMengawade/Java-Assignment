import java.util.*;

class program117
{
    public static void Display(char ch)
    {
        int ascii;
        ascii = ch;
        if(ch>='A' && ch<='Z')
        {
            ascii = ascii + 32;
            ch = (char)ascii;
            System.out.println(ch);
        }
        else if(ch>='a' && ch<='z')
        {
            ascii = ascii - 32;
            ch = (char)ascii;
            System.out.println(ch);

        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the character:");
        char cValue = sc.next().charAt(0);

        Display(cValue);
    }
}