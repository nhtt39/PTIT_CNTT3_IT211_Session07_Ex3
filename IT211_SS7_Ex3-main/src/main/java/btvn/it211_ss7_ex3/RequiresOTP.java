package btvn.it211_ss7_ex3;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD) // Chỉ áp dụng cho Method (phương thức)
@Retention(RetentionPolicy.RUNTIME) // Tồn tại trong lúc runtime để AOP có thể đọc được
public @interface RequiresOTP {
    // Annotation đánh dấu, không cần chứa logic bên trong
}
