import java.util.*;

class program152
{
    public static void CountLarge(String src)
    {
        int iMax = 0;

        char Arr[] = src.toCharArray();
        int  i = 0;
        int iCnt = 0;

        while(i< Arr.length)
        {
            if(Arr[i] == ' ')
            {
                while(i<Arr.length&&Arr[i]==' ')
                {
                    i++;
                }
            }
            else if(Arr[i] != ' ')
            {
                while(i<Arr.length&& Arr[i]!=' ')
                {
                    i++;
                    iCnt++;
                }

                if(iCnt>iMax)
                {
                    iMax = iCnt;
                }
                iCnt = 0;
            }   

        }
        
        System.out.println(iMax);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();


        CountLarge(str);
    }
}