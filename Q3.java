package AdvanceJava;

import java.util.ArrayList;
import java.util.Iterator;

public class Q3 {
    public static void main(String[] args) {
        // Create an ArrayList of roll numbers
        ArrayList<Integer> rollNumbers = new ArrayList<>();

        // Add some roll numbers
        rollNumbers.add(101);
        rollNumbers.add(102);
        rollNumbers.add(103);
        rollNumbers.add(104);
        rollNumbers.add(105);
        rollNumbers.add(106);

        // Use an Iterator
        Iterator<Integer> it = rollNumbers.iterator();

        System.out.println("Even Roll Numbers:");
        while (it.hasNext()) {
            int roll = it.next();
            if (roll % 2 == 0) {
                System.out.println(roll);
            }
        }
    }
}