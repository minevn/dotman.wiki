Beta 26.4 - `providers/banking/payos.yml` - Cấu hình PayOS

```yaml
# ============================================
# PayOS
# ============================================

# Ngân hàng hỗ trợ: MBBANK, BIDV, ACB, OCB, KLB
bank: MBBANK

# Lấy thông tin tại: my.payos.vn -> Kênh thanh toán -> Thông tin kênh thanh toán
client-id: "client-id"
api-key: "api-key"
checksum-key: "checksum-key"

# URL chuyển hướng khi giao dịch hoàn tất/hủy
url-success: 'https://minevn.net'
url-cancel: 'https://minevn.net'
```
