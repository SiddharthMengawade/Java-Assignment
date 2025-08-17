import java.util.*;

class program134
{
    public int LastChar(String src, char chh)
    {
        int iCnt = -1;
        char ch1;
        for(int i = 0; i<src.length(); i++)
        {
            ch1 = src.charAt(i);
            if(ch1 == chh)
            {
                iCnt = i;
            }
        }
        return iCnt;

    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        System.out.println("Enter the Character:");
        char ch = sc.next().charAt(0);

        program134 pobj = new program134();

        int iRet = pobj.LastChar(str, ch);


        System.out.println("Character location is:"+iRet);
    }
}