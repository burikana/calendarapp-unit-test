package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.Test;
import org.junit.jupiter.api.*;

public class RoomTest {

    private Room room;

    @BeforeEach
    public void setUp() {
        room = new Room("ConferenceA");
    }

    @Test
    public void testIsAvailable_WhenFree() {
        assertTrue(room.isAvailable("2025-10-09", "09:00", "10:00"));
    }

    @Test
    public void testIsAvailable_WhenBusy() {
        room.book("2025-10-09", "09:00", "10:00");
        assertFalse(room.isAvailable("2025-10-09", "09:30", "09:45"));
    }

    @Test
    public void testRoomName_NotNull() {
        assertNotNull(room.getName());
    }
}