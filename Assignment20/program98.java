// import java.util.*;

// class ArrayX
// {
//     public int Arr[];

//     public ArrayX(int iNo)
//     {
//         Arr = new int[iNo];
//     }

//     public void Accept()
//     {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter the elements:");
//         for(int i = 0; i<Arr.length; i++)
//         {
//             Arr[i] = sc.nextInt();
//         }

//     }
//     public boolean Chk()
//     {   int itr =0;
//         boolean flag = false;
//         for(int i = 0; i<Arr.length; i++)
//         {
//             if(Arr[i] == 11)
//             {
//                 flag = true;
//                 break;
//             }
//             else
//             {
//                 flag = false;
//             }
//         }
        
//         return flag;
//     }
// }
// class program98
// {
//     public static void main(String Arg[])
//     {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Emter the array size:");
//         int iValue = sc.nextInt();

//         ArrayX aobj = new ArrayX(iValue);

//         aobj.Accept();
//         boolean bRet = aobj.Chk();

//         if(bRet == true)
//         {
//             System.out.println("11 is present");
//         }
//         else
//         {
//             System.out.println("11 is not present");
//         }


//     }
// }

// import java.util.ArrayList;
// import java.util.Arrays;
// import java.util.List;

// public class program98 {
//     public static void main(String[] args) {
//         // Example array
//         String[] array = { "banana","apple", "cherry"};

//         // Convert array to ArrayList
//         List<String> arrayList = new ArrayList<>(Arrays.asList(array));

//         // Print the ArrayList
//         System.out.println("ArrayList: " + arrayList);
//     }
// }


// import java.util.Arrays;

// public class program98 {
//     public static void main(String[] args) {
//         // Example int array
//         int[] numbers = {5, 1, 7, 3, 9, 2};

//         // Sort the array in ascending order
//         Arrays.sort(numbers);

//         // Print the sorted array
//         System.out.println("Sorted array in ascending order:");
//         // for (int number : numbers) {
//         //     System.out.print(number + " ");
//         // }

//         for(int i =0; i<numbers.length; i++)
//         {
//             System.out.println(numbers[i]);
//         }
//     }


// }




import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class program98 {
    public static void main(String[] args) {
        // Example array with duplicate elements
        Integer[] numbers = {1, 2, 3, 4, 2, 5, 6, 3, 7};

        // Convert array to HashSet to remove duplicates
        Set<Integer> uniqueNumbers = new HashSet<>(Arrays.asList(numbers));

        // Convert back to array (if necessary)
        Integer[] uniqueArray = uniqueNumbers.toArray(new Integer[0]);

        // Print the unique elements
        System.out.println("Array with duplicates removed:");
        // for (Integer number : uniqueArray) {
        //     System.out.print(number + " ");
        // }

        for(int i = 0; i<uniqueArray.length; i++)
        {
            System.out.println(uniqueArray[i]);
        }
    }
}

