import java.util.*;

class program22
{
    public static void Display(int iNo)
    {
        for(int i = 1; i<=iNo; i++)
        {
            System.out.println(i);
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        Display(iValue);

    }
}