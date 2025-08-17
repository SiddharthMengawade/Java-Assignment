import java.util.*;

class program103
{
    public static int LastOccur(int Arr[], int iNo)
    {
        int iPos = -1;
       
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] == iNo)
            {
                iPos = i;
            }
           
        }
        if(iPos == -1)
        {
            return iPos;
        }
        else
        {
            return iPos;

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

        System.out.println("Enter the element to check last occurence:");
        int iValue1 = sc.nextInt();

        int iRet = LastOccur(Arr, iValue1);

        if(iRet == -1)
        {
            System.out.println("There is no such number");

        }
        else
        {
            System.out.println("Last occurence of number is:"+iRet);
        }
    }
}