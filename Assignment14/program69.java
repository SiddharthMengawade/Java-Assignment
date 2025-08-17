import java.util.*;

class program69
{
    public static void Pattern(int iNo1, int iNo2)
    {
        for(int i = iNo1; i>=1; i--)
        {
            for(int j = 1; j<=iNo2; j++)
            {
                System.out.print(i+"\t");
            }
            System.out.println();
        }

        
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number of rows:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the number of coulmns:");
        int iValue2 = sc.nextInt();

        Pattern(iValue1, iValue2);
    }
}