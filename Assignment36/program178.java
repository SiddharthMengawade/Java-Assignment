import java.util.*;

class program178
{
    public static int Display(String src,int i)
    {
        if(i>=src.length())
        {
            return 0;
        }

       
            if(src.charAt(i)==' ')
            {
                return 1+Display(src, i+1);
            }
            else
            {
                return Display(src, i+1);
            }
        
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        int iRet = Display(str, 0);

        System.out.println(iRet);
    }
}