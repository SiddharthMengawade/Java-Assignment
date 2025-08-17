import java.util.*;

class program142
{
    public static void CpyStr(String src)
    {
        src = src.trim();
        src = src.replaceAll("\\s+", "");

        char Arr[] = src.toCharArray();
        int j = 0;

        // for(int i = 0; i<Arr.length; i++)
        // {
        //     if(Arr[i] != ' ')
        //     {
        //         Arr[j] = Arr[i];
        //         j++;
        //     }
        // }

        String src1 = new String(Arr);
        System.out.println(src1);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        CpyStr(str);
    }
}