package edu.sc.csce747.MeetingPlanner;

/*package com.example.calendar;*/

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class EmployeeTest {

    private Employee emp;

    @BeforeEach
    public void init() {
        emp = new Employee("G-Dragon");
    }

    @Test
    public void testEmployeeName() {
        assertEquals("G-Dragon", emp.getName());
    }

    @Test
    public void testIsAvailable_Free() {
        assertTrue(emp.isAvailable("2025-10-09", "14:00", "15:00"));
    }

    @Test
    public void testIsAvailable_Busy() {
        emp.bookMeeting("2025-10-09", "14:00", "15:00");
        assertFalse(emp.isAvailable("2025-10-09", "14:30", "14:45"));
    }
}
