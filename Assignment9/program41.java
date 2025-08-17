import java.util.*;

class program41
{
    public static void RangeDisplay(int iNo1, int iNo2)
    {
        if(iNo1>iNo2)
        {
            System.out.println("Invalid Range");
        }
        for(int i = iNo1; i<=iNo2; i++)
        {
            System.out.println(i);
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Starting Number :");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the Ending Number :");
        int iValue2 = sc.nextInt();

        RangeDisplay(iValue1, iValue2);


    }
}