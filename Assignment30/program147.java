import java.util.*;

class program147
{
    public static boolean StrCmp(String src1, String src2)
    {
        src1 = src1.trim();
        src2 = src2.trim();

        src1 = src1.replaceAll("\\s+", " ");
        src2 = src2.replaceAll("\\s+", " ");

        char Arr1[] = src1.toCharArray();
        char Arr2[] = src2.toCharArray();

        boolean bFlag = true;

        for(int i = 0; i<Arr1.length; i++)
        {
            int ascii = 0, ascii2 = 0;
            ascii = Arr1[i];
            ascii2 = Arr2[i];

            // Arr1[i] = (char)ascii;
            // Arr2[i] = (char)asc
            if(Arr1[i] != Arr2[i]) 
            {
                if((Arr1[i]>= 'a') && (Arr1[i] <= 'z'))
                {
                    if(ascii != ascii2 + 32)
                    {
                        bFlag = false;
                        break;
                    }
                }
                 else if(Arr1[i]>= 'A' && Arr1[i] <= 'Z')
                {
                    if(ascii != ascii2 - 32)
                    {
                        bFlag = false;
                        break;
                    }
                }
            }

          
        }
        return bFlag;
   }    
 public static void  main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the First String:");
        String str = sc.nextLine();

        System.out.println("Enter the Second String:");
        String str1 = sc.nextLine();

        boolean bRet = StrCmp(str, str1);

        if(bRet == true)
        {
            System.out.println("String are equal");
        }
        else
        {
             System.out.println("String are not equal");

        }
    }
}