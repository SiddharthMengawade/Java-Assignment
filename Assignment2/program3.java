import java.util.*;

class program3
{
    public static void Display(int iNo)
    {
        if(iNo>10)
        {
            System.out.println("Hello");
        }
        else
        {
            System.out.println("Demo");
        }
    }
    public static void main(String Arg[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the number :");
        int iValue = sobj.nextInt();

        Display(iValue);
    }
}