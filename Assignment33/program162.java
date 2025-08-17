import java.util.*;

class program162{

    public static void Display(int i){

        if(i<=5)
        {
            System.out.print(i+"\t");

            Display(i+1);
        }
    }
    

    public static void main(String Arg[]){

        Scanner sc = new Scanner(System.in);

        Display(1);


    }
}