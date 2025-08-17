import java.util.*;

class program124
{
    public static boolean ChkVowel(String str)
    {
        char Arr[] = str.toCharArray();
        boolean flag = false;
        int iCnt = 0;

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i]== 'a'||Arr[i]=='e'||Arr[i]=='i'||Arr[i]=='o'||Arr[i]=='u'||Arr[i]== 'A'||Arr[i]=='E'||Arr[i]=='I'||Arr[i]=='O'||Arr[i]=='U')
            {
                flag = true;
                break;
            }
            else
            {
                iCnt++;
            }
        }
        if(flag == true)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String src = sc.nextLine();

        boolean bRet = ChkVowel(src);

        if(bRet == true)
        {
            System.out.println("It contains vowel");
        }
        else
        {
            System.out.println("Does not contains vowel");
        }


    }
}