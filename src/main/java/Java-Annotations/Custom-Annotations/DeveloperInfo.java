/*
 * Creates a custom annotation named DeveloperInfo.
 * It stores information about the developer and project.
 */

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface DeveloperInfo {

    String developer();

    String project();

    String version() default "1.0";
}