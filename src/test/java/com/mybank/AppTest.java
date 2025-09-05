package com.mybank;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    void testAccountCreation() {
        Account a = new Account(1, 5000);
        assertEquals(1, a.getCustomerId());
        assertEquals(5000, a.getBalance());
    }
}
