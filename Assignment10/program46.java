import java.util.*;

class program46
{
    public void DisplayDigit(int iNo)
    {
        int iDigit = 0;
        if(iNo<0)
        {
            iNo = -iNo;
        }

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            System.out.println(iDigit);
            iNo = iNo / 10;
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue = sc.nextInt();

        program46 pobj = new program46();

        pobj.DisplayDigit(iValue);
    }
}