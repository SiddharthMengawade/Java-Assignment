import java.util.*;

class program82
{
    public void Pattern(int row, int coulmn)
    {
        for(int i = 1; i<=row; i++)
        {
            for(int j = 1; j<=coulmn; j++)
            {
                System.out.print("*\t");
            }
            coulmn--;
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

        program82 pobj = new program82();
        pobj.Pattern(iValue1, iValue2);
    }
}