import java.util.*;

class program84
{
    public void Pattern(int row, int coulmn)
    {
        for(int i = 1; i<=row; i++)
        {
            for(int j = 1; j<=coulmn; j++)
            {
                if(i==1|| i==row|| j==1|| j==coulmn|| i==j)
                {
                    System.out.print("*\t");
                }
                else
                {
                    System.out.print("\t");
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

        program84 pobj = new program84();
        pobj.Pattern(iValue1, iValue2);

    }
}