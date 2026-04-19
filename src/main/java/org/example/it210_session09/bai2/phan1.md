Đoạn code if (guestName == null) hoàn toàn vô dụng và không bao giờ chạy tới là do tính chất bắt buộc (required) mặc định của @CookieValue.

Trong Spring MVC, khi bạn dùng @CookieValue("guest_name"), hệ thống mặc định hiểu rằng tham số này là bắt buộc phải có (required = true).

Khi khách hàng mới truy cập, trình duyệt của họ chưa có Cookie này. Ngay tại thời điểm Spring map Request vào method homePage, nó phát hiện thiếu Cookie.

Lúc này, Spring sẽ ném ra lỗi MissingRequestCookieException (Mã 400 Bad Request) và chặn đứng luồng chạy ngay tại chữ ký hàm (method signature).

Kết luận: Code bị "chết" ngay từ cửa ngõ trước khi kịp bước vào bên trong thân hàm. Do đó, dòng lệnh kiểm tra null bên dưới vĩnh viễn không có cơ hội được thực thi.