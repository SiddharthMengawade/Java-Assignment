import java.util.*;

class program96
{
    public int CountEven(int Arr[])
    {
        int iCnt = 0;
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] % 2 == 0)
            {
                iCnt++;
            }
        }
        return iCnt;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int iValue = sc.nextInt();

        int Arr[] = new int[iValue];

        System.out.println("Enter the elements:");
        for(int i = 0; i<Arr.length; i++)
        {
            Arr[i] = sc.nextInt();
        }

        
        program96 pobj = new program96();

        int iRet = pobj.CountEven(Arr);

        System.out.println("Even count is:"+iRet);
    }
}