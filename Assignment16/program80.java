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
            int No = 1;
            for(int j = 1; j<=coulmn; j++)
            {
                if(i==1 || i ==row || j==1 || j==coulmn)
                {
                    System.out.print(No+"\t");
                   
                }
                else
                {
                    System.out.print("*\t");
                }
                 No++;
            }
            System.out.println();
        }
    }
}
class program80
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the rows size:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the coulmn size:");
        int iValue2 = sc.nextInt();

        PatternX pobj = new PatternX(iValue1, iValue2);
        pobj.Pattern();
    }
}