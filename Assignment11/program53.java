import java.util.*;

class RangeX
{
    public int A;

    public RangeX(int iNo)
    {
        A = iNo;
    }

    public int RangeCount()
    {
        int iDigit = 0;
        int iCnt = 0;

        while(A!=0)
        {
            if(A <0)
            {
                A = -A;
            }
            iDigit = A % 10;
            if(iDigit > 3 && iDigit < 7)
            {
                iCnt++;
            }
            A = A / 10;
        }
        return iCnt;
    }

}
class program53
{
    public  static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        RangeX obj = new RangeX(iValue);
        int iRet = obj.RangeCount();

        System.out.println("Range Count is :"+iRet);


    }
}