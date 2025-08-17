import java.util.*;

class program99
{
    public static int Frequency(int Arr[])
    {
        int iCnt = 0;
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] == 11)
            {
                iCnt++;
            }
        }
        return iCnt;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int iValue = sc.nextInt();

        int Arr[] = new int[iValue];

        System.out.println("Enter the elements:");
        for(int i = 0; i<Arr.length; i++)
        {
            Arr[i] = sc.nextInt();
        }

        int iRet = Frequency(Arr);

        System.out.println("Frequency of 11 is:"+iRet);
    }
}