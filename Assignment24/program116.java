import java.util.*;

class program116
{
    public static void DisplayASCII()
    {
        char ch = '\0';

        System.out.println("character Decimal Hexadecimal Octal");

        for(int i = 0; i<=255; i++)
        {
            System.out.println("The ASCII value of" +(char)i+"="+(int)i+"="+Integer.toHexString((int)i)+"="+Integer.toOctalString(int)i);

        }
    }
    public static void main(String Arg[])
    {
        DisplayASCII();
    }
}