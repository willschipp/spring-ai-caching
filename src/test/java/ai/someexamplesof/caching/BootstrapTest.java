package ai.someexamplesof.caching;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
public class BootstrapTest {
    
    @Autowired
    ApplicationContext applicationContext;

    @Test
    void testStartup() {
        assertTrue(applicationContext.getBeanDefinitionCount() > 0);
    }

}
