import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WorkerTest {

    private Worker w;

    @BeforeEach
    void setUp()
    {
        w = new Worker("001", "Bilbo", "Baggins", "Mr.", 1989, 35.0);
    }

    @Test
    void setHourlyPayRate() {
        Worker w = new Worker("W001", "Bilbo", "Baggins", "Mr.", 1989, 20.0);
        w.setHourlyPayRate(25.0);
        assertEquals(1000.0, w.calculateWeeklyPay(40), 0.001);

    }

    @Test
    void calculateWeeklyPay() {
        Worker w = new Worker("W002", "Frodo", "Baggins", "Mr.", 1995, 30.0);
        double pay = w.calculateWeeklyPay(45);
        assertEquals(1425.0, pay, 0.001);
    }

    @Test
    void displayWeeklyPay() {
        Worker w = new Worker("W003", "Samwise", "Gamgee", "Mr.", 1992, 22.0);
        w.displayWeeklyPay(40);

    }


    @Test
    void testToString() {
        String s = w.toString();
        assertTrue(s.contains("Bilbo"));
        assertTrue(s.contains("Baggins"));
        assertTrue(s.contains("1989"));
        assertTrue(s.contains("001"));
        assertTrue(s.contains("hourly"));
    }

    @Test
    void toCSVDataString() {
        String csv = w.toCSVDataString();
        assertEquals("001,Bilbo,Baggins,Mr.,1989,35.0", csv);
    }

    @Test
    void toXMLDataString() {
        String xml = w.toXMLDataString();
        assertTrue(xml.startsWith("<Worker>"));
        assertTrue(xml.contains("<IDNum>001</IDNum>"));
        assertTrue(xml.contains("<firstName>Bilbo</firstName>"));
        assertTrue(xml.contains("<lastName>Baggins</lastName>"));
        assertTrue(xml.contains("<title>Mr.</title>"));
        assertTrue(xml.contains("<YOB>1989</YOB>"));
        assertTrue(xml.contains("<hourlyPayRate>35.0</hourlyPayRate>"));
        assertTrue(xml.endsWith("</Worker>"));
    }

    @Test
    void toJSONDataString() {
        String json = w.toJSONDataString();
        assertTrue(json.startsWith("{"));
        assertTrue(json.contains("\"IDNum\":\"001\""));
        assertTrue(json.contains("\"firstName\":\"Bilbo\""));
        assertTrue(json.contains("\"lastName\":\"Baggins\""));
        assertTrue(json.contains("\"title\":\"Mr.\""));
        assertTrue(json.contains("\"YOB\":1989"));
        assertTrue(json.contains("\"hourlyPayRate\":35.0"));
        assertTrue(json.endsWith("}"));
    }
}