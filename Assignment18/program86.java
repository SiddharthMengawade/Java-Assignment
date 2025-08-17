import java.util.*;

class program86
{
    public static void Pattern(int row , int coulmn)
    {
        for(int i =1; i<=row; i++)
        {
            for(int j = coulmn; j>=1; j--)
            {
                if(i==j)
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

        System.out.println("Enter the number of  coulmns:");
        int iValue2 = sc.nextInt();

        Pattern(iValue1, iValue2);
    }
}