package duplicate_element;

import java.util.*;

public class DuplicateCharacters {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	
        String str = sc.nextLine();
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.println("Duplicate characters:");

        for (char ch : map.keySet()) {
            if (map.get(ch) > 1) {
                System.out.println(ch);
            }
        }
    }
}
