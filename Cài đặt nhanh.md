# Nội dung:
- [Chuẩn bị plugin](#chuẩn-bị-plugin)
    - [DotMan](#dotman)
    - [Plugin cần thiết](#plugin-cần-thiết)
- [Cài đặt DotMan](#cài-đặt-dotman)
- [Thiết lập database](#thiết-lập-database)
    - [Đặt tên server](#đặt-tên-server)
    - [Cấu hình database](#cấu-hình-database)
    - [Cấu hình cổng gạch thẻ và ngân hàng](#cấu-hình-cổng-gạch-thẻ-và-ngân-hàng)

# Chuẩn bị plugin

## DotMan

- DotMan miễn phí: Bản miễn phí có thể tải [tại đây](https://github.com/minevn/dotman/releases).
- DotMan premium: Link tải được cung cấp tại [Discord](https://minevn.net/studio) của MineVN Studio.

## Plugin cần thiết

DotMan cần có các plugin sau để có thể hoạt động:

- [MineVNLib](https://github.com/minevn/minevn-library/releases)
- [PlayerPoints](https://www.spigotmc.org/resources/playerpoints.80745/)
- [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/)

# Cài đặt DotMan

- Cài đặt như các plugin thông thường, và khởi động server.
- Lần đầu khởi động plugin sẽ báo lỗi do thiếu license key. Bạn cần lấy license key để kích hoạt plugin tại Discord của MineVN Studio. (Sử dụng lệnh `/license list` của bot **@MineVN Studio**)
- Đặt license key vào cuối file `config.yml` và restart server.

`config.yml`:
```yaml
# Mã license của bạn
# Liên hệ MineVN Studio để được cấp license nhé!
license: 'your_license_here'
```

# Thiết lập database

DotMan hỗ trợ 2 loại database thông dụng:
- **H2:** Database đơn giản, gọn nhẹ, dễ cài đặt, phù hợp với server nhỏ lẻ
- **MySQL/MariaDB:** Phù hợp với network lớn với nhiều server nhỏ (giống MineVN chả hạn), cần đồng bộ dữ liệu giữa các server với nhau. Tối ưu tốt nhất cho các chức năng quản lý dòng tiền và ngân hàng của DotMan.

## Đặt tên server

- Cần đặt tên cho server để ghi log, ghi nhận lịch sử nạp, đua top và mốc nạp.
- Tên server chỉ chấp nhận chữ viết thường, chữ số và dấu gạch dưới, ví dụ: `minevn_1`, `skyblock`, `survival`.
- Tên server phải duy nhất trong hệ thống, không được trùng với tên server khác.

`config.yml`:
```yaml
server: 'server'
```

## Cấu hình database

- Nếu bạn chọn sử dụng H2, bạn chỉ cần để mặc định và plugin sẽ tự động tạo file database trong thư mục plugin.
- Nếu bạn chọn sử dụng MySQL/MariaDB, bạn cần điền thông tin kết nối database như sau:

`config.yml`:
```yaml
database:
  engine: MariaDB # Hoặc MySQL
  h2:
    file: dotman
  mysql:
    host: localhost
    port: 3306
    user: 'user_của_bạn'
    password: 'mật_khẩu_của_bạn'
    database: tên_database_của_bạn
```

# Cấu hình cổng gạch thẻ và ngân hàng

Chi tiết xem tại đây