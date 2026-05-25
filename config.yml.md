Trang tham khảo cấu hình mẫu cho file `config.yml`. Xem giải thích chi tiết tại [Cấu hình chính (config.yml)](Cấu-hình-chính-(config.yml)).

```yaml
prefix: '&6&lDotMan >&r'

# Tên server để ghi log
# Chỉ chấp nhận chữ viết thường, chữ số và dấu gạch dưới
server: 'server'

# Tên đơn vị tiền tệ
point-unit: 'xu'

# API gạch thẻ sử dụng
# Hỗ trợ: card2k, gamebank, gachthe1s, gachthe5s
# Khuyến nghị: card2k
provider: card2k

# Lượng point nhận ứng với mệnh giá nạp
donate-amounts:
  10000: 10
  20000: 20
  30000: 30
  50000: 50
  100000: 100
  200000: 200
  300000: 300
  500000: 500
  1000000: 1000

# Lệnh thực thi ứng với mệnh giá nạp
donate-commands:
  10000:
    - 'tell %PLAYER% Bạn vừa nạp %CARD_TYPE% %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  20000:
    - 'tell %PLAYER% Bạn vừa nạp %CARD_TYPE% %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  50000:
    - 'tell %PLAYER% Bạn vừa nạp %CARD_TYPE% %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  100000:
    - 'tell %PLAYER% Bạn vừa nạp %CARD_TYPE% %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  200000:
    - 'tell %PLAYER% Bạn vừa nạp %CARD_TYPE% %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  500000:
    - 'tell %PLAYER% Bạn vừa nạp %CARD_TYPE% %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'
  1000000:
    - 'tell %PLAYER% Bạn vừa nạp %CARD_TYPE% %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'

# Công thức tính point cho lệnh nạp thủ công
manual:
  point-base: 1
  point-extra: 0.5
  commands:
    - 'tell %PLAYER% Bạn vừa nạp %AMOUNT% VNĐ và nhận được %POINT% %POINT_UNIT%'

# Cooldown (giây)
cooldown:
  transaction: 60
  card-submit: 300

# Khuyến mãi nhanh (0 = tắt)
extra-rate: 0
extra-until: 06/09/2023 17:00

# Loại thẻ chấp nhận
card-types:
  viettel: true
  mobifone: true
  vinaphone: true
  vietnammobile: true
  garena: true
  zing: false
  vcoin: true
  gate: false

database:
  # engine: h2, mysql, mariadb
  engine: h2
  h2:
    file: dotman
  mysql:
    host: localhost
    port: 3306
    user: 'root'
    password: '123'
    database: dotman

announce-charge: true
check-update: true
use-anvilgui: true

license: 'your_license_here'
```
