import java.util.*;

class program152
{
    public static boolean StrPallindrome(String src1)
    {
        char Arr[] = src1.toCharArray();

        int iStart = 0;
        int iEnd = Arr.length - 1;
        boolean bflag = true;

        while(iStart<=iEnd)
        {
            if(Arr[iStart]!=Arr[iEnd])
            {
                int ascii1 = 0;
                int ascii2 = 0;
                ascii1 = Arr[iStart];
                ascii2 = Arr[iEnd];

                if(Arr[iStart]>='A' && Arr[iStart]<='Z')
                {

                    if(ascii1 != ascii2 - 32 )
                    {
                          bflag = false;
                          break;

                    }
                  
                }
                else if(Arr[iStart]>='a' && Arr[iStart]<='z')
                {
                    if(ascii1 != ascii2 + 32)
                    {
                         bflag = false;
                         break;

                    }
                   
                }
            }
            iStart++;
            iEnd--;
        }
        return bflag;
    }

    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        boolean bRet = StrPallindrome(str);

        if(bRet == true)
        {
            System.out.println("String is Pallindrome");
        }
        else
        {
            System.out.println("String is not pallindrome");
        }
    }
}