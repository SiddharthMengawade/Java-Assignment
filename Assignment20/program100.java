import java.util.*;

class program100
{
    public int Frequency(int iNo)
    {
        Scanner sc = new Scanner(System.in);
        int iCnt = 0;
      
        int Arr[] = new int[iNo];

        System.out.println("Enter the elements:");
        for(int i = 0; i<Arr.length; i++)
        {
            Arr[i] = sc.nextInt();
        }

        System.out.println("Enter the elements that you want check freq:");
        int iNo1 = sc.nextInt();

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] == iNo1)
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

        program100 pobj = new program100();
        int iRet = pobj.Frequency(iValue);

        System.out.println("Total frequency is: "+iRet);

    }
}