Trang tham khảo cấu hình mẫu cho file `banking.yml`. Xem giải thích chi tiết tại [Cấu hình cổng gạch thẻ và ngân hàng](Cấu-hình-cổng-gạch-thẻ-và-ngân-hàng).

```yaml
enabled: false

# Loại ngân hàng
# Trực tiếp: MBBANK, TPBANK
# PayOS: MBBANK, BIDV, ACB, OCB, KLB
type: MBBANK

# PayOS
payos:
  enabled: false
  client-id: "client-id"
  api-key: "api-key"
  checksum-key: "checksum-key"
  url-success: 'https://minevn.net'
  url-cancel: 'https://minevn.net'

# Payment Service
payment-service:
  enabled: false
  url: 'http://localhost:3000/payments'

# Công thức tính point khi nạp qua ngân hàng
# Point nhận = point-base + point-extra + (point-base × khuyến mãi)
point-base: 1
point-extra: 0.5

# Lệnh luôn chạy khi nạp thành công
commands:
  - 'tell %PLAYER% Bạn vừa nạp %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'

# Lệnh theo mốc nạp tối thiểu
minimum-donate-commands:
  10000:
    - 'tell %PLAYER% Bạn vừa nạp %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  20000:
    - 'tell %PLAYER% Bạn vừa nạp %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  50000:
    - 'tell %PLAYER% Bạn vừa nạp %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  100000:
    - 'tell %PLAYER% Bạn vừa nạp %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  200000:
    - 'tell %PLAYER% Bạn vừa nạp %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  500000:
    - 'tell %PLAYER% Bạn vừa nạp %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  1000000:
    - 'tell %PLAYER% Bạn vừa nạp %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'

min-amount: 10000
transaction-expiry: 600

bossbar:
  enabled: true
  title: '&aThời gian chuyển khoản: &e%TIME%'

# Thông tin đăng nhập ngân hàng (không cần nếu dùng PayOS)
username: "username"
password: "password"
account: '0123456789'
account-qr: 'nickname'
account-name: 'NGUYEN VAN A'

interval: 5

proxy:
  enabled: false
  use-socks: false
  host: '127.0.0.1'
  port: 1080
```
