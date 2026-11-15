package DSA.SortNSearch;

public class SortingSentence {

    public static String sortSentence(String s) {

        String[] words = s.split(" ");

        String[] answer = new String[words.length];

        for (String word : words) {

            // Extract the position number
            int position = word.charAt(word.length() - 1) - '0';

            // Remove the position number
            String actualWord = word.substring(0, word.length() - 1);

            // Place word at its correct position
            answer[position - 1] = actualWord;
        }

        return String.join(" ", answer);
    }

    public static void main(String[] args) {

        String jumbled = "to3 birthday2 happy1 me4 ";

        System.out.println("Solved: " + sortSentence(jumbled));
    }
}


