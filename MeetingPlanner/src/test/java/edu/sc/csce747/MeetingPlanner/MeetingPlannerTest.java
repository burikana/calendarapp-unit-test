package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.Test;

public class MeetingPlannerTest {

    private MeetingPlanner planner;
    private Room room;
    private Employee emp;

    @BeforeEach
    public void setUp() {
        planner = new MeetingPlanner();
        room = new Room("Room101");
        emp = new Employee("T.O.P");
    }

    // ---------- ЗӨВ ТЕСТҮҮД ----------

    @Test
    public void testAddMeeting_ValidData() {
        boolean result = planner.addMeeting("2025-10-10", "10:00", "11:00", room, emp);
        assertTrue(result, "Meeting should be added successfully");
    }

    // ---------- БУРУУ ТЕСТҮҮД ----------

    @Test
    public void testAddMeeting_InvalidDate() {
        assertThrows(IllegalArgumentException.class, () -> {
            planner.addMeeting("2025-02-35", "10:00", "11:00", room, emp);
        });
    }

    @Test
    public void testRoomUnavailable() {
        planner.addMeeting("2025-10-10", "10:00", "11:00", room, emp);
        assertThrows(RuntimeException.class, () -> {
            planner.addMeeting("2025-10-10", "10:30", "11:30", room, emp);
        });
    }

    @Test
    public void testEmployeeBusy() {
        planner.addMeeting("2025-10-10", "10:00", "11:00", room, emp);
        boolean result = planner.addMeeting("2025-10-10", "10:30", "11:30", room, emp);
        assertFalse(result, "Employee should be busy at this time");
    }

    @Test
    public void testNullInputs() {
        assertThrows(NullPointerException.class, () -> {
            planner.addMeeting(null, null, null, null, null);
        });
    }
}
