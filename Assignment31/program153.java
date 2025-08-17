import java.util.*;

class program153
{
    public static void WordReverse(String src)
    {
        src= src.trim();
        // src = src.replaceAll("\\s+"," ");

        // String Arr[] = src.split(" ");


        // StringBuffer Temp = null;
        // StringBuffer Finalstr = new StringBuffer(" ");

        // for(int i = 0; i<Arr.length; i++)
        // {
        //    Temp = new StringBuffer(Arr[i]);
        //    Temp = Temp.reverse();

        //    Finalstr.append(Temp);
        //    Finalstr.append(" ");

        //    //System.out.println(Temp);
        // }

        // System.out.println(Finalstr);

        char Arr[] = src.toCharArray();

        int i = 0;
        int iStart = 0;
        int iEnd = 0;
        char temp;


        while(i<Arr.length)
        {
            if(Arr[i] == ' ')
            {
               while(Arr[i] == ' ' && i<Arr.length)
               {
                i++;
                iStart++;
                iEnd++;

               }
           
            }
            else if(Arr[i] != ' ')
            {     
                while(i<Arr.length&&Arr[i] !=' ' )
                {
                
                    iEnd++;
                    i++;
             
                }
                iEnd--;

                while(iStart<=iEnd)
                {
                    temp = Arr[iStart];
                    Arr[iStart] = Arr[iEnd];
                    Arr[iEnd] = temp;

                    iStart++;
                    iEnd--;

                }

                iStart = i;
                iEnd = i;
                i++;
                iStart++;
                iEnd++;

            }
        }

        String src1 = new String(Arr);
        System.out.println(src1);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String :");
        String str = sc.nextLine();

        WordReverse(str);
    }
}