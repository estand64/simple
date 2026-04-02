package com.example.simple.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SimpleServiceTest {
    private final SimpleService service;

    public SimpleServiceTest(){
        service = new SimpleService();
    }

    @Test
    public void verifyAdd(){
        var total = service.add(2, 2);
        assertEquals(total, 4);
    }
}
