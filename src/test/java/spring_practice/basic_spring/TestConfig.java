package spring_practice.basic_spring;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestConfig {


    @Test
    void TestSingleton() {

        var database1 = Database.getInstance();
        var database2 = Database.getInstance();

        Assertions.assertSame(database1, database2);
    }
}
