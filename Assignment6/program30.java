import java.util.*;

class program30
{
    public static void TableRev(int iNo)
    {
        int iMult = 0;
        if(iNo<=0)
        {
            iNo = -iNo;
        }

        for(int i = 10; i>=1; i--)
        {
            iMult = iNo * i;
            System.out.println(iMult);
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        TableRev(iValue);
    }
}