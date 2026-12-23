import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Lab08 {
    public static void main(String[] args){
        Set<String> mySet = new MySet<>();
        mySet.add("apple");
        mySet.add("banana");

        Set<String> hashSet = new HashSet<>();
        hashSet.add("apple");
        hashSet.add("banana");

        Set<String> treeSet = new TreeSet<>();
        treeSet.add("apple");
        treeSet.add("banana");

        IO.println("equals , hashCode");
        IO.println("mySet.equals(hashSet) : " + mySet.equals(hashSet));
        IO.println("hashSet.equals(mySet) : " + hashSet.equals(mySet));
        IO.println("mySet.equals(treeSet) : " + mySet.equals(treeSet));
        IO.println("mySet hashCode : " + mySet.hashCode());
        IO.println("hashSet hashCode : " + hashSet.hashCode());
        IO.println("treeSet hashCode : " + treeSet.hashCode());
        IO.println();

        IO.println("toArray");
        Object[] arr1 = mySet.toArray();
        IO.print("toArray() : ");
        for (Object obj : arr1) {
            IO.print(obj + " ");
        }
        IO.println();

        String[] arr2 = mySet.toArray(new String[0]);
        IO.print("toArray(T[]) : ");
        for (String str : arr2) {
            IO.print(str + " ");
        }
        IO.println();
        IO.println();

        IO.println("ShortlexComparator");
        List<String> words = new ArrayList<>();
        words.add("abc");
        words.add("ACd");
        words.add("pineapple");
        words.add("GG");
        words.add("eZ");
        words.add("E");
        words.add("D");

        Collections.sort(words, new ShortlexComparator());
        IO.print("Sorted words : ");
        for (String w : words) {
            IO.print(w + " ");
        }
        IO.println();
        IO.println();

        Set<String> s1 = new MySet<>();
        s1.add("apple");
        s1.add("banana");

        Set<String> s2 = new MySet<>();
        s2.add("a");

        Set<String> s3 = new MySet<>();
        s3.add("cd");
        s3.add("eF");

        Set<String> s4 = new HashSet<>();
        s4.add("watermelon");
        s4.add("mango");

        List<Set<String>> listOfSets = new ArrayList<>();
        listOfSets.add(s1);
        listOfSets.add(s2);
        listOfSets.add(s3);
        listOfSets.add(s4);

        Comparator<Set<String>> shortlexSetCmp = MySet.setComparator(new ShortlexComparator());
        Collections.sort(listOfSets, shortlexSetCmp);

        IO.println("setComparator");
        for (Set<String> s : listOfSets) {
            for (String item : s) {
                IO.print(item + " ");
            }
            IO.println();
        }
    }
}
