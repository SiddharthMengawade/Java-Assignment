import java.util.*;

class program149
{
    public static void StrRevTogle(String src1)
    {
        src1 = src1.trim();
        src1 = src1.replaceAll("\\s+"," ");
       // System.out.println(src1);

        char Arr1[] = src1.toCharArray();

        

        // for(int i = 0; i<Arr1.length; i++)
        // {
        //     if(Arr1[i]>='a' && Arr1[i]<='z')
        //     {
        //         ascii = Arr1[i];
        //         ascii = ascii - 32;
        //         Arr1[i] = (char)ascii;

        //     }
        //     else if(Arr1[i]>='A' && Arr1[i]<='Z')
        //     {
        //         ascii = Arr1[i];
        //         ascii = ascii + 32;
        //         Arr1[i] = (char)ascii;

        //     }


        // }
        char temp='\0';
        int i = 0;
        int j = Arr1.length-1;

        char Temp='\0';
        int iStart = 0;
        int iEnd = Arr1.length-1;
        
        int a = 0;
        int ascii=0;
         //char Temp;

        while(i <= j)
        {
            temp = Arr1[i];

            if(Arr1[j] == ' ')
            {
                Arr1[i] = ' ';
                //Arr1[j] = temp;

            }
            if(temp == ' ')
            {
                if(Arr1[j] == ' ')
                {
                    Arr1[i] = ' ';
                    Arr1[j] = ' ';
                }

                if((Arr1[j]>='a') && (Arr1[j]<='z')) 
                {
                    a = Arr1[j];
                    a = a - 32;
                    Arr1[i] = (char)a;
            
                    
                }
                if((Arr1[j]>='A') && (Arr1[j]<='Z')) 
                {
                    a = Arr1[j];
                    a = a + 32;
                    Arr1[i] = (char)a;
                    
                }

                Arr1[j] = temp;

            }

           
            if((Arr1[j]>='a') && (Arr1[j]<='z')) 
            {
                a = Arr1[j];
                a = a - 32;
                Arr1[i] = (char)a;
        
                
            }
            if((Arr1[j]>='A') && (Arr1[j]<='Z')) 
            {
                a = Arr1[j];
                a = a + 32;
                Arr1[i] = (char)a;
                
            }
            if((temp >='a') && (temp<='z')) 
            {
                a = temp;
                a = a - 32;
                Arr1[j] = (char)a;
                
            }
            if((temp >='A') && (temp <='Z')) 
            {
                a = temp;
                a = a + 32;
                Arr1[j] = (char)a;
                
                
            }
            i++;
            j--;


        //     if(Arr1[iStart]==' ')
        //     {
        //         Temp = Arr1[iEnd];
        //         Arr1[iEnd]=' ';
        //         Arr1[iStart]=Temp; 
        //         iStart--;
        //         iEnd++;      

        //     }
        //     if(Arr1[iEnd]==' '&& (Arr1[iStart]!=' '))
        //     {
                
        //        Temp = Arr1[iStart];
        //         Arr1[iStart]=' ';
        //         Arr1[iEnd]=Temp;
        //         iStart--;
        //         iEnd++;  
                  
        //     }
        //     if(Arr1[iStart]==' '&& Arr1[iEnd]==' '){
                
        //     }
           
        //     if(Arr1[iStart]>='a' && Arr1[iStart]<='z')
        //     {
        //         ascii = Arr1[iStart];
        //         ascii = ascii - 32;
        //         Arr1[iStart] = (char)ascii;
        //          Temp = Arr1[iStart];
        //     }else if(Arr1[iStart]>='A' && Arr1[iStart]<='Z')
        //     {
        //          ascii = Arr1[iStart];
        //         ascii = ascii + 32;
        //         Arr1[iStart] = (char)ascii;
        //          Temp = Arr1[iStart];

        //     }
        //      if(Arr1[iEnd]>='A' && Arr1[iEnd]<='Z')
        //     {
        //         ascii = Arr1[iEnd];
        //         ascii = ascii + 32;
        //         Arr1[iEnd] = (char)ascii;
        //         Arr1[iStart] = Arr1[iEnd];
        //    // Arr1[iEnd] = Temp;

        //     }else if(Arr1[iEnd]>='a' && Arr1[iEnd]<='z')
        //     {
        //         ascii = Arr1[iEnd];
        //         ascii = ascii - 32;
        //         Arr1[iEnd] = (char)ascii;
        //         Arr1[iStart] = Arr1[iEnd];
               

        //     }
        

        //        Arr1[iEnd] = Temp;
         
         

        //     iStart++;
        //     iEnd--;
        }

        src1 = new String(Arr1);
        System.out.println(src1);

    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        StrRevTogle(str);
    }
}