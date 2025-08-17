import java.util.*;
class program105
{
    public static void main(String arg[])
    {
        Scanner sc = new Scanner(System.in);

       // System.out.println("Enter Number");

        int iValue = sc.nextInt();

        int Arr[] = new int[10];
         int iDigit = 0;

        while(iValue != 0)
        {
            iDigit = iValue % 10;
            Arr[iDigit]++;
            iValue = iValue / 10;
        }

        int iMax = Arr[0];
        int iNum = 0;


        for(int i = 0; i < Arr.length; i++)
        {
             if(Arr[i] > iMax)
             {
                iMax = Arr[i];
                iNum = i;
             }
        }

        System.out.println(iNum);


       

    }
}