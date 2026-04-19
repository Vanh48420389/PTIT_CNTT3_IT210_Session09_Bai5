Để "vận chuyển" dữ liệu đang nhập dở dang qua 3 trang HTML khác nhau, chúng ta có 2 luồng tư duy chính: Lưu tạm ở phía Khách (Client-side) hoặc Lưu tạm ở phía Máy chủ (Server-side).

Giải pháp 1: Dùng thẻ <input type="hidden"> (Lưu ở Client)

Cơ chế: Ở Bước 1, khi khách bấm "Tiếp", Server nhận dữ liệu cá nhân rồi trả về giao diện Bước 2. Tại giao diện Bước 2 này, ta âm thầm nhúng toàn bộ dữ liệu Bước 1 vào các thẻ <input type="hidden">. Khi khách nộp Bước 2, trình duyệt sẽ gửi cả data Bước 2 và data Bước 1 (đang giấu) lên Server. Lặp lại quá trình này cho đến Bước 3.

Giải pháp 2: Dùng Annotation @SessionAttributes (Lưu ở Server)

Cơ chế: Khai báo một đối tượng (VD: SellerForm) ở Controller và gắn nhãn @SessionAttributes. Spring sẽ tự động đưa đối tượng này vào HTTP Session ngay khi form được khởi tạo. Ở mỗi bước, khi form submit lên, Spring sẽ tự động lôi đối tượng này từ Session ra, đắp thêm dữ liệu mới vào, rồi lại cất vào Session.