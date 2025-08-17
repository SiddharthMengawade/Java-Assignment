import java.util.*;

class program146
{
    public static void Concate(String src1, String src2)
    {
        src1 = src1.trim();
        src2 = src2.trim();

        src1 = src1.replaceAll("\\s+", " ");
        src2 = src2.replaceAll("\\s+", " ");

        String Arr1[] = src1.split(" ");
        String Arr2[] = src2.split(" ");

        String Arr[] = new String[Arr1.length + Arr2.length+1];

        int k = 0;
        for(int i = 0; i<Arr1.length; i++)
        {
            Arr[k] = Arr1[i];
            k++;
        }
        
        Arr[k] = " ";
        k++;

        for(int i = 0; i<Arr2.length; i++)
        {
            Arr[k] = Arr2[i];
            k++;
        }

        // String src = new String(Arr);
        // System.out.println(src);
        for(int j =0; j < Arr.length; j++)
        {
            System.out.print(Arr[j]);
        }


        // StringBuffer Finalstr = new StringBuffer("");

        // Finalstr.append(src1);
        // Finalstr.append(' ');
        // Finalstr.append(src2);

        // System.out.println(Finalstr);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String :");
        String str = sc.nextLine();

        System.out.println("Enter the Second String:");
        String str1 = sc.nextLine();

        Concate(str, str1);
    }
}