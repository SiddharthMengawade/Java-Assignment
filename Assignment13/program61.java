import java.util.*;

class program61
{
    public static void Pattern(int iNo1, int iNo2)
    {
        for(int i = 1; i<=iNo1; i++)
        {
            for(int j = 1; j<=iNo2; j++)
            {
                System.out.print("*\t");
            }
            System.out.println();
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the number of column:");
        int iValue2 = sc.nextInt();

        Pattern(iValue1, iValue2);
    }
}