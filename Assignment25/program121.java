import java.util.*;

class program121
{
    public static int CountCapital(String str)
    {
        int iCnt = 0;
        char Arr[] = str.toCharArray();

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] >='A' && Arr[i]<='Z')
            {
                iCnt++;
            }
        }

       // System.out.println(str.length());
       // System.out.println(Arr.length);

        return iCnt;

    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String src = sc.nextLine();

        int iRet =  CountCapital(src);

        System.out.println("Total capital count is:"+iRet);
    }
}