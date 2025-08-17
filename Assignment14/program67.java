import java.util.*;

class program67
{
    public void Pattern(int iNo1, int iNo2)
    {
        for(int i = 1; i<=iNo1; i++)
        {
            char ch = 'a';
            char ch1 = 'A';
            for(int j = 1; j<=iNo2; j++)
            {
                if(i % 2 == 0)
                {
                    System.out.print(ch+"\t");
                    ch++;
                }
                else
                {
                    System.out.print(ch1+"\t");
                    ch1++;
                }
            }
            System.out.println();
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number of rows:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the Number of coulmns:");
        int iValue2 = sc.nextInt();

        program67 pobj = new program67();
        pobj.Pattern(iValue1, iValue2);
    }
}