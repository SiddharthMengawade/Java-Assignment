import java.util.*;

class program94
{
    public static int[] Display(int Arr[])
    {
        int iCnt = 0;
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] % 5 == 0 && Arr[i] % 3 ==0)
            {
                iCnt++;
            }
        }
        int j = 0;
        int Brr[] = new int[iCnt];
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] % 5 == 0 && Arr[i] % 3 ==0)
            {
                Brr[j] = Arr[i];
                j++;

            }
          
        }

        return Brr;
        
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

        int Crr[] = Display(Arr);

        System.out.println("Number divisible by 3 and 5:");
        for(int i = 0; i<Crr.length; i++)
        {
            System.out.println(Crr[i]);
        }

    }
}