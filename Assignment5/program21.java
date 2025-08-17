import java.util.*;

class program21
{
    public static void Pattern(int iNo)
    {
        if(iNo<=0)
        {
            iNo = -iNo;
        }
        for(int i = 1; i<=iNo; i++)
        {
            System.out.print("$\t*\t");
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        Pattern(iValue);

    }
}