import java.util.*;

class program176
{
    public static void Pattern(int iNo1, int iNo2)
    {
         for(int i = 1; i<=iNo1; i++)
         {
             for(int j = 1; j<=iNo1; j++)
             {
                for(int k = 1; k<=iNo2; k++)
                {
                    for(int l = 1; l<=iNo2; l++)
                    {
                        System.out.print("*");

                    }
                       System.out.print(' '+"\t");
                    
                    
                }
                
                    //  System.out.print();
                      System.out.println();
                     
                        
 
             }
            System.out.println(' '+"\t");

        
    }
}    
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the  coulmn Number:");
        int iValue2 = sc.nextInt();

        Pattern(iValue1, iValue2);
    }
}