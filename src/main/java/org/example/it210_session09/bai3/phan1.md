Báo cáo phân tích (I/O) và Thiết kế giải pháp
Xác định công cụ: Bắt buộc phải dùng Cookie.

Giải thích: Session lưu dữ liệu trên Server và mặc định gắn với "phiên làm việc" của trình duyệt. Khách đóng trình duyệt là Session bị hủy. Ngược lại, Cookie lưu dữ liệu trực tiếp dưới dạng file text trên ổ cứng của Client (máy khách) và cho phép chúng ta chủ động cài đặt tuổi thọ cụ thể (VD: 30 ngày). Dù tắt máy mở lại, trình duyệt vẫn tự động đọc file này và gửi lên Server.

Chặn bẫy dữ liệu XSS: Sử dụng cờ bảo mật HttpOnly.

Giải thích: Khi một Cookie được Server dán nhãn HttpOnly = true, trình duyệt sẽ thiết lập một rào chắn đặc biệt. Rào chắn này nghiêm cấm mọi mã lệnh JavaScript (bao gồm cả document.cookie do Hacker chèn vào) được phép đọc hoặc chỉnh sửa Cookie đó. Cookie này lúc này chỉ được phép gài vào các HTTP Request để gửi về Server.