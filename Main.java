import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string: ");
        String s1 = sc.nextLine();

        System.out.println("for s1 " + s1);
        frequency(s1);
    }

    private static void frequency(String s) {
        if (s.length() == 0) {
            System.out.println("Empty String");
            return;
        }

        ArrayList<CharOccur> occurences = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean found = false;

            // check if character already exists
            for (CharOccur o : occurences) {
                if (o.character == c) {
                    o.occurences += 1;
                    found = true;
                    break; // stop searching once found
                }
            }

            // if not found, add new entry
            if (!found) {
                occurences.add(new CharOccur(c, 1));
            }
        }

        // print results
        for (CharOccur o : occurences) {
            System.out.println(o.character + " " + o.occurences);
        }
    }
}

class CharOccur {
    char character;
    int occurences;

    CharOccur(char character, int occurences) {
        this.character = character;
        this.occurences = occurences;
    }
}
