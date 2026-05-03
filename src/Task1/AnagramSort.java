package Task1;

import java.util.Scanner;

public class AnagramSort {
    public static void run() {
        Scanner sc = new Scanner(System.in);

        String word1 = sc.nextLine();
        String word2 = sc.nextLine();

        word1 = word1.toLowerCase();
        word2 = word2.toLowerCase();

        word1 = new SortForAnagram().sortWord(word1);
        word2 = new SortForAnagram().sortWord(word2);

        if(word1.equals(word2)){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}
