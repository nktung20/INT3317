public class TicketCalculator {

    public static String calTicketPrice(String buyer, int day, String seat) {
        // input validation
        if (!buyer.equals("Trẻ nhỏ") && !buyer.equals("HSSV") && !buyer.equals("Người lớn")) {
            return "Lỗi: Invalid buyer input";
        }
        if (day < 2 || day > 8) {
            return "Lỗi: Invalid day input";
        }
        if (!seat.equals("STANDARD") && !seat.equals("VIP") && !seat.equals("KING")) {
            return "Lỗi: Invalid seat input";
        }

        int basePrice = 0;
        if (day >= 2 && day <= 5) { 
            basePrice = buyer.equals("Người lớn") ? 80000 : 70000;
        } else if (day == 6) { 
            basePrice = buyer.equals("Người lớn") ? 70000 : 60000;
        } else { 
            basePrice = buyer.equals("Người lớn") ? 90000 : 80000;
        }

        int extra = 0;
        if (seat.equals("VIP")) {
            extra = 10000;
        } else if (seat.equals("KING")) {
            extra = 20000;
        }

        return (basePrice + extra) + "đ";
    }
}
