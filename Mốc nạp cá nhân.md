## Mục lục
- [Mốc nạp cá nhân](#mốc-nạp-cá-nhân)
- [Cấu hình](#cấu-hình)
- [Loại mốc nạp](#loại-mốc-nạp)
- [Ví dụ](#ví-dụ)

---

# Mốc nạp cá nhân

Mốc nạp cá nhân trao thưởng cho người chơi khi tổng số tiền họ đã nạp đạt một ngưỡng nhất định trong khoảng thời gian tương ứng.

Cấu hình trong file `mocnap.yml`.

---

# Cấu hình

Mỗi mốc nạp trong danh sách `mocnap` có cấu trúc:

```yaml
mocnap:
- type: <loại>
  amount: <số tiền tích lũy>
  commands:
    - '<lệnh>'
```

| Thông tin | Mô tả |
|-----------|-------|
| `type` | Loại mốc nạp (xem bảng bên dưới) |
| `amount` | Số tiền tích lũy cần đạt (VNĐ) |
| `commands` | Danh sách lệnh thực thi khi người chơi đạt mốc |

**Placeholder dùng được trong lệnh:**

| Placeholder | Mô tả |
|-------------|-------|
| `%player%` | Tên người chơi |

---

# Loại mốc nạp

| `type` | Mô tả | Yêu cầu |
|--------|-------|---------|
| `all` | Toàn thời gian - tính tổng từ trước đến nay | Miễn phí |
| `day` | Hằng ngày - reset mỗi ngày | Premium |
| `week` | Hằng tuần - reset mỗi tuần | Premium |
| `month` | Hằng tháng - reset mỗi tháng | Premium |
| `frame-<id>` | Theo [khung thời gian](Khung-thời-gian) tùy chỉnh | Premium |

---

# Ví dụ

```yaml
mocnap:
- type: all
  amount: 5000000
  commands:
    - 'tell %player% Chúc mừng bạn đã đạt mốc 5 triệu tích lũy'
    - 'give %player% emerald 1'

- type: week
  amount: 200000
  commands:
    - 'tell %player% Chúc mừng bạn đã đạt mốc 200k tích lũy (hằng tuần)'
    - 'give %player% emerald 1'

- type: month
  amount: 1000000
  commands:
    - 'tell %player% Chúc mừng bạn đã đạt mốc 1 triệu tích lũy (hằng tháng)'
    - 'give %player% emerald 1'
```

---

> Xem [Config mẫu](mocnap.yml) để tham khảo file cấu hình đầy đủ.
