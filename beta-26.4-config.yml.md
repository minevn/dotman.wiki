Config cho tính năng nạp lần đầu, hãy bổ sung vào file `config.yml` của bạn.

```yaml
# Phần thưởng nạp lần đầu
# Áp dụng khi người chơi nạp lần đầu tiên trên server này
first-donate:
  enabled: false

  # Tỉ lệ khuyến mãi được cộng thêm khi nạp lần đầu
  # Tham khảo công thức tính "rate" tại file: khuyenmai.yml
  extra-rate: 1.0

  # Lệnh thực thi khi người chơi nạp lần đầu
  # Placeholders: %PLAYER%, %AMOUNT%, %POINT%, %POINT_UNIT%, %EXTRA_RATE% (phần trăm)
  commands:
    - 'tell %PLAYER% Bạn vừa nạp lần đầu và nhận được %POINT% %POINT_UNIT% (khuyến mãi %EXTRA_RATE%% giá trị nạp lần đầu)!'
```