import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TicketCalculatorTestCFT {
   
    @Test
    public void test01() {
        assertEquals("Lỗi: Invalid buyer input",
            TicketCalculator.calTicketPrice("Trẻ em", 3, "VIP"));
    }

    @Test
    public void test02() {
        assertEquals("Lỗi: Invalid day input",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 1, "VIP"));
    }

    @Test
    public void test03() {
        assertEquals("Lỗi: Invalid seat input",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 3, "BASIC"));
    }

    @Test
    public void test04() {
        assertEquals("80000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 3, "VIP"));
    }

    @Test
    public void test05() {
        assertEquals("80000đ",
            TicketCalculator.calTicketPrice("Người lớn", 3, "STANDARD"));
    }

    @Test
    public void test06() {
        assertEquals("90000đ",
            TicketCalculator.calTicketPrice("Người lớn", 3, "VIP"));
    }

    @Test
    public void test07() {
        assertEquals("70000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 6, "VIP"));
    }

    @Test
    public void test08() {
        assertEquals("80000đ",
            TicketCalculator.calTicketPrice("Người lớn", 6, "VIP"));
    }

    @Test
    public void test09() {
        assertEquals("100000đ",
            TicketCalculator.calTicketPrice("Người lớn", 7, "VIP"));
    }

    @Test
    public void test10() {
        assertEquals("90000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 7, "VIP"));
    }
}
