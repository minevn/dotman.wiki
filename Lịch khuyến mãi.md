## Mục lục
- [Lịch khuyến mãi](#lịch-khuyến-mãi)
- [Cấu hình](#cấu-hình)
- [Tỉ lệ khuyến mãi](#tỉ-lệ-khuyến-mãi)
- [Lưu ý](#lưu-ý)
- [Ví dụ](#ví-dụ)

---

# Lịch khuyến mãi

DotMan cho phép lên lịch khuyến mãi tự động theo thời gian. Khi đến thời điểm khuyến mãi, người chơi sẽ nhận được nhiều point hơn khi nạp.

Cấu hình trong file `khuyenmai.yml`. Khuyến mãi ở file này được **ưu tiên hơn** khuyến mãi thiết lập trong `config.yml`.

---

# Cấu hình

Mỗi mục trong danh sách `khuyen-mai` có cấu trúc:

```yaml
khuyen-mai:
- name: '<Tên khuyến mãi>'
  rate: <tỉ lệ>
  from: dd/MM/yyyy HH:mm
  to: dd/MM/yyyy HH:mm
```

| Thông tin | Mô tả |
|-----------|-------|
| `name` | Tên khuyến mãi, hỗ trợ mã màu Minecraft (`&a`, `&e`, ...) |
| `rate` | Tỉ lệ khuyến mãi (xem bảng bên dưới) |
| `from` | Thời gian bắt đầu, định dạng `dd/MM/yyyy HH:mm` |
| `to` | Thời gian kết thúc, định dạng `dd/MM/yyyy HH:mm` |

---

# Tỉ lệ khuyến mãi

| `rate` | Ý nghĩa | Ví dụ (nạp 100k) |
|--------|---------|------------------|
| `0` | Không khuyến mãi | Nhận 100k |
| `0.5` | Khuyến mãi 50% | Nhận 150k |
| `1` | Khuyến mãi 100% | Nhận 200k |
| `1.5` | Khuyến mãi 150% | Nhận 250k |

---

# Lưu ý

- Nếu nhiều khuyến mãi cùng diễn ra tại một thời điểm, khuyến mãi có `rate` cao nhất sẽ được áp dụng.
- Khuyến mãi trong file này ưu tiên hơn khuyến mãi trong [`config.yml`](Cấu-hình-chính-(config.yml)#khuyến-mãi-nhanh).

---

# Ví dụ

```yaml
khuyen-mai:
- name: '&aNgày Giải Phóng Miền Nam và Quốc tế Lao Động'
  rate: 1.0
  from: 30/04/2025 00:00
  to: 01/05/2025 23:59

- name: '&aNgày Quốc khánh Việt Nam'
  rate: 1.0
  from: 02/09/2025 00:00
  to: 03/09/2025 23:59
```

---

> Xem [Config mẫu](khuyenmai.yml) để tham khảo file cấu hình đầy đủ.
