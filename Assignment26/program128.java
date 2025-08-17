import java.util.*;

class program128
{
    public static void strtogglex(String str)
    {
        char Arr[] = str.toCharArray();

        int ascii = 0;

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i]>='A' && Arr[i]<='Z')
            {
                ascii = Arr[i];
                ascii = ascii + 32;
                Arr[i] = (char)ascii;
            }
            else if(Arr[i]>='a' && Arr[i]<='z')
            {
                ascii = Arr[i];
                ascii = ascii - 32;
                Arr[i] = (char)ascii;

            }
           
        }
        System.out.println(Arr);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String src = sc.nextLine();

        strtogglex(src);
    }
}