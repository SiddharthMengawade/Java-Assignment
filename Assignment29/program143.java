import java.util.*;

class program143
{
    public static void StrLwr(String src)
    {
        src = src.trim();
        src = src.replaceAll("\\s+"," ");


        char Arr[] = src.toCharArray();

        int ascii = 0;

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i]>='a' && Arr[i]<='z')
            {
                ascii = Arr[i];
                ascii = ascii - 32;
                Arr[i] = (char)ascii;
            }
        }

        String src1 = new String(Arr);
        System.out.println(src1);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        StrLwr(str);
    }
}