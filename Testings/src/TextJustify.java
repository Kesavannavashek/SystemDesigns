import java.util.ArrayList;
import java.util.List;

public class TextJustify {
    public static void main(String[] args) {
        String[] words = {"This", "is", "an", "example", "of", "text", "justification."};
        int maxWidth = 16;
        System.out.println(fullJustify(words,maxWidth));
    }

    public static List<String> fullJustify(String[] words, int maxWidth) {
        List<String> res = new ArrayList<>();
        int i = 0, n = words.length;

        while (i < n) {
            int j = i + 1;
            int lineLength = words[i].length();

            // Figure out how many words fit in the current line
            while (j < n && lineLength + 1 + words[j].length() <= maxWidth) {
                lineLength += 1 + words[j].length();
                j++;
            }

            int totalWords = j - i;
            int totalSpaces = maxWidth - (lineLength - (totalWords - 1));
            StringBuilder sb = new StringBuilder();

            // Last line or line with only one word: left-justified
            if (j == n || totalWords == 1) {
                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) sb.append(' ');
                }
                // Fill remaining space at end
                while (sb.length() < maxWidth) sb.append(' ');
            } else {
                // Full justification
                int spaceSlots = totalWords - 1;
                int spaceWidth = totalSpaces / spaceSlots;
                int extraSpaces = totalSpaces % spaceSlots;

                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) {
                        sb.append(" ".repeat(spaceWidth));
                        if (extraSpaces-- > 0) sb.append(' ');
                    }
                }
            }

            res.add(sb.toString());
            i = j;
        }

        return res;
    }
}
