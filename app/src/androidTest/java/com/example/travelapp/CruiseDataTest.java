package com.example.travelapp;

import static org.junit.Assert.assertEquals;
import com.example.travelapp.Domains.PopularDomain;
import org.junit.Test;

public class CruiseDataTest {
    @Test
    public void testCruiseObjectCreation() {
        // Тестваме дали обекта се създава правилно с параметрите
        PopularDomain cruise = new PopularDomain("Дубай", "ОАЕ", "Описание", 0, true, 4.9, "pic", "pic", true, 1700, "Круизи");

        assertEquals("Дубай", cruise.getTitle());
        assertEquals(1700, cruise.getPrice());
        assertEquals("Круизи", cruise.getCategory());
    }
}