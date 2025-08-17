import java.util.*;

class program156{

    public static void Pattern(String src){

        char Arr[] = src.toCharArray();
        

        for(int i = 0; i<Arr.length; i++)
        {
            for(int j = 0; j<Arr.length; j++)
            {
                System.out.print(Arr[j]+"\t");
            }

            System.out.println();
        }
    }

    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String :");
        String str = sc.nextLine();

        Pattern(str);
    }

}
