import java.util.*;

class program141
{
    public static void StrCpyX(String src)
    {
        src = src.trim();
        src = src.replaceAll("\\s+", "");

        char Arr[] = src.toCharArray();
        int j = Arr.length-1;
        int k = 0;

        for(int i = 0; i<Arr.length; i++)
        {
            
            if(Arr[i]>='a' && Arr[i]<='z')
            {
                Arr[k]= Arr[i];
                k++;
                
            }

            if(Arr[i]>='A' && Arr[i]<='Z')
            {
                Arr[j]= Arr[i];
                j--;
                
            }
            

        }
         

        String src1 = new String(Arr);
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