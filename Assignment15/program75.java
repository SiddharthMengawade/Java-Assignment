import java.util.*;

class program75
{
    public void Pattern(int iNo1, int iNo2)
    {
        for(int i = 1; i<=iNo1; i++)
        {
            int iNo = i;
            for(int j = 1; j<=iNo2; j++)
            {
                System.out.print(iNo+"\t");
                iNo++;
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

        program75 pobj = new program75();
        pobj.Pattern(iValue1, iValue2);
    }
}