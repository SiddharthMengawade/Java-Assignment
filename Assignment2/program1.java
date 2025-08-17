import java.util.*;

class program1
{
    public static void Display(int iNo)
    {
        if(iNo<0)
        {
            iNo = -iNo;
        }

        int iCnt = 1;
        while(iCnt<=iNo)
        {
            System.out.print("*\t");
            iCnt++;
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