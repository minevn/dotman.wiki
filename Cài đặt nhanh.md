## Mục lục
- [Chuẩn bị plugin](#chuẩn-bị-plugin)
  - [DotMan](#dotman)
  - [Plugin cần thiết](#plugin-cần-thiết)
- [Cài đặt DotMan](#cài-đặt-dotman)
- [Thiết lập database](#thiết-lập-database)
  - [Đặt tên server](#đặt-tên-server)
  - [Cấu hình database](#cấu-hình-database)
- [Cấu hình cổng gạch thẻ và ngân hàng](#cấu-hình-cổng-gạch-thẻ-và-ngân-hàng)

---

# Chuẩn bị plugin

## DotMan

| Phiên bản | Link tải |
|-----------|----------|
| Miễn phí | [GitHub Releases](https://github.com/minevn/dotman/releases) |
| Premium | Tại [Discord MineVN Studio](https://minevn.net/studio) |

## Plugin cần thiết

DotMan yêu cầu các plugin sau để hoạt động:

- [MineVNLib](https://github.com/minevn/minevn-library/releases)
- [PlayerPoints](https://www.spigotmc.org/resources/playerpoints.80745/)
- [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/)

---

# Cài đặt DotMan

1. Cài đặt như plugin thông thường và khởi động server.
2. Lần đầu khởi động sẽ báo lỗi thiếu license key - lấy key tại Discord MineVN Studio bằng lệnh `/license list` của bot **@MineVN Studio**.
3. Điền license key vào `config.yml` rồi restart server:

```yaml
# config.yml
license: 'your_license_here'
```

---

# Thiết lập database

DotMan hỗ trợ 2 loại database:

| Loại | Phù hợp với |
|------|-------------|
| **H2** | Server nhỏ lẻ - đơn giản, gọn nhẹ, không cần cấu hình thêm |
| **MySQL/MariaDB** | Network lớn, nhiều server cần đồng bộ dữ liệu |

## Đặt tên server

Tên server dùng để ghi log, lịch sử nạp, đua top và mốc nạp.

- Chỉ chấp nhận chữ thường, chữ số và dấu gạch dưới - ví dụ: `minevn_1`, `skyblock`, `survival`
- Phải duy nhất trong toàn hệ thống, không được trùng với tên server khác.

```yaml
# config.yml
server: 'tên_server_của_bạn'
```

## Cấu hình database

H2 hoạt động mặc định, không cần chỉnh gì thêm. Nếu dùng MySQL/MariaDB, hãy điền thông tin kết nối:

```yaml
# config.yml
database:
  engine: MariaDB  # hoặc MySQL
  h2:
    file: dotman
  mysql:
    host: localhost
    port: 3306
    user: 'user_của_bạn'
    password: 'mật_khẩu_của_bạn'
    database: tên_database_của_bạn
```

Xem thêm các cài đặt khác trong [Cấu hình chính (config.yml)](Cấu-hình-chính-(config.yml)).

---

# Cấu hình cổng gạch thẻ và ngân hàng

Chi tiết xem tại [Cấu hình cổng gạch thẻ và ngân hàng](Cấu-hình-cổng-gạch-thẻ-và-ngân-hàng).
