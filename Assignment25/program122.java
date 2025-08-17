import java.util.*;

class program122
{
    public static int CountSmall(String str)
    {
        int iCnt = 0;
        char ch;

        System.out.println(str.length());

        for(int i = 0; i<str.length(); i++)
        {
            ch = str.charAt(i);
            if(ch>='a' && ch<='z')
            {
                iCnt++;
            }


        }
        
    
        return iCnt;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String src = sc.nextLine();

        int iRet = CountSmall(src);

        System.out.println("Total small count character:"+iRet);
    }
}