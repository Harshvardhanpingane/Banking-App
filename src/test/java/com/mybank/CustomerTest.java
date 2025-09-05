package com.mybank;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Test
    void testCustomerCreation() {
        Customer c = new Customer("Harsh", "harsh@example.com");
        assertEquals("Harsh", c.getName());
        assertEquals("harsh@example.com", c.getEmail());
    }
}
