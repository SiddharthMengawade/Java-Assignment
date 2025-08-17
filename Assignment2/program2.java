import java.util.*;

class program2
{
    public static void Display(int iNo)
    {
        if(iNo<0)
        {
            iNo = -iNo;
        }

        int iCnt = 1;
        while(iNo >=iCnt)
        {
            System.out.print("*\t");
            iNo--;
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