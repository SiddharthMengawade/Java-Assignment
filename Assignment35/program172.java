import java.util.*;

class program172
{
       static int iSum = 0;
       static int iDigit = 0;
    public static int Display(int iNo1)
    {
        if(iNo1!=0)
        {
            iDigit = iNo1% 10;
            iSum = iSum + iDigit;

            iNo1 = iNo1/10;

            Display(iNo1);

        }
        return iSum;
      
    }
     
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue = sc.nextInt();

      int iRet=  Display(iValue);

         System.out.println(iRet);
    }
}