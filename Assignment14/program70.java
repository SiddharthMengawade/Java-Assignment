import java.util.*;

class program70
{
    public void Pattern(int iNo1, int iNo2)
    {
        int no = 1;
        for(int i = 1; i<=iNo1; i++)
        {
            for(int j = 1; j<=iNo2; j++)
            {
                System.out.print(no+"\t");
                no++;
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

      program70 pobj = new program70();
      pobj.Pattern(iValue1, iValue2);
   }

}