import java.util.*;

class program77
{
    public void Pattern(int iNo1, int iNo2)
    {
        for(int i = 1; i<=iNo1; i++)
        {
            for(int j = iNo2; j>=1; j--)
            {
                if(i>j)
                {
                    System.out.print("#\t");
                }
                else 
                {
                    System.out.print("*\t");
                }
            }
            System.out.println();
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the number of coulmns:");
        int iValue2 = sc.nextInt();

        program77 pobj = new program77();
        pobj.Pattern(iValue1, iValue2);
    }
}