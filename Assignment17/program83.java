import java.util.*;

class program83
{
    public void Pattern(int row, int coulmn)
    {
        for(int i = 1; i<=row; i++)
        {
            for(int j = 1; j<=coulmn; j++)
            {
                if(i>j)
                {
                    System.out.print("#\t");
                }
                else if(i<j)
                {
                    System.out.print("*\t");
                }
                else
                {
                    System.out.print("$\t");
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

        program83 pobj = new program83();
        pobj.Pattern(iValue1, iValue2);
    }
}