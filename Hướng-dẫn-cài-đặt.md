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

Lúc này bạn hãy mở file `config.yml` trong `/plugins/DotMan` và nhập license key vào mục ở dưới cùng rồi khởi động lại server:
```
[...]
# Mã license của bạn
# Liên hệ MineVN Studio để được cấp license nhé!
license: 'license key của bạn'
```

## Cài đặt Database