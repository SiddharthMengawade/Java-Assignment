import java.util.*;

class program23
{
    public static void Display(int iNo)
    {
        for(int i = -iNo; i<=iNo; i++)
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