import java.util.*;

class program102
{
    public int FirstOcc(int Arr[], int iNo)
    {
        int iCnt = -1;
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] == iNo)
            {
                iCnt = i;
                break;
            }
           
        }

        if(iCnt == -1)
        {
            return iCnt;
        }
        else
        {
            return iCnt;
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

        System.out.println("Enter number to check occurence:");
        int iValue1 = sc.nextInt();

        program102 pobj = new program102();
        int iRet = pobj.FirstOcc(Arr, iValue1);

        if(iRet == -1)
        {
            System.out.println("There is no such number");
        }
        else
        {
            System.out.println("First occurence of number is:"+iRet);
        }

    }
   
}