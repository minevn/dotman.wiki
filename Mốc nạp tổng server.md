## Mục lục
- [Mốc nạp tổng server](#mốc-nạp-tổng-server)
- [Cấu hình](#cấu-hình)
- [Bossbar tiến độ](#bossbar-tiến-độ)
- [Loại mốc nạp](#loại-mốc-nạp)
- [Ví dụ](#ví-dụ)

---

# Mốc nạp tổng server

Mốc nạp tổng theo dõi tổng số tiền nạp của **toàn bộ server** và trao thưởng khi đạt ngưỡng. Phù hợp cho các tính năng như server booster, tiến độ nạp cộng đồng.

Cấu hình trong file `mocnaptong.yml`.

---

# Cấu hình

Mỗi mốc nạp trong danh sách `mocnaptong` có cấu trúc:

```yaml
mocnaptong:
- type: <loại>
  amount: <số tiền tích lũy>
  commands:
    - '<lệnh>'
```

| Thông tin | Mô tả |
|-----------|-------|
| `type` | Loại mốc nạp (xem bảng bên dưới) |
| `amount` | Tổng số tiền server cần đạt (VNĐ) |
| `commands` | Danh sách lệnh thực thi khi đạt mốc |

---

# Bossbar tiến độ

Có thể hiển thị bossbar cho người chơi thấy tiến độ nạp của server:

| Thông tin | Mô tả |
|-----------|-------|
| `bossbar` | Nội dung bossbar, hỗ trợ `%CURRENT%` và `%TARGET%`. Bỏ comment để hiển thị |
| `from` | Mức tiền bắt đầu hiển thị bossbar |
| `bossbar-color` | Màu bossbar: `GREEN`, `RED`, `BLUE`, `YELLOW`, `PURPLE`, `WHITE`, `PINK` |
| `bossbar-style` | Kiểu bossbar: `SOLID`, `SEGMENTED_6`, `SEGMENTED_10`, `SEGMENTED_12`, `SEGMENTED_20` |

**Ví dụ bossbar:**
```yaml
- type: all
  bossbar: 'Donate server: %CURRENT%/%TARGET% VNĐ'
  from: 0
  bossbar-color: GREEN
  bossbar-style: SEGMENTED_10
  amount: 10000000
  commands:
    - 'say Donate của server đã đạt 10 triệu!'
```

---

# Loại mốc nạp

| `type` | Mô tả | Yêu cầu |
|--------|-------|---------|
| `all` | Toàn thời gian - tính từ khi server bắt đầu dùng DotMan | Miễn phí |
| `day` | Hằng ngày - reset mỗi ngày | Premium |
| `week` | Hằng tuần - reset mỗi tuần | Premium |
| `month` | Hằng tháng - reset mỗi tháng | Premium |

> Đối với `type: all`, tiến độ tính theo tổng donate của server từ trước đến nay.

---

# Ví dụ

```yaml
mocnaptong:
- type: all
  bossbar: 'Donate server: %CURRENT%/%TARGET% VNĐ'
  from: 0
  bossbar-color: GREEN
  bossbar-style: SEGMENTED_10
  amount: 10000000
  commands:
    - 'say Donate của server đã đạt 10 triệu!'

- type: week
  bossbar-color: GREEN
  bossbar-style: SEGMENTED_10
  amount: 1000000
  commands:
    - 'say Tuần này donate của server đã đạt 1 triệu!'

- type: month
  bossbar-color: GREEN
  bossbar-style: SEGMENTED_10
  amount: 5000000
  commands:
    - 'say Tháng này donate của server đã đạt 5 triệu!'
```

---

> Xem [Config mẫu](mocnaptong.yml) để tham khảo file cấu hình đầy đủ.
