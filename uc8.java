import java.util.HashMap;
import java.util.Map;

public class uc8 {

    public static void main(String[] args) {

        Map<Character, String[]> patternMap = new HashMap<>();

        // Pattern for O
        patternMap.put('O', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        });

        // Pattern for P
        patternMap.put('P', new String[]{
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      ",
                "*      "
        });

        // Pattern for S
        patternMap.put('S', new String[]{
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        });

        String word = "OOPS";
        int height = 7;

        // Render banner using nested loops
        for (int row = 0; row < height; row++) {

            for (char ch : word.toCharArray()) {
                String[] pattern = patternMap.get(ch);
                System.out.print(pattern[row] + "   ");
            }

            System.out.println();
        }
    }
}