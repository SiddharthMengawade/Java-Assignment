import java.util.*;

class program174
{
    static int iFact = 1;
    public static int Display(int iNo1, int iNo2)
    {
        if(iNo2<=iNo1)
        {
            iFact = iFact * iNo2;

            Display(iNo1,iNo2+1);
        }
        return iFact;

    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int iValue = sc.nextInt();

        int iRet = Display(iValue,1);

        System.out.println(iRet);
    }
}