import java.util.Scanner;

public class DigitalLibraryIdentificationCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String original = sc.next();
        boolean[] seen = new boolean[26];
        StringBuilder uniqueCode = new StringBuilder();
        int removed = 0;

        for (int i = 0; i < original.length(); i++) {
            char ch = original.charAt(i);
            int index = ch - 'a';
            if (!seen[index]) {
                seen[index] = true;
                uniqueCode.append(ch);
            } else {
                removed++;
            }
        }

        System.out.println(uniqueCode);
        System.out.println(removed);
        sc.close();
    }
}
