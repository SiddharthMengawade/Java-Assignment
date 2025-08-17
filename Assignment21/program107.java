import java.util.*;

class program107{

    public static void main(String ar[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Row");
        int iRow = sc.nextInt();
        int k = 0;

        for(int i = iRow; i >=1; i--)
        {
            for(int space = iRow - i; space > 0; space--)
            {
                System.out.print(" ");
            }

            while(k != (i*2) - 1)
            {
                
                System.out.print("*");
                k++;
            }
             System.out.println();
            k=0;


        }

        

    }

    
}