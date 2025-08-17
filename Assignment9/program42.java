import java.util.*;

class program42
{
    public static void RangeDisplayEven(int iNo1, int iNo2)
    {
        if(iNo1>iNo2)
        {
            System.out.println("Invalid Range");
        }
        for(int i = iNo1; i<=iNo2; i++)
        {
            if(i % 2 == 0)
            {
                System.out.println(i);
            }
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Starting Number :");
        int iValue1 = sc.nextInt();

        System.out.println("Enter Ending number :");
        int iValue2 = sc.nextInt();

        RangeDisplayEven(iValue1, iValue2);
    }
}