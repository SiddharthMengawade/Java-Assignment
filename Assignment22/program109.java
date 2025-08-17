import java.util.*;

class program109
{
    public static void Digits(int Arr[])
    {
        int iCnt = 0;
        int iDigit = 0;
        int Temp = 0;
      
       
        System.out.println("Three digit number are:");
        for(int i = 0; i<Arr.length; i++)
        {
            Temp = Arr[i];
            while(Temp != 0)
            {
                iDigit = Temp % 10;
                iCnt++;

                Temp = Temp / 10;
            }

            if(iCnt == 3)
            {
                System.out.println(Arr[i]);
            }

            iCnt = 0;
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

        Digits(Arr);
    }
}