import java.util.*;

class program71
{
    public void Pattern(int iNo1, int iNo2)
    {
        int no = 1;
        for(int i = 1; i<=iNo1; i++)
        {
          
            for(int j = 1; j<=iNo2; j++)
            {
                if(no<10)
                {
                    System.out.print(no+"\t");

                }
                     no++;
                
                if(no>9)
                {
                    no = 1;
                }
        
            }
           
            System.out.println();
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int iValue1 = sc.nextInt();

       System.out.println("Enter the number of coulmns:");
       int iValue2 = sc.nextInt();

       program71 pobj = new program71();
       pobj.Pattern(iValue1, iValue2);

    }
}