import java.util.*;

class program47
{
    public boolean ChkZero(int iNo)
    {
        int iDigit = 0;
        if(iNo<0)
        {
            iNo = -iNo;

        }
        boolean bflag = false;

        while(iNo != 0)
        {
            iDigit = iNo % 10;

            if(iDigit == 0)
            {
                bflag = true;
            }
            iNo = iNo / 10;
        }
        return bflag;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue = sc.nextInt();

        program47 pobj  = new program47();

        boolean bRet = pobj.ChkZero(iValue);

        if(bRet == true)
        {
            System.out.println("It contains Zero");
        }
        else
        {
            System.out.println("It Not Contains Zero");
        }
    }
}