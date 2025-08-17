import java.util.*;

class program14
{
    public static void DisplayConvert(char str)
    {
        int ascii;
        ascii = str;
        if(str >= 'a' && str <= 'z')
        {
            ascii = ascii - 32;
            str = (char)ascii;
            System.out.println(str);
        }
        else if(str>='A' && str<='Z')
        {
            ascii = ascii + 32;
            str = (char)ascii;
            System.out.println(str);
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Character :");
        char ch = sc.next().charAt(5);

        DisplayConvert(ch);
    }
}