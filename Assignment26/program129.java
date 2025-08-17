import java.util.*;

class program129
{
    public static void DisplayDigit(String str)
    {
        char Arr[] = str.toCharArray();

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i]>='0' && Arr[i]<='9')
            {
                System.out.print(Arr[i]);
            }
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String src = sc.nextLine();

        DisplayDigit(src);
    }
}