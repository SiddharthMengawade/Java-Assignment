import java.util.*;

class program173
{
  
    //static int iCnt = 0;
    public static int Display(String src, int i)
    {
         //         char Arr[] = src.toCharArray();

        if(i>=src.length())
        {
            return 0;
        }

        if(src.charAt(i)!=' ')
        {         
            return 1+ Display(src,i+1);
        }
        else
        {
           return  Display(src, i+1);
        }
      
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str= sc.nextLine();

        int bRet = Display(str,0);

        System.out.println("Total character are:"+bRet);
    }
}