import java.util.*;

class program146
{
    public static void StrNCat(String src1, String src2,int iNo)
    {
        src1 = src1.trim();
        src1 = src1.replaceAll("\\s+"," ");

        src2 = src2.trim();
        src2 = src2.replaceAll("\\s+"," ");

        char Arr1[] = src1.toCharArray();
        char Arr2[] = src2.toCharArray();

        char Arr[] = new char[Arr1.length + iNo+1];
        int j = 0;

        for(int i = 0; i<Arr1.length; i++)
        {
            Arr[j] = Arr1[i];
            j++; 
        }

        Arr[j] = ' ';
        j++;

           for(int i = 0; i<iNo; i++)
           {
               
                 Arr[j] = Arr2[i];
                 j++;

               
                 //iNo--;              
           }
         
        

        String src3 = new String(Arr);
        System.out.println(src3);



    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        System.out.println("Enter the Second String:");
        String str1 = sc.nextLine();

        System.out.println("Enter the number to concate string:");
        int iValue = sc.nextInt();

        StrNCat(str,str1, iValue);
    }
}