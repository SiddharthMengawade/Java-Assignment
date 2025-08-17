import java.util.*;

class program148
{
    public static boolean StrCmp(String src1, String src2, int iNo)
    {
        src1 = src1.trim();
        src2 = src2.trim();

        src1 = src1.replaceAll("\\s+", " ");
        src2 = src2.replaceAll("\\s+"," ");

        char Arr1[] = src1.toCharArray();
        char Arr2[] = src2.toCharArray();

        boolean bFlag = true;

        for(int i = 0; i<iNo; i++)
        {
            if(Arr1[i] != Arr2[i])
            {
                int ascii1 = 0;
                int ascii2 = 0;

                ascii1 = Arr1[i];
                ascii2 = Arr2[i];

                if(Arr1[i]>='a' && Arr1[i]<='z')
                {
                    if(ascii1 != ascii2 + 32)
                    {
                        bFlag = false;
                        break;
                    }

                }
                else if(Arr1[i] >='A' && Arr1[i]<='Z')
                {
                    if(ascii1 != ascii2 - 32)
                    {
                        bFlag = false;
                        break;
                    }
                }
            }
        }
         return bFlag;    
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        System.out.println("Enter the Second String:");
        String str1 = sc.nextLine();

        System.out.println("Enter the Number to check String:");
        int iValue = sc.nextInt();

        boolean bRet = StrCmp(str, str1, iValue);

        if(bRet == true)
        {
            System.out.println("Both String Are equal");
        }
        else
        {
            System.out.println("Both String are not equal");
        }
    }
}