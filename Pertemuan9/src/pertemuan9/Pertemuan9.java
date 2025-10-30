/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pertemuan9;
import java.util.ArrayList;
import java.util.Collections;

public class Pertemuan9 {

    public static void main(String[] args) {
        System.out.println("=== PBO Pertemuan 9 - ArrayList Demo ===\n");

        addTest();
        setTest();
        removeTest();
        getTest();
        sortTest();
    }

    // ---------------- ADD TEST ----------------
    static void addTest() {
        System.out.println(">>> AddTest <<<");

        ArrayList arr = new ArrayList();
        arr.add("Emily");
        arr.add("Bob");
        arr.add(20);
        arr.add("Cindy");
        arr.add(null);
        System.out.println("List 1: " + arr);

        ArrayList arr1 = new ArrayList();
        arr1.add("Emily");
        arr1.add("Bob");
        arr1.add("Cindy");
        System.out.println("List 2: " + arr1);
        System.out.println();
    }

    // ---------------- SET TEST ----------------
    static void setTest() {
        System.out.println(">>> SetTest <<<");

        ArrayList arr = new ArrayList();
        arr.add("Emily");
        arr.add("Bob");
        arr.add(20);
        arr.add("Cindy");
        arr.add(null);
        System.out.println("Before set(): " + arr);

        arr.set(4, "Deasy");
        System.out.println("After set():  " + arr);
        System.out.println();
    }

    // ---------------- REMOVE TEST ----------------
    static void removeTest() {
        System.out.println(">>> RemoveTest <<<");

        ArrayList<String> arr = new ArrayList<String>();
        arr.add("Andrew");
        arr.add("Bob");
        arr.add("Cella");
        arr.add("Denlie");
        arr.add(null);
        arr.add("Emely");
        System.out.println("Original: " + arr);

        arr.remove("Denlie");
        System.out.println("After removing 'Denlie': " + arr);

        arr.remove(3);
        System.out.println("After removing index 3: " + arr);
        System.out.println();
    }

    // ---------------- GET TEST ----------------
    static void getTest() {
        System.out.println(">>> GetTest <<<");

        ArrayList<String> arr = new ArrayList<String>();
        arr.add("Andrew");
        arr.add("Bob");
        arr.add("Cella");
        arr.add("Denlie");
        arr.add(null);
        arr.add("Emely");
        System.out.println("List: " + arr);

        String s = arr.get(1);
        System.out.println("At index 1 element is: " + s);
        System.out.println();
    }

    // ---------------- SORT TEST ----------------
    static void sortTest() {
        System.out.println(">>> SortTest <<<");

        ArrayList<Integer> arr = new ArrayList<Integer>();
        arr.add(4);
        arr.add(2);
        arr.add(3);
        arr.add(1);

        System.out.println("Before sorting: " + arr);
        Collections.sort(arr);
        System.out.println("After sorting:  " + arr);
        System.out.println();
    }
}
