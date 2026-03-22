import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       ArrayList<String> list = new ArrayList<>();

       System.out.println("Enter elements for the ArrayList (type 'done' to finish):");

       while (true) {
        String input = sc.nextLine();
        if (input.equalsIgnoreCase("done")) {
            break;
        }
        list.add(input);
       }

       System.out.println("Original ArrayList: " + list);

       Collections.reverse(list);
    
       System.out.println("Reversed ArrayList: " + list);

       sc.close();
    }
}

