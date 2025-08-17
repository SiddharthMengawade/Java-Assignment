import java.util.*;

class program123
{
    public static int Difference(String str)
    {
        int iCnt = 0;
        int iCnt1 = 0;

        char Arr[] = str.toCharArray();

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i]>='A' && Arr[i]<='Z')
            {
                iCnt++;
            }
            else if(Arr[i] >='a' && Arr[i] <= 'z')
            {
                iCnt1++;
            }
        }
        return iCnt1 - iCnt;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String src = sc.nextLine();

        int iRet = Difference(src);

        System.out.println("Difference is:"+iRet);
    }
}