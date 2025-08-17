import java.util.*;

class program50
{
    public int Count(int iNo)
    {
        int iDigit = 0;
        int iCnt = 0;

        if(iNo<0)
        {
            iNo = -iNo;
        }

        while(iNo!=0)
        {
            iDigit = iNo % 10;
            if(iDigit<6)
            {
                iCnt++;
            }
            iNo = iNo / 10;
        }
        return iCnt;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int iValue = sc.nextInt();

        program50 pobj = new program50();

        int iRet = pobj.Count(iValue);

        System.out.println(iRet);
    }
}