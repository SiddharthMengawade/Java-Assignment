import java.util.*;

class program104
{
    public static void Range(int Arr[], int iNo1, int iNo2)
    {
        int iCnt = 0;
        System.out.println("Elements between range is:");
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] >=iNo1 && Arr[i] <=iNo2)
            {
                System.out.println(Arr[i]);
                iCnt++;
            }
        }
        if(iCnt == 0)
        {
            System.out.println(0);
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int iValue = sc.nextInt();

        System.out.println("Enter the starting point:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the Ending Number:");
        int iValue2 = sc.nextInt();

        System.out.println("Enter the elements:");

        int Arr[] = new int[iValue];

        for(int i = 0; i<Arr.length; i++)
        {
            Arr[i] = sc.nextInt();
        }

        Range(Arr, iValue1, iValue2);
    }
}