/**
 * Допоміжний клас для створення відступів у дереві.
 * Один рівень вкладеності дорівнює двом пробілам.
 */
public class Indent {
    private static final int SPACES_PER_LEVEL = 2;

    private Indent() {
    }

    public static String spaces(int level) {
        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < level * SPACES_PER_LEVEL; i++) {
            builder.append(' ');
        }

        return builder.toString();
    }
}
