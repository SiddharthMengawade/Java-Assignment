import java.util.*;

class program108
{
    public static int Product(int Arr[])
    {
        int iMult = 1;
        int iCnt = 0;
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] % 2 != 0)
            {
                iMult = iMult * Arr[i];
                iCnt++;
            }
        }

        if(iCnt ==0)
        {
            return iCnt;
        }
        else
        {
             return iMult;

        }

        
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Array size:");
        int iValue = sc.nextInt();

        int Arr[] = new int[iValue];

        System.out.println("Enter the elements:");
        for(int i = 0; i<Arr.length; i++)
        {
            Arr[i] = sc.nextInt();
        }

        int iRet = Product(Arr);

        System.out.println("Odd number product is:"+iRet);
    }
}