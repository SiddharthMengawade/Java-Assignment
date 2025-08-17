import java.util.*;

class PatternX
{
    public int A;
    public int B;

    public PatternX(int iNo1, int iNo2)
    {
        A = iNo1;
        B = iNo2;
    }

    public void Pattern()
    {
        char ch = 'A';
        for(int i = 1; i<=A; i++)
        {
            for(int j = 1; j<=B; j++)
            {
                System.out.print(ch+"\t");
            }
            System.out.println();
            ch++;
        }
    }
}
class program68
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number of rows:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the Number of coulmns:");
        int iValue2 = sc.nextInt();

        PatternX pobj = new PatternX(iValue1, iValue2);
        pobj.Pattern();
    }
}