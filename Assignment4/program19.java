import java.util.*;

class program19
{
    public static int SumNonFact(int iNo)
    {
        int iSum = 0;
        for(int i = 1; i<=iNo; i++)
        {
            if(iNo % i != 0)
            {
                iSum = iSum + i;
            }
        }
        return iSum;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        int iRet = SumNonFact(iValue);

        System.out.println(iRet);
    }
}