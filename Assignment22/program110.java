import java.util.*;

class program110
{
    public static void DigitsSum(int Arr[])
    {
        int iDigit = 0;
        int iSum = 0;

        System.out.println("Digit sum is:");
        for(int i = 0; i<Arr.length; i++)
        {
            while(Arr[i] != 0)
            {
                iDigit = Arr[i] % 10;
                iSum = iSum + iDigit;

                Arr[i] = Arr[i] / 10;
            }

            System.out.println(iSum);
            iSum = 0;
        }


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

        DigitsSum(Arr);
    }
}