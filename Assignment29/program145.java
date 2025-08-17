import java.util.*;

class program145
{
    public static void StrCpyToggle(String src)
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
            else if(Arr[i]>='A' && Arr[i]<='Z')
            {
                 ascii = Arr[i];
                ascii = ascii + 32;
                Arr[i] = (char)ascii;

            }
        }
        String src1 = new String(Arr);
        System.out.println(Arr);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        StrCpyToggle(str);
    }
}