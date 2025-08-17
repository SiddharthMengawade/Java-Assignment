import java.util.*;

class program57
{
    public static void Pattern(int iNo)
    {
        for(int i = iNo; i>=1; i--)
        {
            System.out.print(i+"\t#\t");
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue = sc.nextInt();

        Pattern(iValue);
    }
}