Trang tham khảo cấu hình mẫu cho file `mocnaptong.yml`. Xem giải thích chi tiết tại [Mốc nạp tổng server](Mốc-nạp-tổng-server).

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

- type: day
  bossbar-color: GREEN
  bossbar-style: SEGMENTED_10
  amount: 500000
  commands:
    - 'say Hôm nay donate của server đã đạt 500k!'
```
