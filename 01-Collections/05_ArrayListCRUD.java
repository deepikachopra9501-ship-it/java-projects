import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Aman");
        names.add("Riya");
        names.add("Karan");
        System.out.println("Original: " + names);

        names.set(1, "Priya");
        System.out.println("Updated: " + names);

        names.remove("Karan");
        System.out.println("After delete: " + names);

        System.out.println("Search Aman: " + names.contains("Aman"));
    }
}
