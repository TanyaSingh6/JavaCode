package String;


/*
public class helloString {
    public static void main(String[] args) {
//        char[] arr = {'T','a','n','y','a'}; //Tanya
//        for(int i=0;i<arr.length;i++){
//            System.out.print(arr[i]);
//        }
        String x = "Tanya Singh is a Developer";      //Tanya Singh is a Developer
        System.out.println(x);
    }
}
*/


import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;


/*
//Input and Output
public class helloString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter you name: ");
        String str = sc.next();
        System.out.print("Hi ");
        System.out.println(str);
    }
}
//        Enter you name: Tanya Singh
//        Hi Tanya
*/


/*
//Next line take input of all line
public class helloString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter you name: ");
        String str = sc.nextLine();
        System.out.print("Hi ");
        System.out.println(str);
    }
}
//        Enter you name: Tanya Singh
//        Hi Tanya Singh
*/


/*  //s.chatAt vales ko leta hai
public class helloString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "Tanya Singh";
        System.out.println(s.charAt(4));   //a       --and out of bound give error
        System.out.println(s.charAt(10));  //h
        int n = s.length();
        System.out.println(n);             //11
    }
}
*/

/*
public class helloString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        int n = s.length();
        int count = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (isVowel(ch) == true) count++;
        }
        System.out.println(count);
    }
    public static boolean isVowel(char ch) {
        if (ch == 'a' || ch == 'A') return true;
        if (ch == 'e' || ch == 'E') return true;
        if (ch == 'i' || ch == 'I') return true;
        if (ch == 'o' || ch == 'O') return true;
        if (ch == 'u' || ch == 'U') return true;
        return false;
    }
}
//Enter a string: Tanya Singh is a java Developer
//11
*/


/*
//indexof() and compareto()
public class helloString {
    public static void main(String[] args) {
        String s = "TanyaSingh";
        System.out.println(s.indexOf('a'));      //1
        System.out.println(s.indexOf('z'));       //-1       beacuse not present
        System.out.println(s.lastIndexOf('a'));   //4
        String a = "abc";      //if strings same then answer is 0   // if a = "abcgggg" --then answer is 4  or if b = abcggg with compare to a= abc--then answer if -3 because 3 is extra character
        String b = "dbc";
        System.out.println(a.compareTo(b));      //-1

        String e = "abc";
        String f = "abcggg";
        System.out.println(a.compareTo(f));


        String c = "Tanya Singh Developer";
        System.out.println(c.contains("lya"));
        System.out.println(c.startsWith("Tan"));
        System.out.println(c.endsWith("er"));
    }
}
//         1
//        -1
//        4
//        -3
//        -3
//        false
//        true
//        true
*/


/*
//toLowerCase  and toLowerCase
public class helloString {
    public static void main(String[] args) {
        String s = "Tanya Singh IS 20 Years Old";
    //    System.out.println(s.toLowerCase());
        String a = s.toLowerCase();
    //    s = s.toLowerCase();   //sout(s)--print
        System.out.println(a);
        System.out.println(s.toUpperCase());


        String c = "abc";
        String b = "xyz";
        System.out.println(c.concat(b));
//        c = c.concat(b);
//        System.out.println(c);

    }
}
//        tanya singh is 20 years old
//        TANYA SINGH IS 20 YEARS OLD
//        abcxyz
//        abcxyz
*/



/*
//Substring(i)  & substring(i,j)
public class helloString {
    public static void main(String[] args) {

//        String x = "";         //Empty string
//        System.out.println(x.length());
        String s = "abcde";
        System.out.println(s.substring(3));    //print 3 and after 3 index
        System.out.println(s.substring(1,4));       //print 1 to 3 ind

        //print all substring
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<=5;j++) {
                System.out.print(s.substring(i, j) + " ");
            }
            System.out.println();
        }
    }
}
//        de
//        bcd
//        a ab abc abcd abcde
//        b bc bcd bcde
//        c cd cde
//        d de
//        e
*/


/*
// +Operator
public class helloString {
    public static void main(String[] args) {
//        String a ="abc";
//        a = a.concat("xyz");
//        System.out.println(a);       //abcxyz

        String s = "abc";
        String t = "pqr";
        s = s+ t;
        System.out.println(s);      //abcpqr

        System.out.println("abc"+10+20);
        System.out.println(10+20+"abc");
    }
}
//  abcpqr
//  abc1020
//  30abc
*/


/*
//Take integer input and convert it into a String.
public class helloString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        String s = "" + n;
        System.out.println(s);
    }
}
//        Enter a number : 556    ==it create a string
//        556
*/


/*
//Total number of digits without loop
public class helloString{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
 //       String s = "" + n;
        String s = Integer.toString(n);        //for integerstring
        System.out.println(s);
        System.out.println(s.length());
    }

}
//        Enter a number : 5
//        5
//        1
*/


/*
//Interning and new keyword
public class helloString {
    public static void main(String[] args) {
        String s = "Tanya";
        String q = "Khushi";
        String t = new String("Gilli");     //this take a new space in memory
        //       s.charAt(0) = 'M'; //  Error
        //    s.charAt(2) = 'd';    //Error
        s = "Abhi";
        System.out.println(s);         //Abhi

//        int[] arr = {1,2,3};       // | --deep copy
// //       int[] brr = {1,2,3};     //  |
//        int[] brr = arr;
//        brr[0] =10;
//        System.out.println(arr[0]);    //1     //10 ans when brr = arr
    }
}
*/

/*
public class helloString {
    public static void main(String[] args) {
        String s = "hello";
        s = s.substring(0, 2) + 'y' + s.substring(3);     //heylo
        System.out.println(s);
    }
}
*/



//Input a string and updaye all the even positions in the string to character 'a' . consider 0-based indexing.

/*
public class helloString {
    public static void main(String[] args) {
        String s = "Tanya Singh";
        String str = "";         //create khali string
        str += "ewe";
        System.out.println(str);    //and make ewe string
    }
}
*/

/*
public class helloString {
    public static void main(String[] args) {
        String s = "Tanya Singh";
        String str = "";
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) str += 'a';
            else str += s.charAt(i);
        }
        System.out.println(str);
    }
}
//aaaya aiaga
*/




//Performance of Strings -- poor performance because of immuntability
/*
//equals() vs ==
public class helloString {
    public static void main(String[] args) {
        String s = "abcxyz";
        String a = "abcxyz";
        String b = new String(s);
        String t = "abc";
        t = t + "xyz";
        System.out.println(s==t);        //false   compare from address
        System.out.println(s==b);       //false
        System.out.println(s==a);       //true
        System.out.println(s.equals(b));       //true compare character by characters
    }
}
*/


/*
//String Builder
public class helloString {
    public static void main(String[] args) {
  //      String s = new String("Tanya");
        String s = "abc";
        StringBuilder b = new StringBuilder(s);        //it make s as a stringBuilder
        StringBuilder sb = new StringBuilder("Tanya");
        System.out.println(sb.length());                        //5
        StringBuilder x = new StringBuilder("");                //0
        StringBuilder y = new StringBuilder(10);     //10 is a capacity    ---"10" is a string if we right this way
        System.out.println(x.length());
        System.out.println(y.capacity());              //10 capacity
        System.out.println(x.capacity());               //16     x ki capacity 16 hai
    }
}
*/

/*
public class helloString {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("tanya");                //0
        StringBuilder tb = new StringBuilder("manya");
        System.out.println(sb.compareTo(tb));              //       7 ---or if i write khushi than answer is 41
        System.out.println(sb.reverse());                  //aynat

    }
}
*/



/*
public class helloString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();                   //string input liya
        StringBuilder sb = new StringBuilder(s);      //or usko sb me print kara denge            //method1
        System.out.println(sb);
        StringBuilder tb = new StringBuilder(sc.nextLine());                                  //method 2
        System.out.println(tb);
    }
}
//        jnljk
//        jnljk
//        nklm
//        nklm
*/


/*
//setCharAt()  in stringBuilder   char ke value ko set krta hai
public class helloString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(sc.nextLine());
        System.out.println(sb);
        sb.setCharAt(1,'a');
        System.out.println(sb);
    }
}
//        hello
//        hello
//        hallo
*/


/*
//Input a string and toggle all the characters of it.(Replace small case with capital case & vice verse)
public class helloString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(sc.nextLine());
        int n = sb.length();
        for (int i = 0; i < n; i++) {
            char ch = sb.charAt(i);     //first step take character-
            int ascii = (int) ch;
            if (ascii >= 65 && ascii <= 90) {          //capital
                ascii += 32;
                ch = (char) ascii;                        //you also write niche sirf ek bar me
                sb.setCharAt(i, ch);  // i per ch rakh do
            }
            else if (ascii >= 97 && ascii <= 122) {      //small
                ascii -= 32;
                ch = (char) ascii;                 //you also write niche sirf ek bar me
                sb.setCharAt(i, ch);
            }
        }
        System.out.println(sb);
    }
}
//        Tanya
//        tANYA
*/


/*
//append()
public class helloString {
    public static void main(String[] args) {
        StringBuilder s = new StringBuilder("Abc");
        System.out.println(s);
        s.append(35);
        System.out.println(s);
        s.append('*');
        System.out.println(s);
        s.append("xyz");
        System.out.println(s);
        char[] ch = {'r','a','g'};
        s.append(ch);
        System.out.println(s);
//        int[] arr = {1,2,3,4,5};   //-->does not work it print address
//        s.append(arr);
//        System.out.println(s);
        StringBuilder t = new StringBuilder("pqr");
        s.append(t);
        System.out.println(s);       //in stringbuilder s+="fgwf" not possible but it possible in string
    }
}
//        Abc35*xyzrag[I@7b23ec81  --when we try to print arr
//        -Abc
//        Abc35
//        Abc35*
//        Abc35*xyz
//        Abc35*xyzrag
//        Abc35*xyzragpqr
*/



/*
//insert() and deleteCharAt()
public class helloString {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("abcdef");
        System.out.println(sb);
        sb.deleteCharAt(3);
        System.out.println(sb);
        sb.append("xyz");
        System.out.println(sb.charAt(3));    //3 element is e
        sb.delete(2,5);        //2 se 4 tak ka delete
        System.out.println(sb);   //abyz -> abgyz
//        sb.setCharAt(2,'g');   //y se jagah pr g replace ho jayega    abyz   to   abgz
//        System.out.println(sb);
        sb.insert(2,'g');
        System.out.println(sb);  //abyz -> abgyz
        sb.insert(2,67);       //2 place pr 67 add ho jayega    //insert anything
        System.out.println(sb);
        sb.reverse();                 //it reverse the string
        System.out.println(sb);
    }
}
//        abcdef
//        abcef
//        e
//        abxyz
//        abgxyz
//        ab67gxyz
*/

//Take input a stringBuilder & reverse it without using builtin function


//reverse()
//Reverse each word in a given sentence.
/*
public class helloString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(sc.nextLine());
        reverse(sb, 0,sb.length()-1);
        System.out.println(sb);

    }
    public static void reverse(StringBuilder sb, int i, int j){
        while(i<=j){
            char temp = sb.charAt(i);
            sb.setCharAt(i,sb.charAt(j));
            sb.setCharAt(j,temp);
            i++; j--;
        }
    }
}
//        tanya singh is a software developer
//        repoleved erawtfos a si hgnis aynat
*/


/*
//reverse word by word
public class helloString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(sc.nextLine());
        int n = sb.length();
        int i = 0, j=0;
        while(j<n){
            if(sb.charAt(j)!=' ')j++;
            else{
                reverse(sb,i,j-1);
                i = j+1;       //take a loop or i ko waha le ke jao jaha next charater aata h
                j = i;

            }
        }
        reverse(sb,i,j-1);
        System.out.println(sb);
    }
    public static void reverse(StringBuilder sb, int i, int j){
        while(i<=j){
            char temp = sb.charAt(i);
            sb.setCharAt(i,sb.charAt(j));
            sb.setCharAt(j,temp);
            i++; j--;
        }
    }
}
//        Tanya singh is a software developer
//        aynaT hgnis si a erawtfos repoleved
*/


/*
//Sorting a string
public class helloString {
    public static void main(String[] args) {
        String s = "tanya";
        char[] ch = s.toCharArray();           //string first change to character Array s in ch
 //       char[] ch = {'z','g','a','y'};
        for(char ele: ch){
            System.out.print(ele);
        }
        System.out.println();
        Arrays.sort(ch);
        for(char ele : ch){
            System.out.print(ele);
        }
        System.out.println();
        StringBuilder sb = new StringBuilder("garg");
        char[] arr = sb.toString().toCharArray();  //string builder first change in array then change in char
        Arrays.sort(arr);

    }
}
    //    zgay
 //       agyz

//        tanya     --agr capital T hoga to sort hone ke baad bhi T aage hoga
//        aanty
*/



/*
//Given two string s and t, return true if t is in an anagram of s, and false othersise .
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        char[] a = s.toCharArray();
        char[] b = t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        for(int i=0;i<a.length;i++){
            if(a[i]!=b[i]) return false;
        }
        return true;
    }
}
*/


/*
public class helloString{
    public static void main(String[] args) {
        String[] arr = {"Tanya","Khushi","Abhi","Mahadev"};
    }
}
*/


/*
//Given a string consisting of lowercase English alphabets. Print the character that is occuring most number of times.
public class helloString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int[] freq = new int[26];        //freq ka array    //all elemevt is 0
        //0-a, 1-b, 2-c,.....25-z
        for(int i= 0;i<s.length();i++){
            char ch = s.charAt(i);
            int idx = (int)ch - 97;
            freq[idx]++;      //0 se 1 --1 increased hoga
            freq[(int)s.charAt(i)-97]++;
        }
        int maxFreq = -1;
        for(int i=0;i<freq.length;i++){
            maxFreq = Math.max(maxFreq,freq[i]);
        }
        for(int  i=0;i<freq.length;i++){
            if(freq[i]==maxFreq){
                char ch = (char)(i+97);
                System.out.print(ch+" ");
            }
        }
    }
}
//        tttaaaaanya
//                a
*/


/*
//Given two strings s and t, determine if they are isomorphic
class Solution {
    public boolean isIsomorphic(String s, String t) {
        char[] a =new char[128];     //total character id 128 icluding s = !@efh
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            char dh = t.charAt(i);
            int idx = (int)ch;
            if(a[idx]=='\0') a[idx] = dh;
            else{
                if(a[idx]!=dh) return false;
            }
        }
        char[] b =new char[128];     //total character id 128 icluding s = !@efh
        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            char dh = s.charAt(i);
            int idx = (int)ch;
            if(b[idx]=='\0') b[idx] = dh;
            else{
                if(b[idx]!=dh) return false;
            }
        }
        return true;    //a[idx]= dh --true
    }
}*/

/*
class Solution {
    public boolean isIsomorphic(String s, String t) {
        char[] a =new char[128];     //total character id 128 icluding s = !@efh
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            char dh = t.charAt(i);
            int idx = (int)ch;
            if(a[idx]=='\0') a[idx] = dh;
            else{
                if(a[idx]!=dh) return false;
            }
        }
        for(int i=0;i<128;i++){     //phir se khali kiya hai hai
            a[i] = '\0';

        }
        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            char dh = s.charAt(i);
            int idx = (int)ch;
            if(a[idx]=='\0') a[idx] = dh;
            else{
                if(a[idx]!=dh) return false;
            }
        }
        return true;    //a[idx]= dh --true
    }
}
 */


/*
//PASS BY VALUE STRING
public class helloString {
    public static void main(String[] args) {
        String s = "Tanya";
        System.out.println(s);
        change(s);
        System.out.println(s);
    }
    public static void change(String s){
        s = "Khushi";
    }
}
//        Tanya --no changes
//        Tanya
*/



/*
//Given n string consisting of digits from 0 to 9.Return the string which has maximum value.
public class helloString {
    public static void main(String[] args) {
        String[] arr = {"1017889789", "76798", "87987","0078","78"};              //1017889789
        String maxS = arr[0];
        for (int i = 1; i < arr.length; i++) {
            maxS = max(maxS, arr[i]);
        }
        System.out.println(maxS);
    }
 //78   //0078
    public static String max(String a, String b) {     //two string is give and then compare which is max
        String s = purify(a), t = purify(b);      //|   teo string ko puripy karenge
        if (a.length() > t.length()) return a;
        if (a.length() < t.length()) return b;
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i)!=t.charAt(i)){            //if both character same
                if (s.charAt(i) > t.charAt(i)) return a;   //String s is use because we want return actual a value       --if char i is greater then char b then return
                else return b;
            }

        }
        if(a.length()>=b.length()) return a;   //agr a ki length greater hogi to return a
        else return b;

    }

    public static String purify(String s) {
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='0') return s.substring(i);   //jaha se char non zero hoga waha se substring return kr do
        }
        return s;
    }
}
*/


//Compress a given string    //2 variable / pointer technique
public class helloString {
    public static void main(String[] args) {
        String s = "aaaagggnkkkkM";
        char[] arr = s.toCharArray();      //change string to array
        String ans = "";
        int i = 0, j = 0;
        while(j<arr.length){
            if(arr[j]==arr[i]) j++;
            else{
                ans += arr[i];
                int len = j-i;
                if(len>1) ans += len;
                i = j;
            }
        }
        ans += arr[i];
        int len = j-i;
        if(len>1) ans += len;
        System.out.println(ans);
    }
}
//a4g3nk4M


//class Solution {
//    public int compress(char[] arr) {    //chars
//        String ans = "";
//        int i = 0, j = 0;
//        while(j<arr.length){
//            if(arr[j]==arr[i]) j++;
//            else{
//                ans += arr[i];    //we can also make a stringBuilder because every time a new string create
//                int len = j-i;
//                if(len>1) ans += len;
//                i = j;
//            }
//        }
//        ans += arr[i];
//        int len = j-i;
//        if(len>1) ans += len;
//        for(i=0;i<ans.length();i++){
//            arr[i] = ans.charAt(i);
//        }
//        return ans.length();
//
//    }
//}











