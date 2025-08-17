import java.util.*;

class program88
{
    public void Pattern(int row, int coulmn)
    {
        for(int i = 1; i<=row; i++)
        {
            for(int j =coulmn; j>=1; j--)
            {
                if(i==1||i==row||j==1||j==coulmn||i==j)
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

        System.out.println("Enter the size of row:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the size of coulmn:");
        int iValue2 = sc.nextInt();

        program88 pobj = new program88();
        pobj.Pattern(iValue1, iValue2);
    }
}