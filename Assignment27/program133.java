import java.util.*;

class program133
{
    public static int FirstChar(String src, char chh)
    {
        char Arr[] = src.toCharArray();
        int iCnt = -1;

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] == chh)
            {
                iCnt = i;
                break;
            }
        }
        return iCnt;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String :");
        String str = sc.nextLine();

        System.out.println("Enter the character to check first occurence:");
        char ch = sc.next().charAt(0);

        int iRet = FirstChar(str, ch);

        System.out.println("Character location is :"+iRet);
    }
}