import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TicketCalculatorTestDTT {

    // 1
    @Test public void test01() {
        assertEquals("Lỗi: Invalid day input",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 1, "STANDARD"));
    }

    // 2
    @Test public void test02() {
        assertEquals("70000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 2, "STANDARD"));
    }

    // 3
    @Test public void test03() {
        assertEquals("80000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 2, "VIP"));
    }

    // 4
    @Test public void test04() {
        assertEquals("90000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 2, "KING"));
    }

    // 5
    @Test public void test05() {
        assertEquals("60000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 6, "STANDARD"));
    }

    // 6
    @Test public void test06() {
        assertEquals("70000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 6, "VIP"));
    }

    // 7
    @Test public void test07() {
        assertEquals("80000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 6, "KING"));
    }

    // 8
    @Test public void test08() {
        assertEquals("80000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 7, "STANDARD"));
    }

    // 9
    @Test public void test09() {
        assertEquals("90000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 7, "VIP"));
    }

    // 10
    @Test public void test10() {
        assertEquals("100000đ",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 7, "KING"));
    }

    // 11
    @Test public void test11() {
        assertEquals("Lỗi: Invalid day input",
            TicketCalculator.calTicketPrice("Trẻ nhỏ", 9, "STANDARD"));
    }

    // 12
    @Test public void test12() {
        assertEquals("Lỗi: Invalid day input",
            TicketCalculator.calTicketPrice("HSSV", 1, "STANDARD"));
    }

    // 13
    @Test public void test13() {
        assertEquals("70000đ",
            TicketCalculator.calTicketPrice("HSSV", 2, "STANDARD"));
    }

    // 14
    @Test public void test14() {
        assertEquals("80000đ",
            TicketCalculator.calTicketPrice("HSSV", 2, "VIP"));
    }

    // 15
    @Test public void test15() {
        assertEquals("90000đ",
            TicketCalculator.calTicketPrice("HSSV", 2, "KING"));
    }

    // 16
    @Test public void test16() {
        assertEquals("60000đ",
            TicketCalculator.calTicketPrice("HSSV", 6, "STANDARD"));
    }

    // 17
    @Test public void test17() {
        assertEquals("70000đ",
            TicketCalculator.calTicketPrice("HSSV", 6, "VIP"));
    }

    // 18
    @Test public void test18() {
        assertEquals("80000đ",
            TicketCalculator.calTicketPrice("HSSV", 6, "KING"));
    }

    // 19
    @Test public void test19() {
        assertEquals("80000đ",
            TicketCalculator.calTicketPrice("HSSV", 7, "STANDARD"));
    }

    // 20
    @Test public void test20() {
        assertEquals("90000đ",
            TicketCalculator.calTicketPrice("HSSV", 7, "VIP"));
    }

    // 21
    @Test public void test21() {
        assertEquals("100000đ",
            TicketCalculator.calTicketPrice("HSSV", 7, "KING"));
    }

    // 22
    @Test public void test22() {
        assertEquals("Lỗi: Invalid day input",
            TicketCalculator.calTicketPrice("HSSV", 9, "STANDARD"));
    }

    // 23
    @Test public void test23() {
        assertEquals("Lỗi: Invalid day input",
            TicketCalculator.calTicketPrice("Người lớn", 1, "STANDARD"));
    }

    // 24
    @Test public void test24() {
        assertEquals("80000đ",
            TicketCalculator.calTicketPrice("Người lớn", 2, "STANDARD"));
    }

    // 25
    @Test public void test25() {
        assertEquals("90000đ",
            TicketCalculator.calTicketPrice("Người lớn", 2, "VIP"));
    }

    // 26
    @Test public void test26() {
        assertEquals("100000đ",
            TicketCalculator.calTicketPrice("Người lớn", 2, "KING"));
    }

    // 27
    @Test public void test27() {
        assertEquals("70000đ",
            TicketCalculator.calTicketPrice("Người lớn", 6, "STANDARD"));
    }

    // 28
    @Test public void test28() {
        assertEquals("80000đ",
            TicketCalculator.calTicketPrice("Người lớn", 6, "VIP"));
    }

    // 29
    @Test public void test29() {
        assertEquals("90000đ",
            TicketCalculator.calTicketPrice("Người lớn", 6, "KING"));
    }

    // 30
    @Test public void test30() {
        assertEquals("90000đ",
            TicketCalculator.calTicketPrice("Người lớn", 7, "STANDARD"));
    }

    // 31
    @Test public void test31() {
        assertEquals("100000đ",
            TicketCalculator.calTicketPrice("Người lớn", 7, "VIP"));
    }

    // 32
    @Test public void test32() {
        assertEquals("110000đ",
            TicketCalculator.calTicketPrice("Người lớn", 7, "KING"));
    }

    // 33
    @Test public void test33() {
        assertEquals("Lỗi: Invalid day input",
            TicketCalculator.calTicketPrice("Người lớn", 9, "STANDARD"));
    }
}
