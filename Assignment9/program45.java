import java.util.*;

class program45
{
    public void RangeDisplayRev(int iNo1, int iNo2)
    {
        if(iNo1>iNo2)
        {
            System.out.println("Invalid Range");

        }
        else
        {
            for(int i = iNo2; i >= iNo1; i--)
            {
                System.out.println(i);
            }
        }    
        

    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Starting number:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the Ending Number:");
        int iValue2 = sc.nextInt();

        program45 pobj = new program45();

        pobj.RangeDisplayRev(iValue1, iValue2);
    }
}