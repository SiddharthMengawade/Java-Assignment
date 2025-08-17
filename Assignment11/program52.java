import java.util.*;

class OddX
{
    public int A;

    public  OddX(int iNo)
    {
        A = iNo;
    }

    public int CountOdd()
    {
        if(A < 0)
        {
            A = -A;
        }
       
        int iDigit = 0;
        int iCnt = 0;

        while(A != 0)
        {
            iDigit = A % 10;
            if(iDigit % 2 !=0)
            {
                iCnt++;
            }
            A = A / 10;
        }
           return iCnt;
    }
 

}
class program52
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        OddX obj = new OddX(iValue);

        int iRet = obj.CountOdd();

        System.out.println("Odd count is :"+iRet);


    }
}