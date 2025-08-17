import java.util.*;

class program56
{
    public static void Pattern(int iNo)
    {
        char ch = 'A';
        for(int i = 1; i<=iNo; i++)
        {
            System.out.print(ch+"\t");
            ch++;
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