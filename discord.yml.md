Trang tham khảo cấu hình mẫu cho file `discord.yml`. Xem giải thích chi tiết tại [Cấu hình Discord Webhook](Cấu-hình-Discord-Webhook).

```yaml
discord-hooks:
  - enabled: false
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
