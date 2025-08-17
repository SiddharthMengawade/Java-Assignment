import java.util.*;

class program97
{
    public static int Frequency(int Arr[])
    {
        int iCnt = 0;
        int iCnt1 = 0;
        for(int i = 0;i<Arr.length; i++)
        {
            if(Arr[i] % 2 == 0)
            {
                iCnt++;
            }
            else
            {
                iCnt1++;
            }
        }
        return iCnt - iCnt1;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Array Size:");
        int iValue = sc.nextInt();

        int Arr[] = new int[iValue];

        System.out.println("Enter the elements:");
        for(int i = 0; i<Arr.length; i++)
        {
             Arr[i] = sc.nextInt();
        }

        int iRet = Frequency(Arr);

        System.out.println("Count is:"+iRet);
    }
}