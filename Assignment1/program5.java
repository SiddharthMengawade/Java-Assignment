import java.util.*;

class program5
{
    public static void Display(int iNo)
    {
        int i = 0;
        for(i = 1; i<=iNo; i++)
        {
            System.out.print("*\t");
        }
    }
    public static void main(String Arg[])
    {
        Scanner sobj = new Scanner(System.in);
      
        System.out.println("Enter the Number :");
        int iValue = sobj.nextInt();

        Display(iValue);
    }
}