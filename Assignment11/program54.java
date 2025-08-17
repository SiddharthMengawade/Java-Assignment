import java.util.*;

class MultiplyX
{
    public int A;

    public MultiplyX(int iNo)
    {
        A = iNo;

    }

    public int MultDigit()
    {
        if(A < 0)
        {
            A = -A;
        }

        int iDigit = 0;
        int iMult = 1;

        while(A !=0)
        {
            iDigit = A % 10;
            if(iDigit != 0)
            {
                 iMult = iMult * iDigit;

            }
           
            A = A / 10;
        }
        return iMult;
    }

}
class program54
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue = sc.nextInt();

        MultiplyX obj = new MultiplyX(iValue);

        int iRet = obj.MultDigit();

        System.out.println("Multiplication of digits is :"+iRet);
    }
}