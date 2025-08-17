import java.util.*;

class program55
{
    public int CountDiff(int iNo)
    {
        if(iNo<0)
        {
            iNo = -iNo;
        }

        int iDigit = 0;
        int EvenSum = 0;
        int OddSum = 0;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            if(iDigit % 2 ==0)
            {
                EvenSum = EvenSum + iDigit;
            }
            else
            {
                OddSum = OddSum + iDigit;
            }

            iNo = iNo / 10;
        }
        return EvenSum - OddSum;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue = sc.nextInt();

        program55 pobj = new program55();

        int iRet = pobj.CountDiff(iValue);

        System.out.println("Differnce is :"+iRet);
    }
}