# Chuẩn bị nguyên liệu
## DotMan
- DotMan miễn phí: Bản miễn phí có thể tải [tại đây](https://github.com/minevn/dotman/releases). 
- DotMan premium: Link tải được cung cấp tại Discord của MineVN Studio, sau khi bạn thanh toán thành công và được tạo license key.

## Thư viện
DotMan cần có các thư viện/plugin sau để có thể hoạt động:
- [MineVNLib](https://github.com/minevn/minevn-library/releases): Thư viện Kotlin và phát triển plugin của MineVN.
- [PlayerPoints](https://www.spigotmc.org/resources/playerpoints.80745/): Plugin points được sử dụng rộng rãi tại các server tại Việt Nam.
- [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/): Chắc không cần giải thích nữa nhỉ.

## Thiết lập môi trường
- Múi giờ trên server của bạn phải là UTC+7 (Asia/Ho_Chi_Minh hoặc Bangkok/Hanoi/Jakarta).

Trên Ubuntu bạn có thể dùng 2 lệnh sau để thiết lập múi giờ (khuyến khích):
```
sudo timedatectl set-timezone Asia/Ho_Chi_Minh
timedatectl
```

Hoặc trong flag khởi chạy server:
```
java -Duser.timezone=Asia/Ho_Chi_Minh -jar your_app.jar
```

- Server của bạn cần có kết nối Internet ổn định, và không chặn tên miền https://minevn.studio.

Bạn có thể dùng lệnh `ping minevn.studio` để xác nhận

# Cài đặt DotMan
Bỏ DotMan và các thư viện cần thiết vào thư mục `/plugins`, rồi sau đó khởi động server.

Nếu bạn sử dụng DotMan premium, lần đầu khởi động plugin sẽ báo lỗi do chưa nhập license key:
![image](https://github.com/user-attachments/assets/d8391831-91a7-4f17-a625-4378fa4c4def)

Lúc này bạn hãy mở file `config.yml` trong `/plugins/DotMan` và nhập license key vào mục ở dưới cùng:
```
[...]
# Mã license của bạn
# Liên hệ MineVN Studio để được cấp license nhé!
license: 'license key của bạn'
```

Sau đó khởi động lại server, nếu plugin báo như này là đã cài đặt thành công:
```
[14:25:53 INFO]: [DotMan] Enabling DotMan v1.8-premium
[14:25:54 INFO]: [DotMan] Thời gian hiện tại là: 10/03/2025 14:25
[14:25:54 INFO]: [DotMan] Múi giờ hệ thống: Asia/Ho_Chi_Minh
[14:25:55 INFO]: [DotMan] Connecting to the database (H2)...
[14:25:55 INFO]: [net.minevn.libs.hikari.HikariDataSource] HikariPool-1 - Starting...
[14:25:55 INFO]: [net.minevn.libs.hikari.HikariDataSource] HikariPool-1 - Start completed.
[14:25:55 INFO]: [DotMan] Connected to the database (H2)
[14:25:56 INFO]: [DotMan] Current schema version: 0
[14:25:56 INFO]: [DotMan] Schema updated to version 4 successfully.
[14:25:56 INFO]: [DotMan] Đã nạp 2 khung thời gian.
[14:25:56 INFO]: [DotMan] Đã cập nhật mốc nạp cá nhân: toàn thời gian, số tiền nạp 5.000.000 VNĐ
[14:25:56 INFO]: [DotMan] Đã cập nhật mốc nạp cá nhân: tuần 11, số tiền nạp 200.000 VNĐ
[14:25:56 INFO]: [DotMan] Đã cập nhật mốc nạp cá nhân: tháng 3, số tiền nạp 1.000.000 VNĐ
[14:25:56 INFO]: [DotMan] Đã cập nhật mốc nạp cá nhân: ngày 10, số tiền nạp 500.000 VNĐ
[14:25:56 INFO]: [DotMan] Đã nạp 4 mốc nạp.
[14:25:57 INFO]: [DotMan] Đã cập nhật mốc nạp tổng: toàn thời gian, số tiền nạp 10.000.000 VNĐ
[14:25:57 INFO]: [DotMan] Đã cập nhật mốc nạp tổng: tuần 11, số tiền nạp 1.000.000 VNĐ
[14:25:57 INFO]: [DotMan] Đã cập nhật mốc nạp tổng: tháng 3, số tiền nạp 5.000.000 VNĐ
[14:25:57 INFO]: [DotMan] Đã cập nhật mốc nạp tổng: ngày 10, số tiền nạp 500.000 VNĐ
[14:25:57 INFO]: [DotMan] Đã nạp 4 mốc nạp tổng.
[14:25:57 INFO]: [DotMan] Đã nạp 0 webhook discord.
[14:25:57 INFO]: [DotMan] Đang nạp API nạp thẻ: thesieutoc
[14:25:57 WARN]: [DotMan] Dữ liệu API nạp thẻ trên database không hợp lệ hoặc không tồn tại, plugin sẽ sử dụng cấu hình API từ file config
[14:25:58 INFO]: [PlaceholderAPI] Successfully registered internal expansion: DotMan [1.0]
[14:25:58 INFO]: [DotMan] Registered command napthe
[14:25:58 INFO]: [DotMan] Registered command bank
[14:25:58 INFO]: [DotMan] Registered command dotman
[14:25:58 INFO]: [DotMan] Registered command topnap
[14:25:58 INFO]: [DotMan] Registered command topnaptuan
[14:25:58 INFO]: [DotMan] Registered command topnapthang
[14:25:58 INFO]: [DotMan] Registered command congpoint
[14:25:59 INFO]: [DotMan] Kiểm tra top nạp tuần 11 vào ngày: 17/03/2025 00:00
[14:25:59 INFO]: [DotMan] Kiểm tra top nạp tháng 3 vào ngày: 01/04/2025 00:00
[14:25:59 INFO]: [DotMan] Kiểm tra top nạp ngày 10 vào ngày: 11/03/2025 00:00
[14:26:00 INFO]: DotMan > Bạn đang sử dụng phiên bản mới nhất.
```