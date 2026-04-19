| Tiêu chí | Giải pháp 1: Dùng thẻ `<input type="hidden">`  | Giải pháp 2: Dùng `@SessionAttributes`                 |
| :--- |:-----------------------------------------------|:-------------------------------------------------------|
| **Bảo mật** | **Rất kém** (Khách dễ dàng ấn F12 để sửa data) | **Tuyệt đối an toàn** (Data được giấu kín trên Server) |
| **Code HTML** | Rườm rà, lặp code nhiều lần ở các bước         | Sạch sẽ, Spring tự động kết nối dữ liệu giúp           |
| **Tràn RAM** |  Không tốn một byte RAM nào của Server         |  Dễ tràn RAM nếu khách hàng bỏ dở form giữa chừng      |