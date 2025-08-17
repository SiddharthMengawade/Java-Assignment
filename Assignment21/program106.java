import java.util.Scanner;

class program106{

    public static void main(String ar[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Row");
        int iRow = sc.nextInt();
        int k = 0;

        for(int i = 1; i <= iRow; i++)
        {
            for(int space = 0; space < iRow -i; space++)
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