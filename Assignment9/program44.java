import java.util.*;

class program44
{
    public int RangeSumEven(int iNo1, int iNo2)
    {
        int iSum = 0;
        if(iNo1>iNo2)
        {
            System.out.println("Invalid range");
            System.exit(0);
        }
        else if(iNo1<=0)
        {
            System.out.println("invalid range");
            System.exit(0);
        }
        else
        {

        for(int i = iNo1; i<=iNo2; i++)
        {
            if(i % 2 == 0)
            {
                iSum = iSum + i;
            }
        }
       
        }
         return iSum;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Starting number :");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the Ending Number");
        int iValue2 = sc.nextInt();

        program44 pobj = new program44();

        int iRet = pobj.RangeSumEven(iValue1, iValue2);

        System.out.println("Addition is :"+iRet);
    }
}