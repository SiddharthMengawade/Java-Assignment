import java.util.*;

class program107
{
    public static int Minimum(int Arr[])
    {
        int Min = Arr[0];

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i]<Min)
            {
                Min = Arr[i];
            }

        }
        return Min;

     
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int iValue = sc.nextInt();

        int Arr[] = new int[iValue];

        System.out.println("Enter the array elements:");
        for(int i = 0; i<Arr.length; i++)
        {
            Arr[i] = sc.nextInt();
        }

        int iRet = Minimum(Arr);

        System.out.println("Minimum number is:"+iRet);
    }
}