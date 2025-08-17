import java.util.*;

class PatternX
{
    public int row;
    public int coulmn;

    public PatternX(int iNo1, int iNo2)
    {
        row = iNo1;
        coulmn = iNo2;
    }

    public void Pattern()
    {
        for(int i = 1; i<=row; i++)
        {
            for(int j = coulmn; j>=1; j--)
            {
                if(i==1||i==row||j==1||j==coulmn||i==j)
                {
                    System.out.print("*\t");
                }
                else if(i<j)
                {
                    System.out.print("#\t");
                }
                else
                {
                    System.out.print("$\t");
                }

            }
            System.out.println();
            System.out.println();
        }
    }
}
class program89
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the number of coulmns:");
        int iValue2 = sc.nextInt();

        PatternX pobj = new PatternX(iValue1, iValue2);
        pobj.Pattern();
    }
}