import java.util.*;

class program120
{
    public static void Display(char ch)
    {
        System.out.println("Decimal :" +(int)ch);
        System.out.println("HexaDecimal :"+Integer.toHexString((int)ch));
        System.out.println("Octal :" +Integer.toOctalString((int)ch));

    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the character:");
        char cValue = sc.next().charAt(0);

        Display(cValue);
    }
}