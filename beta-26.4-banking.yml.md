Beta 26.4 - `banking.yml` - Cấu hình ngân hàng

```yaml
# ============================================
# CẤU HÌNH CHUNG
# ============================================

# Bật/tắt tự động duyệt ngân hàng
enabled: false

# Provider ngân hàng sử dụng
# Hỗ trợ: MBBANK, PAYOS, SEPAY, PAYMENT-SERVICE
provider: MBBANK

# Số tài khoản ngân hàng để tra cứu lịch sử giao dịch
# Cần sử dụng đúng số ghi trên app, nếu nhập sai (vd: dùng số tài khoản phụ hoặc nickname) thì sẽ không tra cứu được giao dịch
account: '0123456789'

# Số tài khoản hiển thị trong QR code
# Đây là số tài khoản mà người chơi sẽ chuyển khoản tới, có liên kết với số tài khoản ở thiết lập account bên trên.
# Ví dụ: Số tài khoản phụ (số đẹp) hoặc nickname của tài khoản
account-qr: 'nickname'

# Tên chủ tài khoản (viết hoa, không dấu)
account-name: 'NGUYEN VAN A'

# Số tiền nạp tối thiểu (VNĐ)
min-amount: 10000

# Thời gian hết hạn giao dịch (giây)
transaction-expiry: 600

# Thời gian quét lịch sử giao dịch (giây)
interval: 5

# BossBar đếm ngược thời gian chuyển khoản
bossbar:
  enabled: true
  title: '&aThời gian chuyển khoản: &e%TIME%'

# ============================================
# TÍNH TOÁN POINT VÀ LỆNH THỰC THI
# ============================================

# Công thức: point = (amount/1000) * [(point-base + point-extra) + (point-base * khuyến mãi)]
# Ví dụ: Nếu bạn đặt point tiêu chuẩn và nhận thêm là mặc định (1 và 0.5) và đang bật khuyến mãi 50% (GTKM 0.5) thì:
# 10000đ = (10 + 5) + (10 * 0.5) = 20 point

# Số point tiêu chuẩn trên mỗi 1000 VNĐ
point-base: 1

# Số point được nhận thêm khi nạp qua ngân hàng
point-extra: 0.5

# Lệnh thực thi sau khi nạp thành công
commands:
  - 'tell %PLAYER% Bạn vừa nạp %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'

# Lệnh thực thi theo mốc nạp (hệ thống chọn mốc gần nhất)
# Ví dụ: Nạp 17000 VNĐ -> chọn mốc 20000
minimum-donate-commands:
  12000:
    - 'tell %PLAYER% Bạn vừa nạp 12k VNĐ, rất troll!'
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

# ============================================
# CẤU HÌNH NÂNG CAO
# ============================================

# Proxy (dùng khi không kết nối được trực tiếp đến ngân hàng)
proxy:
  enabled: false
  use-socks: false
  host: '127.0.0.1'
  port: 1080

# Phiên bản cấu trúc config banking
# Không thay đổi mục này nếu không biết
# 1 = cấu trúc cũ trong banking.yml, 2 = provider config tách riêng trong providers/banking/*.yml
config-version: 2
```
