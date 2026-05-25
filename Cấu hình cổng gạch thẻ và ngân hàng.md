## Mục lục
- [Cấu hình cổng gạch thẻ](#cấu-hình-cổng-gạch-thẻ)
- [Cấu hình ngân hàng](#cấu-hình-ngân-hàng)
  - [MBBANK](#mbbank)
  - [PayOS](#payos)

---

# Cấu hình cổng gạch thẻ

> Đang cập nhật...

---

# Cấu hình ngân hàng

DotMan hiện hỗ trợ: **MBBANK**, **PayOS**.

> Khuyến khích dùng **MBBANK** — đơn giản, ổn định và dễ cài đặt nhất.

Để bật chức năng ngân hàng, vào `banking.yml` và đổi `enabled: false` thành `enabled: true`.

---

## MBBANK

Đặt `type: MBBANK` và điền các thông tin sau:

| Thông tin | Mô tả |
|--------|-------|
| `username` | Tên đăng nhập tài khoản ngân hàng |
| `password` | Mật khẩu tài khoản ngân hàng |
| `account` | Số tài khoản để tra cứu lịch sử giao dịch |
| `account_qr` | Số tài khoản để tạo mã QR (có thể dùng nickname; nếu không có thì để giống `account`) |
| `account_name` | Tên chủ tài khoản, ví dụ: `NGUYEN VAN A` |

> ⚠️ **Lưu ý:** Cần tắt 2FA (xác minh 2 bước) trên app ngân hàng trước khi sử dụng.

---

## PayOS

Đặt `type` là tên ngân hàng bạn đã thêm vào PayOS: `MBBANK`, `BIDV`, `ACB`, `OCB`, `KLB`

Điền thông tin PayOS (lấy tại **Kênh thanh toán → Thông tin kênh thanh toán** trên [my.payos.vn](https://my.payos.vn/)):

| Thông tin | Mô tả |
|--------|-------|
| `payos.enabled` | Bật chức năng PayOS |
| `payos.client-id` | Client ID |
| `payos.api-key` | API Key |
| `payos.checksum-key` | Checksum Key |

> 📺 [Video hướng dẫn cấu hình PayOS](https://www.youtube.com/watch?v=UJ4tpiOLR_U)

---

Sau khi cấu hình xong, dùng lệnh `/dotman reload` hoặc restart server để áp dụng.
