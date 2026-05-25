Trang tham khảo cấu hình mẫu cho file `mocnap.yml`. Xem giải thích chi tiết tại [Mốc nạp cá nhân](Mốc-nạp-cá-nhân).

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

- type: day
  amount: 500000
  commands:
    - 'tell %player% Chúc mừng bạn đã đạt mốc 500k tích lũy (hằng ngày)'
    - 'give %player% emerald 1'
```
