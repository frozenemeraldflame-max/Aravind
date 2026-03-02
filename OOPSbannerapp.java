import java.util.HashMap;
import java.util.Map;

public class OOPSbannerapp {

    private static final Map<Character, String[]> patternMap = new HashMap<>();

    private static void initializePatterns() {

        patternMap.put('O', new String[]{
                " ***** ",
                " ** ** ",
                "**   **",
                "**   **",
                "**   **",
                " ** ** ",
                " ***** "
        });

        patternMap.put('P', new String[]{
                "****** ",
                "**   **",
                "**   **",
                "****** ",
                "**     ",
                "**     ",
                "**     "
        });

        patternMap.put('S', new String[]{
                " ****** ",
                "**      ",
                "**      ",
                " *****  ",
                "     ** ",
                "     ** ",
                " ****** "
        });
    }

    private static void renderBanner(String word) {

        int height = 7;

        for (int row = 0; row < height; row++) {

            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {

                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    line.append(pattern[row]).append("  ");
                } else {
                    line.append("       "); // Space for unknown characters
                }
            }

            System.out.println(line);
        }
    }

    public static void main(String[] args) {

        initializePatterns();

        String word = "OOPS";

        renderBanner(word);
    }
}