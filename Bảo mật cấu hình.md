## Mục lục
- [Bảo mật cấu hình](#bảo-mật-cấu-hình)
  - [Cách sử dụng](#cách-sử-dụng)
  - [Lưu ý](#lưu-ý)

---

# Bảo mật cấu hình

DotMan có tính năng mã hóa và lưu cấu hình lên database, giúp hạn chế việc bị sửa đổi cấu hình API nạp thẻ, tài khoản ngân hàng trái phép nhằm trục lợi.

## Cách sử dụng

1. **Kiểm tra cấu hình** - Đảm bảo đã có đầy đủ cấu hình API nạp thẻ và ngân hàng trong file config.

2. **Tạo mật khẩu admin** - Dùng lệnh [`/dotman adminpass`](Danh-sách-lệnh-và-permission#adminpass) `<mật khẩu>`.

3. **Lưu cấu hình lên database** - Dùng lệnh [`/dotman configdb`](Danh-sách-lệnh-và-permission#configdb) `<mật khẩu>` để đẩy cấu hình hiện tại lên database.

4. **Áp dụng** - Chạy `/dotman reload` trên tất cả server trong network, sau đó xóa các thông tin nhạy cảm khỏi file config.

## Lưu ý

- ⚠️ Thực hiện toàn bộ các bước trên ở một server riêng biệt, an toàn, chỉ bạn có quyền truy cập.
- Sau khi hoàn tất, mọi server sẽ lấy cấu hình từ database thay vì file config.
- Khi muốn cập nhật cấu hình, cần thực hiện lại các bước trên.
