import java.util.*;

class program118
{
    public static void Display(char ch)
    {
        if(ch >= 'A' && ch <= 'Z')
        {
            for(char ch1 = ch ; ch1<='Z'; ch1++)
            {
                System.out.println(ch1);
            }
        }
        else if(ch>='a' && ch<='z')
        {
            for(char ch1 = ch; ch1>='a'; ch1--)
            {
                System.out.println(ch1);
            }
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