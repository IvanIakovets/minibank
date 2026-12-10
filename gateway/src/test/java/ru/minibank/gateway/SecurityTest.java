package ru.minibank.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import javax.swing.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SecurityTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void whenNoToken_thenUnauthorized() {
        webTestClient.get().uri("/test")
                .exchange()
                .expectStatus().isUnauthorized();
    }
}
