import java.util.*;

class program48
{
    public static int CountTwo(int iNo)
    {
        int iDigit = 0;
        int iCnt = 0;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            if(iDigit == 2)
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

        System.out.println("Enter the Number");
        int iValue = sc.nextInt();

        int iRet = CountTwo(iValue);

        System.out.println(iRet);
    }
}