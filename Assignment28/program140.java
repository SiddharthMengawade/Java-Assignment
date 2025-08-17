import java.util.*;

class program140
{

    public static void StrCpyx(String src)
    {
        char Arr[] = src.toCharArray();

        char Arr1[] = new char[Arr.length];
        char Arr2[] = new char[Arr.length];
       
        for(int i = 0 , j = 0; i<Arr.length; i++)
        {
            if(Arr[i]>='a' && Arr[i]<='z')
            {
                Arr1[j] = Arr[i];
                
            }
            else if(Arr[i]>='A' && Arr[i]<='Z')
            {
                Arr2[j] = Arr[i];
                
            }
            j++;          
        }

        String src1 = new String(Arr1);
        String src2 = new String(Arr2);

        StringBuffer Finalstr = new StringBuffer("");

        // Finalstr = src1.concate(src2);
        Finalstr.append(src1);
        Finalstr.append(" ");
        Finalstr.append(src2);

        System.out.println(Finalstr);

        // System.out.println(src1);
        
        // System.out.println(src2);
    }

    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        StrCpyx(str);
    }

}