package spring_practice.basic_spring;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ApplicationContextTest {

    @Test
    void testApplication() {
        ApplicationContext context = new AnnotationConfigApplicationContext(TestConfiguration.class);
        Assertions.assertNotNull(context);
    }
}
