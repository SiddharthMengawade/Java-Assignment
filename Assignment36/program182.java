import java.util.*;

class program182
{
    static int iDigit = 0;
    static int iRev = 0;
    public static int Display(int iNo)
    {
        if(iNo!=0)
        {
            iDigit = iNo % 10;
            iRev = (iRev * 10) +iDigit;

            iNo = iNo / 10;

            Display(iNo);
        }
        return iRev;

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