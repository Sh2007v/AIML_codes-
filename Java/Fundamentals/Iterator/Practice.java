// package AIML_codes-.Java.Fundamentals.Iterator;

import java.util.*;

// Print an array with iterator

// import java.util.*;

// public class Practice {

//     static void printAll(List<String> names) {
//         Iterator<String> it = names.iterator();

//         while (it.hasNext()) {
//             System.out.print(it.next() + " ");
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         List<String> names = new ArrayList<>();
//         names.add("Ravi");
//         names.add("Priya");
//         names.add("Aman");
//         names.add("Neha");

//         printAll(names);
//     }
// }

// //Sum of elements in an ArrayList

// import java.util.*;

// public class Practice {
//     static void sumElements(List<Integer> list) {
//         int sum = 0;
//         int count = 0;
//         Iterator<Integer> it = list.iterator();

//         while (it.hasNext()) {
//             sum += it.next();
//             count++;
//         }

//         System.out.println("sum = " + sum + ", count = " + count);
//     }

//     public static void main(String[] args) {
//         List<Integer> list = new ArrayList<>();
//         list.add(10);
//         list.add(20);
//         list.add(30);

//         sumElements(list);
//     }
// }

// Remove even elements from an ArrayList

// import java.util.*;

// public class Practice {
//     static void removeEven(List<Integer> list) {
//         Iterator<Integer> it = list.iterator();
//         while (it.hasNext()) {
//             if (it.next() % 2 == 0) {
//                 it.remove();
//             }
//         }
//         System.out.println(list);
//     }

//     public static void main(String[] args) {
//         List<Integer> list = new ArrayList<>();

//         list.add(1);
//         list.add(2);
//         list.add(3);
//         list.add(4);
//         list.add(5);
//         list.add(6);

//         removeEven(list);
//     }
// }

//Remove short words

// import java.util.*;

// public class Practice {

//     static void removeShortWords(List<String> words) {
//         Iterator<String> it = words.iterator();

//         while (it.hasNext()) {
//             String word = it.next();       // read the element once
//             if (word.length() < 4) {
//                 it.remove();               // removes the word that next() just returned
//             }
//         }
//     }

//     public static void main(String[] args) {
//         List<String> words = new ArrayList<>();
//         words.add("java");
//         words.add("is");
//         words.add("fun");
//         words.add("and");
//         words.add("easy");

//         removeShortWords(words);
//         System.out.println(words);
//     }
// }

//Print in reverse order

//import java.util.*;

// public class Practice {

//     static void printReverse(List<Integer> list) {
//         // start the cursor after the last element
//         ListIterator<Integer> li = list.listIterator(list.size());

//         while (li.hasPrevious()) {
//             System.out.print(li.previous() + " ");
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         List<Integer> list = new ArrayList<>();
//         list.add(1);
//         list.add(2);
//         list.add(3);
//         list.add(4);

//         printReverse(list);
//     }
// }

//Square the elements of list

// import java.util.*;

// public class Practice {

//     static void squareAll(List<Integer> list) {
//         ListIterator<Integer> li = list.listIterator();

//         while (li.hasNext()) {
//             int x = li.next();       // read the element once
//             li.set(x * x);           // replace the element that next() just returned
//         }
//     }

//     public static void main(String[] args) {
//         List<Integer> list = new ArrayList<>();
//         list.add(1);
//         list.add(2);
//         list.add(3);
//         list.add(4);

//         squareAll(list);
//         System.out.println(list);
//     }
// }

// //
// import java.util.*;

// public class Practice {
//     public static void main(String[] args) {

//         // the set
//         Set<String> set = new HashSet<>();
//         set.add("a");
//         set.add("a");
//         set.add("b");

//         Iterator<String> setIt = set.iterator();
//         while (setIt.hasNext()) {
//             System.out.print(setIt.next() + " ");
//         }
//         System.out.println();

//         // the map
//         Map<String, Integer> map = new HashMap<>();
//         map.put("a", 1);
//         map.put("a", 5);
//         map.put("b", 2);

//         Iterator<Map.Entry<String, Integer>> mapIt = map.entrySet().iterator();
//         while (mapIt.hasNext()) {
//             Map.Entry<String, Integer> e = mapIt.next();
//             System.out.println(e.getKey() + " -> " + e.getValue());
//         }
//     }
// }

//