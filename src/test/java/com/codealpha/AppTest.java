package com.codealpha;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test
    void testGreeting() {
        App app = new App();
        assertNotNull(app.getGreeting());
        assertTrue(app.getGreeting().contains("CodeAlpha"));
    }

    @Test
    void testAddNumbers() {
        App app = new App();
        assertEquals(5, app.addNumbers(2, 3));
    }
}