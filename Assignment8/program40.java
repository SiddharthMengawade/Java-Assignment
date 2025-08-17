import java.util.*;

class program40
{
    public static double SquareMeter(int iValue)
    {
        // 1 square feet = 0.0929

        double SquareMeter = iValue * 0.0929;

        return SquareMeter;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Area in square feet:");
        int iValue = sc.nextInt();

        double dRet = SquareMeter(iValue);

        System.out.println(dRet);

    }
}