import java.util.*;

class PatternX
{
    public int A; 
    public int B;

    public PatternX(int iNo1, int iNo2)
    {
        A = iNo1;
        B = iNo2;
    }

    public void Pattern()
    {
        for(int i = 1; i<=A; i++)
        {
            int no = 1;
           
            for(int j = 1; j<=B; j++)
            {
                if(i%2!=0 && no%2==0)
                {
                     System.out.print(no+"\t");   
                }
                else if(i%2==0 &&  no%2 != 0)
                {
                     System.out.print(no+"\t");
                }

                   no++; 

            }
               System.out.println();           
        }
          
    }
    
}
class program72
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the number of coulmns:");
        int iValue2 = sc.nextInt();

        PatternX pobj = new PatternX(iValue1, iValue2);
        pobj.Pattern();
    }
}