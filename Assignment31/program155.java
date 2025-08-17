import java.util.*;

class program155
{
    public static void StrCap(String src){

        char Arr[] = src.toCharArray();
        int i = 0;
        int j = 0;

        while(i<Arr.length){

            if(Arr[i] ==' ')
            {
               while(i<Arr.length && Arr[i] == ' ')
               {
                  i++;
                 
               }
                int ascii = 0;
                if(Arr[i] >='a' && Arr[i]<='z')
                {
                    ascii = Arr[i];
                    ascii = ascii - 32;
                    Arr[i] = (char)ascii;
                    i++;

                }
            }
            else if(Arr[i] != ' ')
            {
                while(i<Arr.length &&Arr[i]!=' ')
                {
                    i++;
                }
            }
        }
        src = new String(Arr);
        System.out.println(src);
    }
    public static void main(String Arg[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String :");
        String str = sc.nextLine();

        StrCap(str);
    }
    
}