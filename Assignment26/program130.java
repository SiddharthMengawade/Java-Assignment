import java.util.*;

class program130
{
    public static void CountWhite(String str)
    {
        char Arr[] = str.toCharArray();
        int iCnt = 0;

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] == ' ')
            {
                iCnt++;
            }
        }
        System.out.println(iCnt);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String src = sc.nextLine();

        CountWhite(src);
    }
}