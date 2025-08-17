import java.util.*;

class program73
{
    public static void Pattern(int iNo1, int iNo2)
    {
        for(int i = 1; i<=iNo1; i++)
        {
            int no = 1;
            char ch = 'a';
            for(int j = 1; j<=iNo2; j++)
            {
                if(i%2 != 0)
                {
                    System.out.print(ch+"\t");
                    ch++;
                }
                else
                {
                    System.out.print(no+"\t");
                    no++;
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

        Pattern(iValue1, iValue2);
    }
}