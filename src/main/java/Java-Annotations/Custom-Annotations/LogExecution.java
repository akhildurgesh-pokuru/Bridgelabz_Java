/*
 * Creates a custom annotation for marking methods.
 * The annotation is available at runtime so that
 * reflection can read its message.
 */

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface LogExecution {

    String message() default "Method executed";
}