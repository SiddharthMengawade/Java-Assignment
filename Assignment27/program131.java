import java.util.*;

class program131
{
  public static boolean ChkChr(String src, char chh)
  {
      char ch1;

      boolean bflag = false;
      for(int i = 0; i< src.length(); i++)
      {
        ch1 = src.charAt(i);

        if(ch1 == chh)
        {
            bflag = true;
        }
          
      }

      return bflag;
  }
    public static void main(String Arg[])
    {
       Scanner sc = new Scanner(System.in);

       System.out.println("Enter the String :");
       String str = sc.nextLine();

       System.out.println("Enter the character:");
       char ch = sc.next().charAt(0);

       boolean bRet = ChkChr(str, ch);

       if(bRet == true)
       {
          System.out.println("Character is present");
       }
       else
       {
        System.out.println("Character is not present");
       }
    }
}