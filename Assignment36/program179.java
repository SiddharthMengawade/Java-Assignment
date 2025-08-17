import java.util.*;

class program179
{
    static int iDigit = 0;
    static int iMax = 0;
    public static int Display(int iNo)
    {
        if(iNo!=0)
        {
            iDigit = iNo % 10;
            if(iDigit>iMax)
            {
                iMax = iDigit;
            }
            iNo = iNo / 10;

            Display(iNo);

        }
        return iMax;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue1 = sc.nextInt();

        int iRet = Display(iValue1);

        System.out.println(iRet);

    }
}