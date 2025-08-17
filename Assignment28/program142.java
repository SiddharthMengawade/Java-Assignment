import java.util.*;

class program141
{
    public static void StrCpyX(String src)
    {
        src = src.trim();
        src = src.replaceAll("\\s+", "");

        char Arr[] = src.toCharArray();

        char Arr1[] = new char[Arr.length + 1];
        int j = 0;

        for(int i = 0; i<Arr.length; i++)
        {
            
            if(Arr[i]>='a' && Arr[i]<='z')
            {
                Arr1[j] = Arr[i];
                  j++;
            }
            

        }
         Arr1[j] = ' ';
        j++;

         
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i]>='A' && Arr[i]<='Z')
            {
                Arr1[j] = Arr[i];
                  j++;
            }
        }


        String src1 = new String(Arr1);
        System.out.println(src1);

    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string :");
        String str = sc.nextLine();

        StrCpyX(str);
    }


}