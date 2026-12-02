package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testApplicationMessage() {

        String result = App.getMessage();

        assertEquals(
            "Hello from Java 21 Maven CI Pipeline!",
            result
        );
    }
}
