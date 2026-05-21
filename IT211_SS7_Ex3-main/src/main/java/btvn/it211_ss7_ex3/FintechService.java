package btvn.it211_ss7_ex3;

import org.springframework.stereotype.Service;

@Service
public class FintechService {

    // Đánh dấu cần OTP
    @RequiresOTP
    public String withdraw(double amount, String otp) {
        // Chỉ còn lại logic cốt lõi
        return "Rút tiền thành công: " + amount;
    }

    // Đánh dấu cần OTP
    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        // Chỉ còn lại logic cốt lõi
        return "Chuyển khoản thành công " + amount + " đến " + toUser;
    }

    // KHÔNG gắn annotation -> Không bị AOP chặn hỏi OTP
    public String getBalance(String accountId) {
        return "Số dư của bạn là: 1,000,000 VND";
    }
}
