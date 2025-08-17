import java.util.*;

class PatternX
{
    public int A;

    public PatternX(int iNo)
    {
        A = iNo;
    }

    public void Pattern()
    {
        int iMult = 0;
        for(int i = 1; i<=A; i++)
        {
            iMult = i * 2;
            System.out.print(iMult+"\t");
        }
    }
}
class program60
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        PatternX pobj = new PatternX(iValue);
        pobj.Pattern();

    }
}