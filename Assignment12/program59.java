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
        for(int i = 1; i<=A; i++)
        {
            System.out.print("#\t"+i+"\t*\t");
        }
    }
}
class program59
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue = sc.nextInt();

        PatternX obj = new PatternX(iValue);

        obj.Pattern();
    }

}