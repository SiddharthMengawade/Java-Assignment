import java.util.*;

class program181
{
    static int iDigit = 0;
    static int iMin = 9;
    public static int Display(int iNo)
    {
        if(iNo!=0)
        {
            iDigit = iNo % 10;
            if(iDigit<iMin)
            {
                iMin = iDigit;
            }

            iNo = iNo / 10;

            Display(iNo);
        }
        return iMin;

    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue = sc.nextInt();

        int iRet = Display(iValue);

        System.out.println(iRet);
    }
}