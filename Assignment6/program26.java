import java.util.*;

class program26
{
    public static void Number(int iNo)
    {
        if(iNo <=50)
        {
            System.out.println("Small");
        }
        else if(iNo>50 && iNo<=100)
        {
            System.out.println("Medium");
        }
        else
        {
            System.out.println("Large");
        }
    }
    public static void main (String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        Number(iValue);

    }
}