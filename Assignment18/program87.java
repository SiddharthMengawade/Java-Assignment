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
                if(i<j)
                {
                    System.out.print("*\t");
                }
                else if(i>j)
                {
                    System.out.print("@\t");
                }
                else
                {
                    System.out.print("#\t");
                }
            }
            System.out.println();
        }
    

    }
}

class program87
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of row:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the size of coulmn:");
        int iValue2 = sc.nextInt();

        PatternX pobj = new PatternX(iValue1, iValue2);
        pobj.Pattern();
    }
}