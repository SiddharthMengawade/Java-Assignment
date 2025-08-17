import java.util.*;

class program180
{
    public static void Display(String src, int i)
    {
   

        if(src.charAt(i)>='a' && src.charAt(i)<='z')
        {
            System.out.println(src.charAt(i));
        }
      if(i+1<src.length())
      {
         Display(src, i+1);

      }
       
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        Display(str, 0);
    }
}