Trang tham khảo cấu hình mẫu cho file `phanthuongtop.yml`. Xem giải thích chi tiết tại [Phần thưởng top nạp](Phần-thưởng-top-nạp).

```yaml
# Phần thưởng top tháng - trao vào 0 giờ ngày 1 hàng tháng
top-thang:
  1:
    - 'tell %PLAYER% Tháng trước bạn đứng nhất top nạp thẻ.'
  2:
    - 'tell %PLAYER% Tháng trước bạn đứng thứ nhì top nạp thẻ.'
  3:
    - 'tell %PLAYER% Tháng trước bạn đứng thứ ba top nạp thẻ.'
  4-10:
    - 'tell %PLAYER% Tháng trước bạn đứng thứ %RANK% top nạp thẻ.'

# Phần thưởng top tuần - trao vào 0 giờ thứ 2 hàng tuần
top-tuan:
  1:
    - 'tell %PLAYER% Tuần vừa rồi bạn đứng nhất top nạp thẻ.'
  2:
    - 'tell %PLAYER% Tuần vừa rồi bạn đứng thứ nhì top nạp thẻ.'
  3:
    - 'tell %PLAYER% Tuần vừa rồi bạn đứng thứ ba top nạp thẻ.'
  4-10:
    - 'tell %PLAYER% Tuần vừa rồi bạn đứng thứ %RANK% top nạp thẻ.'

# Phần thưởng top ngày - trao vào 0 giờ hàng ngày
top-ngay:
  1:
    - 'tell %PLAYER% Hôm qua bạn đứng nhất top nạp thẻ.'
  2:
    - 'tell %PLAYER% Hôm qua bạn đứng thứ nhì top nạp thẻ.'
  3:
    - 'tell %PLAYER% Hôm qua bạn đứng thứ ba top nạp thẻ.'
  4-10:
    - 'tell %PLAYER% Hôm qua bạn đứng thứ %RANK% top nạp thẻ.'
```
