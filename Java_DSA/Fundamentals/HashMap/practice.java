import java.util.*;


//1.Input and print the entered elements using hashmap
// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         HashMap<Integer,String> map = new HashMap<>();
//         int n =sc.nextInt();
//         for(int i=0;i<n;i++){
//             int id = sc.nextInt();
//             String Name = sc.next();
//             map.put(id,Name);
//         }
//         for(int id : map.keySet()){
//             System.out.print(id + "->" + map.get(id));
//         }
//     }
// }

// //2. Search student by roll number
// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();
//         HashMap<Integer,String> map = new HashMap<>();


//         for(int i=0;i<n;i++){
//             int id = sc.nextInt();
//             String name = sc.next();
//             map.put(id,name);
//         }

//         int search_index = sc.nextInt();

//         if(map.containsKey(search_index)){
//             System.out.print(map.get(search_index));
//         }
//         else{
//             System.out.println("Student not found !");
//         }
//     }
// }

//3. Count Frequency of Elements
// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();
//         HashMap<Integer,Integer> map = new HashMap<>();

//         for(int i=0;i<n;i++){
//             int num = sc.nextInt();
//             map.put(num,map.getOrDefault(num,0)+1);
//         }

//         for(int num : map.keySet()){
//             System.out.println(num+"->"+map.get(num));
//         }
//     }
// }

//4. Find first non repeating character in a string
// 

// 5. Find duplicate elements
// public class practice{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();
//         int arr[] = new int[n];

//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }

//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int elem : arr){
//             map.put(elem,map.getOrDefault(elem,0)+1);
//         }
        
//         for(int elem : map.keySet()){
//         if(map.get(elem)>1){
//             System.out.print(elem + " ");
//         }
//     }
//     }
// }

// public class HashMapMethodsDemo {
//     public static void main(String[] args) {
//         HashMap<Integer, String> students = new HashMap<>();

//         // 1. put(key, value): add or update
//         students.put(101, "Ravi");
//         students.put(102, "Priya");
//         students.put(103, "Aman");
//         System.out.println("1. After put: " + students);

//         String old = students.put(102, "Priyanka");   // key exists, so it updates
//         System.out.println("   put returned old value: " + old);
//         System.out.println("   After update: " + students);

//         // 2. get(key)
//         System.out.println("2. get(101): " + students.get(101));
//         System.out.println("   get(999): " + students.get(999));

//         // 3. containsKey(key)
//         System.out.println("3. containsKey(103): " + students.containsKey(103));
//         System.out.println("   containsKey(999): " + students.containsKey(999));

//         // 4. containsValue(value)
//         System.out.println("4. containsValue(\"Aman\"): " + students.containsValue("Aman"));
//         System.out.println("   containsValue(\"Zoya\"): " + students.containsValue("Zoya"));

//         // 5. getOrDefault(key, defaultValue)
//         System.out.println("5. getOrDefault(104, \"Unknown\"): " + students.getOrDefault(104, "Unknown"));
//         System.out.println("   getOrDefault(101, \"Unknown\"): " + students.getOrDefault(101, "Unknown"));

//         // 6. putIfAbsent(key, value)
//         System.out.println("6. putIfAbsent(104, \"Neha\"): " + students.putIfAbsent(104, "Neha"));
//         System.out.println("   putIfAbsent(101, \"Karan\"): " + students.putIfAbsent(101, "Karan"));
//         System.out.println("   Map now: " + students);

//         // 7. keySet()
//         System.out.println("7. keySet(): " + students.keySet());

//         // 8. values()
//         System.out.println("8. values(): " + students.values());

//         // 9. entrySet()
//         System.out.println("9. entrySet():");
//         for (Map.Entry<Integer, String> e : students.entrySet()) {
//             System.out.println("   " + e.getKey() + " -> " + e.getValue());
//         }

//         // 10. size()
//         System.out.println("10. size(): " + students.size());

//         // 11. remove(key)
//         System.out.println("11. remove(103): " + students.remove(103));
//         System.out.println("    remove(999): " + students.remove(999));
//         System.out.println("    Map now: " + students);

//         // 12. isEmpty()
//         System.out.println("12. isEmpty(): " + students.isEmpty());

//         // 13. clear()
//         students.clear();
//         System.out.println("13. After clear: " + students);
//         System.out.println("    isEmpty(): " + students.isEmpty());
//         System.out.println("    size(): " + students.size());
//     }
// }

//1. Nested maps
// import java.util.*;

// public class StudentMarks {
//     public static void main(String[] args) {

//         String[] records = {
//             "Ravi,Math,80",  "Ravi,Science,70",  "Ravi,English,90",
//             "Priya,Math,95", "Priya,Science,85", "Priya,English,75",
//             "Aman,Math,60",  "Aman,Science,90",  "Aman,English,80"
//         };

//         // Step 1: build the nested map
//         Map<String, Map<String, Integer>> students = new LinkedHashMap<>();

//         for (String r : records) {
//             String[] p = r.split(",");
//             String name = p[0];
//             String subject = p[1];
//             int marks = Integer.parseInt(p[2]);

//             students.putIfAbsent(name, new LinkedHashMap<>());
//             students.get(name).put(subject, marks);
//         }

//         // Step 2: total and average of each student
//         System.out.println("--- Student Results ---");
//         for (Map.Entry<String, Map<String, Integer>> e : students.entrySet()) {
//             int total = 0;
//             for (int m : e.getValue().values()) {
//                 total += m;
//             }
//             double avg = (double) total / e.getValue().size();
//             System.out.printf("%s -> Total = %d, Average = %.2f%n", e.getKey(), total, avg);
//         }

//         // Step 3: topper of each subject
//         Map<String, Integer> topMarks = new LinkedHashMap<>();
//         Map<String, String> topStudent = new LinkedHashMap<>();

//         for (Map.Entry<String, Map<String, Integer>> e : students.entrySet()) {
//             for (Map.Entry<String, Integer> s : e.getValue().entrySet()) {
//                 String subject = s.getKey();
//                 int marks = s.getValue();

//                 if (!topMarks.containsKey(subject) || marks > topMarks.get(subject)) {
//                     topMarks.put(subject, marks);
//                     topStudent.put(subject, e.getKey());
//                 }
//             }
//         }

//         System.out.println("--- Subject Toppers ---");
//         for (String subject : topMarks.keySet()) {
//             System.out.println(subject + " -> " + topStudent.get(subject) + " (" + topMarks.get(subject) + ")");
//         }
//     }
// }

//2
// import java.util.*;

// public class practice {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         String statement = "The cat and the hat and the bat";

//         // lowercase, strip punctuation, then split on whitespace
//         statement = statement.toLowerCase().replaceAll("[^a-z\\s]", "");
//         String[] words = statement.trim().split("\\s+");

//         HashMap<String, Integer> map = new HashMap<>();
//         for (String w : words) {
//             map.put(w, map.getOrDefault(w, 0) + 1);
//         }

//         int k = sc.nextInt();

//         // copy entries to a list and sort: higher count first, then alphabetical
//         List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());
//         list.sort((a, b) -> {
//             if (!a.getValue().equals(b.getValue())) {
//                 return b.getValue() - a.getValue();
//             }
//             return a.getKey().compareTo(b.getKey());
//         });

//         StringBuilder sb = new StringBuilder();
//         for (int i = 0; i < k && i < list.size(); i++) {
//             Map.Entry<String, Integer> e = list.get(i);
//             sb.append(e.getKey()).append("=").append(e.getValue());
//             if (i < k - 1 && i < list.size() - 1) sb.append(", ");
//         }

//         System.out.println(sb);
//     }
// }


//3. Election Winner Given a list of votes (names), print the winner and their vote count. 
// Break ties alphabetically. Example: [ravi, priya, ravi, aman, priya, ravi] → ravi = 3

// import java.util.*;

// public class practice {
//     public static void main(String[] args) {
//         HashMap<String, Integer> map = new HashMap<>();

//         String[] arr = {"Ravi", "Aman", "Ravi", "Shweta", "Ravi"};

//         // Step 1: count the votes (your code)
//         for (String word : arr) {
//             map.put(word, map.getOrDefault(word, 0) + 1);
//         }

//         // Step 2: find the winner
//         String winner = "";
//         int maxVotes = 0;

//         for (String name : map.keySet()) {
//             int votes = map.get(name);

//             // higher votes wins; on a tie, the alphabetically smaller name wins
//             if (votes > maxVotes || (votes == maxVotes && name.compareTo(winner) < 0)) {
//                 winner = name;
//                 maxVotes = votes;
//             }
//         }
//         System.out.println(winner + " = " + maxVotes);
//     }
// }


//
// import java.util.*;

// public class Practice {
//     public static void main(String[] args) {
//         String str = "Education";
//         str = str.toLowerCase();

//         HashMap<Character, Integer> vowelMap = new HashMap<>();

//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);

//             if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
//                 vowelMap.put(ch, vowelMap.getOrDefault(ch, 0) + 1);
//             }
//         }

//         System.out.println(vowelMap);
//     }
// }



// Marks Lookup

// import java.util.*;

// public class Practice {
//     public static void main(String[] args) {

//         HashMap<String, Integer> map = new HashMap<>();
//         Scanner sc = new Scanner(System.in);

//         for (int i = 0; i < 4; i++) {
//             String name = sc.nextLine();
//             int marks = Integer.parseInt(sc.nextLine());
//             map.put(name, marks);
//         }

//         String userInput = sc.nextLine();

//         if (map.containsKey(userInput)) {
//             System.out.println(userInput + "->" + map.get(userInput));
//         } else {
//             System.out.println(userInput + "->Not found");
//         }
//     }
// }


// Country Capital Finder

// import java.util.*;
// public class Practice {

//     static String findCapital(HashMap<String, String> map, String country) {
//         String ans = "";
//         if (map.containsKey(country)) {
//             ans = map.get(country);
//         } else {
//             ans = "Unknown";
//         }
//         return ans;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         HashMap<String, String> map = new HashMap<>();

//         int level = Integer.parseInt(sc.nextLine());
//         for (int i = 0; i < level; i++) {
//             String cntry = sc.nextLine();
//             String capital = sc.nextLine();
//             map.put(cntry, capital);
//         }

//         String enteredCountry = sc.nextLine();

//         System.out.println(findCapital(map, enteredCountry));
//     }
// }


//5.

// import java.util.*;

// public class Practice {

//     static int mostFrequent(int[] arr) {
//         HashMap<Integer, Integer> map = new HashMap<>();

//         // Step 1: count each number
//         for (int num : arr) {
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }

//         // Step 2: find the number with the highest count
//         int bestNum = arr[0];
//         int bestCount = 0;

//         for (int num : map.keySet()) {
//             int count = map.get(num);

//             // higher count wins; on a tie, the smaller number wins
//             if (count > bestCount || (count == bestCount && num < bestNum)) {
//                 bestNum = num;
//                 bestCount = count;
//             }
//         }

//         return bestNum;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int n = Integer.parseInt(sc.nextLine());
//         int[] arr = new int[n];
//         for (int i = 0; i < n; i++) {
//             arr[i] = Integer.parseInt(sc.nextLine());
//         }

//         System.out.println(mostFrequent(arr));
//     }
// }


//import java.util.*;

// public class Practice {

//     static List<String> duplicateWords(String sentence) {
//         // LinkedHashMap keeps words in the order they first appear
//         LinkedHashMap<String, Integer> map = new LinkedHashMap<>();

//         String[] words = sentence.toLowerCase().split(" ");

//         // Step 1: count each word
//         for (String word : words) {
//             map.put(word, map.getOrDefault(word, 0) + 1);
//         }

//         // Step 2: collect the words that appear more than once
//         List<String> result = new ArrayList<>();
//         for (String word : map.keySet()) {
//             if (map.get(word) > 1) {
//                 result.add(word);
//             }
//         }

//         return result;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         String sentence = sc.nextLine();
//         System.out.println(duplicateWords(sentence));
//     }
// }

//7 First unique character in String

// import java.util.*;

// public class Practice {

//     static char firstUnique(String str) {
//         HashMap<Character, Integer> map = new HashMap<>();

//         // Step 1: count each character
//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);
//             map.put(ch, map.getOrDefault(ch, 0) + 1);
//         }

//         // Step 2: walk the string in order, return the first character with count 1
//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);
//             if (map.get(ch) == 1) {
//                 return ch;
//             }
//         }

//         return '#';   // no unique character
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         String str = sc.nextLine();
//         System.out.println(firstUnique(str));
//     }
// }



//8. 
// import java.util.*;

// public class practice {

//     static HashMap<String, Integer> countByDepartment(String[][] pairs) {
//         String[] refined_arr = new String[pairs.length];

//         for (int i = 0; i < pairs.length; i++) {
//             refined_arr[i] = pairs[i][1];
//         }

//         HashMap<String, Integer> map = new HashMap<>();

//         for (int i = 0; i < refined_arr.length; i++) {
//             map.put(refined_arr[i], map.getOrDefault(refined_arr[i], 0) + 1);
//         }

//         return map;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int n = Integer.parseInt(sc.nextLine());
//         String[][] pairs = new String[n][2]; //Since one person can only apply for one dept

//         for (int i = 0; i < n; i++) {
//             String[] personAndDepartment = sc.nextLine().split(" ", 2);
//             pairs[i][0] = personAndDepartment[0];
//             pairs[i][1] = personAndDepartment[1];
//         }

//         System.out.println(countByDepartment(pairs));
//     }
// }

// // Month Finder

// import java.util.*;

// public class practice {

//     static String monthName(int month) {
//         HashMap<Integer, String> map = new HashMap<>();
//         map.put(1, "January");
//         map.put(2, "February");
//         map.put(3, "March");
//         map.put(4, "April");
//         map.put(5, "May");
//         map.put(6, "June");
//         map.put(7, "July");
//         map.put(8, "August");
//         map.put(9, "September");
//         map.put(10, "October");
//         map.put(11, "November");
//         map.put(12, "December");

//         return map.getOrDefault(month, "Invalid month");
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int month = Integer.parseInt(sc.nextLine());
//         System.out.println(monthName(month));
//     }
// }

//Cipher encoder

// import java.util.*;

// public class practice {

//     static String encode(String str, HashMap<Character, Character> cipher) {
//         StringBuilder sb = new StringBuilder();

//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);

//             // use the mapped character if there is one, otherwise keep the original
//             sb.append(cipher.getOrDefault(ch, ch));
//         }

//         return sb.toString();
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int n = Integer.parseInt(sc.nextLine());
//         HashMap<Character, Character> cipher = new HashMap<>();

//         for (int i = 0; i < n; i++) {
//             String[] parts = sc.nextLine().split(" ");   // "a @" -> {"a", "@"}
//             cipher.put(parts[0].charAt(0), parts[1].charAt(0));
//         }

//         String str = sc.nextLine();
//         System.out.println(encode(str, cipher));
//     }
// }



// public static void main(String[] args){
//     Scanner sc = new Scanner(System.in);

//     HashMap<String,Integer> map = new HashMap<>();

//     int size = sc.nextInt();
//     for(int i=0;i<size;i++){
//         String name = sc.nextLine();
//         int roll = sc.nextInt();
//         map.put(name,roll);
//     }
//     for(String n : map.keySet()){
//         System.out.print(map.get(n)+" ");
//     }
// }



