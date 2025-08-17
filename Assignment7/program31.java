import java.util.*;

class program31
{
    public static void Display(int iNo)
    {
        if(iNo<=0)
        {
            iNo = -iNo;
        }
        for(int i = 1; i<=iNo; i++)
        {
            System.out.print("*\t");
        }
        for(int i = 1; i<=iNo; i++)
        {
            System.out.print("#\t");
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int iValue = sc.nextInt();

        Display(iValue);
    }
}