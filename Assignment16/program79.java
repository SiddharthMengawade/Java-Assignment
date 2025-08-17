import java.util.*;

class program79
{
    public static void Pattern(int iNo1 ,int iNo2)
    {
        for(int i = 1; i<=iNo1; i++)
        {
            for(int j = 1; j<=iNo2; j++)
            {
                if((i==1|| i==iNo1) || (j==1 || j==iNo2))
                {
                    System.out.print("*\t");
                }
                else
                {
                    System.out.print("@\t");
                }
            }
            System.out.println();
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the row size:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the coulmn size:");
        int iValue2 = sc.nextInt();

        Pattern(iValue1, iValue2);
    }
}