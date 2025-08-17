import java.util.*;

class program4
{
    public static boolean  Check(int iNo)
    {
       // boolean b1 = true;
       // boolean b2 = false;

        if(iNo % 5 == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public static void main(String Arg[])
    {
        Scanner sobj = new Scanner(System.in);

       //int iValue = 0;

        System.out.println("Enter the Number :");
        int iValue = sobj.nextInt();

        if(iValue == 0)
        {
            System.out.println("Enter the number greater than 0");
            System.exit(0);
        }

       boolean bRet = Check(iValue);

        if(bRet == true)
        {
            System.out.println("Divisible by 5");
        }
        else
        {
            System.out.println("Not Divisible 5");
        }    
    }
}