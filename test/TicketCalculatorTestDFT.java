import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TicketCalculatorTestDFT {
    @Test
    public void testInvalidBuyer() {
        assertEquals("Lỗi: Invalid buyer input", TicketCalculator.calTicketPrice("Khác", 3, "STANDARD"));
    }

    @Test
    public void testInvalidDay() {
        assertEquals("Lỗi: Invalid day input", TicketCalculator.calTicketPrice("Người lớn", 9, "VIP"));
    }

    @Test
    public void testInvalidSeat() {
        assertEquals("Lỗi: Invalid seat input", TicketCalculator.calTicketPrice("HSSV", 4, "ABC"));
    }

    @Test
    public void testWeekdayAdultNormal() {
        assertEquals("80000đ", TicketCalculator.calTicketPrice("Người lớn", 2, "STANDARD"));
    }

    @Test
    public void testWeekdayStudentKing() {
        assertEquals("90000đ", TicketCalculator.calTicketPrice("HSSV", 5, "KING"));
    }

    @Test
    public void testSaturdayAdultVIP() {
        assertEquals("80000đ", TicketCalculator.calTicketPrice("Người lớn", 6, "VIP"));
    }

    @Test
    public void testSaturdayChildNormal() {
        assertEquals("60000đ", TicketCalculator.calTicketPrice("Trẻ nhỏ", 6, "STANDARD"));
    }

    @Test
    public void testSundayAdultKing() {
        assertEquals("110000đ", TicketCalculator.calTicketPrice("Người lớn", 8, "KING"));
    }

    @Test
    public void testSundayStudentNormal() {
        assertEquals("80000đ", TicketCalculator.calTicketPrice("HSSV", 7, "STANDARD"));
    }
}
