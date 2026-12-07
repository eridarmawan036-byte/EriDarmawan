

import java.util.LinkedList;

public class SampleLinkedList {
    public static void main(String[] args) {
        LinkedList<String> students = new LinkedList<String>();

        students.add("Arwa");
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.add("Neva");

        System.out.print(students.get(2)); // mengambil data berdasarkan index
        System.out.print(students.size()); // menghitung jumlah data

        for (String name : students) { // foreach di Java
            System.out.println(name);
        }

        students.remove(3); // menghapus Joseph, Neva bergeser ke index 3

        for (String name : students) { // foreach di Java
            System.out.println(name);
        }

        students.set(3, "Dalia"); // mengganti data pada index 3

        for (String name : students) { // foreach di Java
            System.out.println(name);
        }

        students.clear(); // menghapus semua data
        System.out.print(students.size()); // menampilkan jumlah data
    }
}