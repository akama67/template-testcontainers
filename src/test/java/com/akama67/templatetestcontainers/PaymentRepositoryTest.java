package com.akama67.templatetestcontainers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class TransactionRepositoryTest extends IntegrationBaseTest {

    @Autowired
    TransactionRepository repository;

    @Test
    void shouldInsertAndReadRecord() {
        var entity = new PaymentEntity();
        entity.setMessageReferenceNumber("abc-123");
        entity.setStatus("CREATED");

        var saved = repository.save(entity);

        var fetched = repository.findById(saved.getId());

        assertThat(fetched).isPresent();
        assertThat(fetched.get().getMessageReferenceNumber()).isEqualTo("abc-123");
    }
}

