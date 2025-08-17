import java.util.*;

class program25
{
    public static void MultipleDisplay(int iNo)
    {
        int iMult = 0;
        for(int i = 1; i<=5; i++)
        {
            iMult =  iNo * i;
            System.out.println(iMult);
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        MultipleDisplay(iValue);
    }
}