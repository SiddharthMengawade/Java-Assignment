import java.util.*;

class program12
{
    public static void DisplayFactor(int iNo)
    {
        for(int i = 1; i<=iNo/2; i++)
        {
            if(iNo % i ==0) 
            {
                System.out.println(i);
            }
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        DisplayFactor(iValue);
    }
}