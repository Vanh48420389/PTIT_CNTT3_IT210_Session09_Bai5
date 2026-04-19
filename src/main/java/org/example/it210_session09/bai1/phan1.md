hiện tượng "mất trí nhớ" xảy ra là do sự kết hợp của cả 2 yếu tố:

1. HttpServletRequest (Bộ nhớ "não cá vàng"):

Dữ liệu lưu bằng request.setAttribute() có tuổi thọ rất ngắn. Nó chỉ sống được trong đúng một lượt gửi-nhận (1 Request). Phục vụ xong là server sẽ vứt bỏ nó ngay lập tức để dọn dẹp bộ nhớ.

2. Lệnh redirect (Bắt đầu lại từ đầu):

Lệnh này không ngầm chuyển dữ liệu bên trong server. Nó thực chất là báo với trình duyệt: "Hãy tạo ra một cái Request mới tinh và gửi đến đường dẫn /checkout".