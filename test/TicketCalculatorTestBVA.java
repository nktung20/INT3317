import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TicketCalculatorTestBVA {

    @Test
    public void testValidCases() {
        assertEquals("80000đ", TicketCalculator.calTicketPrice("Trẻ nhỏ", 5, "VIP"));
        assertEquals("90000đ", TicketCalculator.calTicketPrice("Người lớn", 5, "VIP"));
        assertEquals("80000đ", TicketCalculator.calTicketPrice("HSSV", 5, "VIP"));
        assertEquals("70000đ", TicketCalculator.calTicketPrice("HSSV", 5, "STANDARD"));
        assertEquals("90000đ", TicketCalculator.calTicketPrice("HSSV", 5, "KING"));
        assertEquals("80000đ", TicketCalculator.calTicketPrice("HSSV", 2, "VIP"));
        assertEquals("80000đ", TicketCalculator.calTicketPrice("HSSV", 3, "VIP"));
        assertEquals("90000đ", TicketCalculator.calTicketPrice("HSSV", 7, "VIP"));
        assertEquals("90000đ", TicketCalculator.calTicketPrice("HSSV", 8, "VIP"));
    }

    @Test
    public void testInvalidBuyer() {
        assertEquals("Lỗi: Invalid buyer input", TicketCalculator.calTicketPrice("Người già", 5, "VIP"));
    }

    @Test
    public void testInvalidSeat() {
        assertEquals("Lỗi: Invalid seat input", TicketCalculator.calTicketPrice("HSSV", 5, "BASIC"));
    }

    @Test
    public void testInvalidDay() {
        assertEquals("Lỗi: Invalid day input", TicketCalculator.calTicketPrice("HSSV", 1, "VIP"));
        assertEquals("Lỗi: Invalid day input", TicketCalculator.calTicketPrice("HSSV", 9, "VIP"));
    }
}
