import java.util.Scanner;
import java.util.HashSet;
import java.util.LinkedList;


//Print unique elements
// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int size = sc.nextInt();

//         int[] arr = new int[size];

//         for(int i=0;i<size;i++){
//             arr[i] = sc.nextInt();
//         }

//         HashSet<Integer> numbers = new HashSet<>();

//         for(int j=0;j<size;j++){
//             numbers.add(arr[j]);
//         }

//         // for(int i=0;i<numbers.size();i++){
//         //     System.out.print(numbers.get(i)+" ");            //HashSet does not have get() as it is unordered.
//         // }
        
//         for(int val : numbers){
//             System.out.print(val+" ");
//         }
//     }
// }


// Check wether an element exists or not
// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int size = sc.nextInt();
//         HashSet<Integer> numbers = new HashSet<>();

//         for(int i=0;i<size;i++){
//             numbers.add(sc.nextInt());
//         }

//         int elem = sc.nextInt();

//         if(numbers.contains(elem)){
//             System.out.println("Found");
//         }else{
//             System.out.println("Not Found");
//         }
//     }
// }

// Count number of uniue elements
// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();

//         HashSet<Integer> num = new HashSet<>();

//         for(int i=0;i<n;i++){
//             num.add(sc.nextInt());
//         }

//         System.out.println(num.size());
//     }
// }


// Find common elements of two arrays

// public class practice {

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         // Size of first array
//         int n1 = sc.nextInt();

//         HashSet<Integer> first = new HashSet<>();

//         // Store first array elements
//         for (int i = 0; i < n1; i++) {
//             first.add(sc.nextInt());
//         }

//         // Size of second array
//         int n2 = sc.nextInt();

//         HashSet<Integer> common = new HashSet<>();

//         // Check second array elements
//         for (int i = 0; i < n2; i++) {

//             int element = sc.nextInt();

//             if (first.contains(element)) {
//                 common.add(element);
//             }
//         }

//         // Print common elements
//         System.out.println(common);

//         sc.close();
//     }
// }


//Check Whether Two Arrays Contain the Same Unique Elements
// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         HashSet<Integer> num1 = new HashSet<>();
//         HashSet<Integer> num2 = new HashSet<>();

//         int n1 = sc.nextInt();
//         for(int i=0;i<n1;i++){
//             num1.add(sc.nextInt());
//         }

//         int n2 = sc.nextInt();
//         for(int j=0;j<n2;j++){
//             num2.add(sc.nextInt());
//         }

//         //int isUnique = 1;

//         // for(int val : num1){
//         //     if(!num2.contains(val)){
//         //         isUnique = 0;
//         //     }
//         // }

//         // if(isUnique == 1){
//         //     System.out.println("contaon unique element");
//         // }else{
//         //     System.out.println("does not contain unique element");
//         // }

//         if(num1.equals(num2)) {
//             System.out.println("Same");
//         } else {
//             System.out.println("Different");
//         }


//     }
// }


// Find the missing number from the array 1 to N

// Input n numbers and print unique elements and total numner of unique elements

// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         HashSet<Integer> set = new HashSet<>();

//         System.out.println("Enter the size : ");
//         int size = sc.nextInt();

//         for(int i=0;i<size;i++){
//             set.add(sc.nextInt());
//         }
//         System.out.println("Number of unique elements : " + set.size());

//     }
// }

// Wether an element exists

// public class practice{ 
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         HashSet<Integer> set = new HashSet<>();

//         System.out.println("Enter the size : ");
//         int size = sc.nextInt();

//         System.out.println("Enter the set : ");
//         for(int i=0;i<size;i++){
//             set.add(sc.nextInt());
//         }

//         System.out.println("Enter target element : ");
//         int target = sc.nextInt();

//         System.out.println(set.contains(target));
//     }
// }

// Find common elements in two lists

// import java.util.HashSet;
// import java.util.Scanner;

// public class practice {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         HashSet<Integer> set1 = new HashSet<>();
//         HashSet<Integer> common = new HashSet<>();

//         System.out.println("Enter size of first list:");
//         int n1 = sc.nextInt();

//         System.out.println("Enter elements of first list:");
//         for (int i = 0; i < n1; i++) {
//             set1.add(sc.nextInt());
//         }

//         System.out.println("Enter size of second list:");
//         int n2 = sc.nextInt();

//         System.out.println("Enter elements of second list:");
//         for (int i = 0; i < n2; i++) {
//             int element = sc.nextInt();

//             if (set1.contains(element)) {
//                 common.add(element);
//             }
//         }

//         System.out.println("Common elements: " + common);

//         sc.close();
//     }
// }


//First Non-Repeating Character in a string

// import java.util.*;

// public class practice {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter a string: ");
//         String s = sc.nextLine();

//         HashSet<Character> seen = new HashSet<>();
//         HashSet<Character> repeated = new HashSet<>();
 
//         for (int i = 0; i < s.length(); i++) {
//             char c = s.charAt(i);
//             if (seen.contains(c)) {
//                 repeated.add(c);
//             } else {
//                 seen.add(c);
//             }
//         }

//         char ans = '_';
//         for (int j = 0; j < s.length(); j++) {
//             char c = s.charAt(j);
//             if (!repeated.contains(c)) {
//                 ans = c;
//                 break;
//             }
//         }

//         System.out.println(ans);
//     }
// }

