import java.util.*;

class program151
{
    public static void WordCount(String src)
    {
      char Arr[] = src.toCharArray();

      int i = 0;
      int iCnt = 0;
     while(i <= Arr.length-1)
      {

        while(i<Arr.length)
        {
          if(Arr[i] == ' ')
          {
             while(i<Arr.length && Arr[i]== ' ')
             {
                i++;
             }
          }
          else if(Arr[i] != ' ')
          {
            while(i<Arr.length  &&Arr[i]!= ' ')
            {
                i++;
            }
            iCnt++;
          }
 

        }

          //  while(Arr[i] == ' ')
          //  {
          //     if(i ==  Arr.length -1)
          //     {
          //       break;
          //     }
          //     i++;
          //  }

          

          //  if(i ==Arr.length -1) 
          //  {
          //   if(Arr[i] != ' ')
          //   {
          //     iCnt++;
          //   }

          //   break;
          //  }

          // iCnt++;

           
           
          //  while(Arr[i] != ' ')
          //  {
          //    if(i ==  Arr.length -1)
          //    {
          //     break;
          //    }
          //    i++;
          //  }
           //iCnt++;
        
        //i++;


        //  if(Arr[i] == ' ')
        //  {
        //     while((Arr[i] == ' ') && (i !=Arr.length -1))
        //     {
        //       i++;
        //     }
        //     //iCnt++;
        //  }

        //  else if(Arr[i] != ' ')
        //  {
        //       iCnt++;
        //      while(Arr[i] != ' ')
        //      {
        //          i++;
        //      }
             
        //  }

       }

      System.out.println(iCnt);
      


    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

     WordCount(str);
    }
}