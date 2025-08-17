import java.util.*;

class program108
{
    public static int Difference(int Arr[])
    {
        int iMax = Arr[0];
        int iMin = Arr[0];

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i]>iMax)
            {
                iMax = Arr[i];
            }
            else if(Arr[i]<iMin)
            {
                iMin = Arr[i];

            }
        }
        return iMax - iMin;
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

        int iRet = Difference(Arr);

        System.out.println("Difference is:"+iRet);
    }
}