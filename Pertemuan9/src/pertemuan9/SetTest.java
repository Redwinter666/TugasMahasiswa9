/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan9;
import java.util.ArrayList;

public class SetTest {
    public static void main(String[] args) {
        // list 1 with default capacity 10
        ArrayList arr = new ArrayList();
        arr.add("Emily");
        arr.add("Bob");
        arr.add(20);
        arr.add("Cindy");
        arr.add(null);
        System.out.println(arr);

        // Call set() method to replace element null with "Deasy" at position 4
        arr.set(4, "Deasy");
        System.out.println(arr);
    }
}
