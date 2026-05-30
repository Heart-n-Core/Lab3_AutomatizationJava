package ukma.automatization;

import org.gradle.api.DefaultTask;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.InputDirectory;
import org.gradle.api.tasks.TaskAction;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

import static ukma.automatization.TabbingUtils.findSourceCodeFiles;

public abstract class CheckTabbingTask extends DefaultTask {

    @Input
    public abstract Property<Integer> getIndentSize();

    @InputDirectory
    public abstract Property<File> getSourceDir();

    public CheckTabbingTask() {
        getIndentSize().convention(4);
        getSourceDir().convention(
            getProject().file("src/main/java")
        );
    }

    @TaskAction
    public void check() throws Exception {
        File root = getSourceDir().get();
        int indent = getIndentSize().get();

        int issues = 0;
        for (File file : findSourceCodeFiles(root)) {
            List<String> lines = Files.readAllLines(file.toPath());

            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);
                if (!TabbingUtils.validateIndent(line, indent)) {
                    issues++;
                    getLogger().warn("{}:{} invalid indentation (not divisible by {})", file.getName(), i + 1, indent);
                }
            }
        }

        getLogger().lifecycle("Found {} indentation issues", issues);
    }
}