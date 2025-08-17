import java.util.*;

class program63
{
    public void Pattern(int iNo1 , int iNo2)
    {
        for(int i = 1; i<=iNo1; i++)
        {
            for(int j = iNo2; j>=1; j--)
            {
                System.out.print(j+"\t");
            }
            System.out.println();
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the number of column:");
        int iValue2 = sc.nextInt();

        program63 pobj = new program63();

        pobj.Pattern(iValue1, iValue2);
    }
}