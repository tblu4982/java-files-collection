public class reverseWord{
    public static String reverse (String word){
        // terminating condition
        if (word == null || word.length() <= 1){
            return word;
        }

        System.out.println(word);

        int length = word.length();
        // recursive call + increment/decrement
        return word.charAt(length - 1) + reverse(word.substring(0, length - 1));
    }

    // Passed Word      Return Value
    // Virginia         a + reverse()
    // Virgini          i + reverse()
    // Virgin           n + reverse()
    // Virgi            i + reverse()
    // Virg             g + reverse()
    // Vir              r + reverse()
    // Vi               i + reverse()
    // V                V + reverse()

    public static void main (String[] args){
        String var = "Virginia";
        String reversed = reverse(var);

        System.out.println("Original: " + var);
        System.out.println("Reversed: " + var);
    }
}