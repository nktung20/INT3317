public class TicketCalculator {

    public static String calTicketPrice(String buyer, int day, String seat) {                                              //0
        // input validation
        if (!buyer.equals("Trẻ nhỏ") && !buyer.equals("HSSV") && !buyer.equals("Người lớn")) {  //1
            return "Lỗi: Invalid buyer input";                                                                             //2
        }                                                                                                                  
        if (day < 2 || day > 8) {                                                                                          //3
            return "Lỗi: Invalid day input";                                                                               //4
        }                                                                                                                  
        if (!seat.equals("STANDARD") && !seat.equals("VIP") && !seat.equals("KING")) {          //5
            return "Lỗi: Invalid seat input";                                                                              //6             
        }                                                                                                                  

        int basePrice = 0;                                                                                                 //7
        if (day >= 2 && day <= 5) {                                                                                        //8
            if (buyer.equals("Người lớn")) {                                                                      //9
                basePrice = 80000;                                                                                         //10
            }                     
            else {
                basePrice = 70000;                                                                                         //11
            }                          
        } else if (day == 6) {                                                                                             //12     
            if (buyer.equals("Người lớn")) {                                                                      //13
                basePrice = 70000;                                                                                         //14
            }                     
            else {
                basePrice = 60000;                                                                                         //15
            }                                       
        } else {                                                                                    
            if (buyer.equals("Người lớn")) {                                                                      //16
                basePrice = 90000;                                                                                         //17
            }                     
            else {
                basePrice = 80000;                                                                                         //18
            }                                           
        }

        int extra = 0;                                                                                                     //19
        if (seat.equals("VIP")) {                                                                                 //20
            extra = 10000;                                                                                                 //21
        } else if (seat.equals("KING")) {                                                                         //22
            extra = 20000;                                                                                                 //23
        }

        return (basePrice + extra) + "đ";                                                                                  //24
    }
}
