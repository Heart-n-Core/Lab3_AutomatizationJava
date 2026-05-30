package ukma.automatization;

import org.gradle.api.DefaultTask;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.InputDirectory;
import org.gradle.api.tasks.TaskAction;

import java.io.File;
import java.nio.file.Files;
import java.util.List;
import java.util.stream.Collectors;

import static ukma.automatization.TabbingUtils.findSourceCodeFiles;

public abstract class FixTabbingTask extends DefaultTask {

    @Input
    public abstract Property<Integer> getIndentSize();

    @InputDirectory
    public abstract Property<File> getSourceDir();

    public FixTabbingTask() {
        getIndentSize().convention(4);
        getSourceDir().convention(
            getProject().file("src/main/java")
        );
    }

    @TaskAction
    public void fix() throws Exception {
        File root = getSourceDir().get();
        int indent = getIndentSize().get();

        for (File file : findSourceCodeFiles(root)) {
            List<String> fixed = Files.readAllLines(file.toPath())
                .stream()
                .map(line -> TabbingUtils.fixIndent(line, indent))
                .collect(Collectors.toList());

            Files.write(file.toPath(), fixed);
        }
    }
}