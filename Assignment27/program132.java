import java.util.*;

class program132
{
    public static int CountChar(String src, char chh)
    {
        int iCnt = 0;
        char Arr[] = src.toCharArray();

        for(int i = 0; i<Arr.length; i++)
        {
            
               if(Arr[i] == chh)
               {
                  iCnt++;
               }
            
           
        }

        return iCnt;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the character:");
        String str = sc.nextLine();

        System.out.println("Enter the charcter to check frequency:");
        char ch = sc.next().charAt(0);

        int iRet = CountChar(str, ch);

        System.out.println("Character frequency is :"+iRet);


    }
}