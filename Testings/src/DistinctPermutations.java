import java.util.*;

public class DistinctPermutations {

    public static List<String> getDistinctPermutations(String s) {
        List<String> result = new ArrayList<>();
        char[] chars = s.toCharArray();
        Arrays.sort(chars); // Sort to group duplicates

        boolean[] used = new boolean[s.length()];
        backtrack(chars, new StringBuilder(), used, result);
        return result;
    }

    private static void backtrack(char[] chars, StringBuilder sb, boolean[] used, List<String> result) {
        if (sb.length() == chars.length) {
            result.add(sb.toString());
            return;
        }

        for (int i = 0; i < chars.length; i++) {
            // Skip used characters
            if (used[i]) continue;

            // Skip duplicates
//            if (i > 0 && chars[i] == chars[i - 1] && !used[i - 1]) continue;

            sb.append(chars[i]);
            used[i] = true;
            backtrack(chars, sb, used, result);
            used[i] = false;
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    // Example usage
    public static void main(String[] args) {
        String str = "aab";
        List<String> permutations = getDistinctPermutations(str);
        for (String p : permutations) {
            System.out.println(p);
        }
    }
}
