package com.akama67.templatetestcontainers;

import com.akama67.templatetestcontainers.container.PostgresTestContainer;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
public abstract class IntegrationBaseTest {

    @BeforeAll
    static void initContainer() {
        PostgresTestContainer.getInstance().start();
    }
}
