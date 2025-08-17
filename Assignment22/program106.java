import java.util.*;

class program106
{
    public static int  Maximum(int Arr[])
    {
        int iMax = Arr[0];

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i]>iMax)
            {
                iMax = Arr[i];
            }
        }
        return iMax;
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

        int iRet = Maximum(Arr);

        System.out.println("Maximum Number is:"+iRet);
    }
}