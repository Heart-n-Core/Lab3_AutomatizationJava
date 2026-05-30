package ukma.automatization;

import org.gradle.api.Plugin;
import org.gradle.api.Project;

/**
 * @author Ivan Sosniuk
 */
public class Tab4jPlugin implements Plugin<Project> {

    @Override
    public void apply(Project project) {
        project.getTasks().register("checkTabbing", CheckTabbingTask.class, task -> {
            task.getIndentSize().convention(4);
        });

        project.getTasks().register("fixTabbing", FixTabbingTask.class, task -> {
            task.getIndentSize().convention(4);
            task.dependsOn("checkTabbing");
        });
    }
}