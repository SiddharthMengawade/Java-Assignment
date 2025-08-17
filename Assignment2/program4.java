import java.util.*;

class program4
{
    public static void Display(int iNo1, int iNo2)
    {
        for(int i = 1; i<=iNo2; i++)
        {
            System.out.println(iNo1);
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the First number :");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the Second Number :");
        int iValue2 = sc.nextInt();


        Display(iValue1, iValue2);
    }
}