import java.util.*;

class program24
{
    public static void OddDisplay(int iNo)
    {
        for(int i = 1; i<=iNo; i++)
        {
            if(i % 2 != 0)
            {
                System.out.println(i);
            }
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number :");
        int iValue = sc.nextInt();

        OddDisplay(iValue);
    }
}