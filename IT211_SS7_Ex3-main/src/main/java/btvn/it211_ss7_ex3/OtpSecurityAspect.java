package btvn.it211_ss7_ex3;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    // Pointcut quét các hàm được gắn @RequiresOTP và lấy tham số có tên là "otp"
    // Giả định rằng tham số cuối cùng chứa mã OTP có tên biến là 'otp'
    @Before("@annotation(btvn.it211_ss7_ex3.RequiresOTP) && args(.., otp)")
    public void validateOtpBeforeTransaction(JoinPoint joinPoint, String otp) {

        System.out.println("LOG AOP: Đang kiểm tra bảo mật cho hàm " + joinPoint.getSignature().getName());

        // 1. XỬ LÝ BẪY DỮ LIỆU: OTP null hoặc rỗng
        if (otp == null || otp.trim().isEmpty()) {
            throw new IllegalArgumentException("!! GIAO DỊCH BỊ TỪ CHỐI !! Mã OTP không được để trống.");
        }

        // 2. LOGIC KIỂM TRA OTP (Giả lập OTP đúng là "123456")
        if (!"123456".equals(otp)) {
            throw new SecurityException("!! GIAO DỊCH BỊ TỪ CHỐI !! Sai mã OTP.");
        }

        // Nếu qua được 2 vòng if này, Spring AOP sẽ cho phép phương thức gốc chạy.
        System.out.println("LOG AOP: OTP hợp lệ, cho phép giao dịch.");
    }
}
