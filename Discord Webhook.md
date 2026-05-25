## Mục lục
- [Discord Webhook](#discord-webhook)
- [Cấu hình webhook](#cấu-hình-webhook)
  - [Cấu trúc embed](#cấu-trúc-embed)
- [Placeholder](#placeholder)
- [Ví dụ](#ví-dụ)

---

# Discord Webhook

DotMan hỗ trợ gửi thông báo nạp tiền đến Discord thông qua webhook. Có thể cấu hình nhiều webhook để gửi đến nhiều channel khác nhau.

Cấu hình trong file `discord.yml`.

---

# Cấu hình webhook

Mỗi webhook trong danh sách `discord-hooks` có cấu trúc sau:

| Thông tin | Mô tả |
|-----------|-------|
| `enabled` | Bật/tắt webhook này (mặc định `true` nếu không khai báo) |
| `url` | URL của Discord webhook |
| `payload.username` | Tên hiển thị của bot |
| `payload.avatar_url` | Avatar của bot |
| `payload.content` | Danh sách dòng text thường (không phải embed) |
| `payload.embeds` | Danh sách embed |

## Cấu trúc embed

| Thông tin | Mô tả |
|-----------|-------|
| `title` | Tiêu đề embed |
| `description` | Mô tả embed |
| `color` | Màu viền, dạng hex `"#RRGGBB"` (sai định dạng tự chuyển về `#FFFFFF`) |
| `author.name` | Tên tác giả |
| `author.url` | Link khi click vào tên tác giả |
| `author.icon_url` | Icon tác giả |
| `fields[].name` | Tên field |
| `fields[].value` | Giá trị field |
| `fields[].inline` | Hiển thị inline (`true`/`false`) |
| `thumbnail.url` | Ảnh nhỏ góc phải |
| `image.url` | Ảnh lớn phía dưới |
| `footer.text` | Text footer |
| `footer.icon_url` | Icon footer |

> Dùng [discohook.org](https://discohook.org/) để thiết kế embed trực quan trước khi cấu hình.

---

# Placeholder

Có thể dùng các placeholder sau trong `content` và `embeds`:

| Placeholder | Mô tả |
|-------------|-------|
| `%PLAYER%` | Tên người chơi |
| `%AMOUNT%` | Số tiền nạp |
| `%POINT_AMOUNT%` | Số point nhận được |
| `%POINT_UNIT%` | Đơn vị point |
| `%BALANCE%` | Số dư point sau khi nạp |
| `%METHOD%` | Phương thức nạp (thẻ cào, chuyển khoản, ...) |
| `%TIME%` | Thời gian giao dịch |
| `%SERVER%` | Tên server |

---

# Ví dụ

```yaml
discord-hooks:
  - enabled: true
    url: https://discord.com/api/webhooks/123456/webhook-token
    payload:
      username: "MineVN"
      avatar_url: "https://i.imgur.com/tdZ2LxY.png"
      content:
        - "Thông báo nạp tiền thành công!"
        - "Thời gian: %TIME%"
      embeds:
        - title: "Ting ting 💸"
          description: "Xin cảm ơn bạn đã ủng hộ server!"
          color: "#58b9ff"
          author:
            name: "MineVN"
            url: "https://minevn.studio/"
            icon_url: "https://i.imgur.com/tdZ2LxY.png"
          fields:
            - name: "Người chơi"
              value: "%PLAYER%"
              inline: true
            - name: "Số tiền"
              value: "%AMOUNT% VNĐ"
              inline: true
            - name: "Thực nhận"
              value: "%POINT_AMOUNT% %POINT_UNIT% (đang có %BALANCE% %POINT_UNIT%)"
              inline: true
            - name: "Phương thức"
              value: "%METHOD%"
              inline: true
            - name: "Server"
              value: "%SERVER%"
              inline: true
          thumbnail:
            url: "https://i.imgur.com/tdZ2LxY.png"
          image:
            url: "https://i.imgur.com/tdZ2LxY.png"
          footer:
            text: "%TIME%"
            icon_url: "https://i.imgur.com/tdZ2LxY.png"

  # Thêm các webhook cho channel khác nếu cần
```

---

> Xem [Config mẫu](discord.yml) để tham khảo file cấu hình đầy đủ.
