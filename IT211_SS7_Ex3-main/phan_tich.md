# Phân tích: Bảo mật động bằng Custom Annotation

**1. Định nghĩa Input / Output:**
- **Input:**
    - Các tham số của giao dịch (số tiền, người nhận, v.v.).
    - Mã OTP (String) do người dùng nhập. Có thể là hợp lệ, sai, chuỗi rỗng (`""`), hoặc `null` (Bẫy dữ liệu).
- **Output:**
    - Nếu OTP hợp lệ: Luồng chạy tiếp tục, trả về kết quả giao dịch thành công.
    - Nếu OTP rỗng, null hoặc sai: Ném ra ngoại lệ (Exception) để ngắt luồng ngay lập tức, báo lỗi bảo mật.

**2. Tại sao dùng Custom Annotation lại tối ưu hơn Pointcut quét theo tên hàm?**
- **Sự rõ ràng về mặt ý định (Explicit Intent):** Khi gắn `@RequiresOTP`, lập trình viên khai báo rõ ràng rằng hàm này CẦN bảo mật. Còn nếu dùng Pointcut theo tên (vd: quét các hàm có tiền tố `withdraw*`, `transfer*`), ý đồ bảo mật bị ẩn đi.
- **An toàn hơn (Giảm rủi ro sai sót):** Nếu dùng quy tắc tên hàm, một dev mới vào dự án có thể vô tình đặt tên hàm rút tiền là `processMoneyOut()`. Hàm này sẽ lọt qua Pointcut và không được bảo vệ. Ngược lại, nếu quy định dùng Annotation, dev chỉ cần gắn `@RequiresOTP` lên bất kỳ hàm nào nhạy cảm, không bị phụ thuộc vào cách đặt tên.
- **Tính linh hoạt:** Annotation có thể dễ dàng thêm hoặc gỡ bỏ. Giao dịch nào cần thì gắn, không cần thì tháo ra, không ảnh hưởng đến cấu trúc tên hàm đang có.