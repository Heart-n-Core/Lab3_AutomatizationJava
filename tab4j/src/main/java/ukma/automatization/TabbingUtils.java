package ukma.automatization;

import java.io.File;
import java.io.IOException;

public class TabbingUtils {

    public static Iterable<File> findSourceCodeFiles(File root) throws IOException {
        return java.nio.file.Files.walk(root.toPath())
                .map(java.nio.file.Path::toFile)
                .filter(f -> f.isFile())
                .filter(f -> f.getName().endsWith(".java"))
                .toList();
    }

    public static int countBeginSpaces(String line) {
        int count = 0;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == ' ') {
                count++;
            } else if (c == '\t') {
                count += 4;
            } else {
                break;
            }
        }

        return count;
    }

    public static boolean validateIndent(String line, int indent) {
        return countBeginSpaces(line) % indent == 0;
    }

    public static String fixIndent(String line, int indent) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < (countBeginSpaces(line) / indent) * indent; i++) {
            sb.append(' ');
        }
        int i = 0;
        while (i < line.length() && (line.charAt(i) == ' ' || line.charAt(i) == '\t')) {
            i++;
        }
        sb.append(line.substring(i));
        return sb.toString();
    }
}