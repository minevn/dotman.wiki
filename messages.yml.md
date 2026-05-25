Trang tham khảo cấu hình mẫu cho file `messages.yml`. File này chứa toàn bộ thông báo hiển thị trong game, hỗ trợ mã màu Minecraft (`&a`, `&e`, ...).

```yaml
input-cancel: '&aNhập &c&lHUY &ađể hủy nạp thẻ.'
input-canceled: '&aBạn đã hủy nạp thẻ.'
input-seri: '&aHãy nhập &esố seri &athẻ vào khung chat.'
input-pin: '&aHãy nhập &bmã thẻ &avào khung chat.'
input-anvil-seri: 'Nhập số seri'
input-anvil-pin: 'Nhập mã thẻ'
input-anvil-click: 'Click để nhập'

card-charging:
  - '&eThẻ &a%CARD_TYPE% &emệnh giá &a%CARD_PRICE% VNĐ'
  - '&eSố seri: &a%SERI%'
  - '&eMã thẻ: &a%CODE%'
  - '%PREFIX% &eĐang tiến hành nạp thẻ...'

card-charged-successfully:
  - '%PREFIX% &aNạp thẻ thành công.'
  - '&aBạn nhận được &e%AMOUNT% %POINT_UNIT% &atừ thẻ nạp.'

card-charged-with-extra: '&aBạn được khuyến mãi thêm &b&l%RATE%% &agiá trị nạp.'
card-charged-with-extra-planned: '&aNhân dịp %EXTRA_NAME%&a, bạn được khuyến mãi thêm &b&l%RATE%% &agiá trị nạp.'

card-charged-sent:
  - '%PREFIX% &aThẻ của bạn đang được xử lý, hãy đợi trong giây lát.'

card-charged-announce:
  - '%PREFIX% &aNgười chơi &b%PLAYER% &ađã nạp thẻ mệnh giá &e%CARD_PRICE% VNĐ &avà nhận được &e%AMOUNT% %POINT_UNIT%'

card-charged-failed:
  - '%PREFIX% &cNạp thẻ thất bại: %ERROR%'
  - '&cVui lòng liên hệ với admin để được hỗ trợ.'

card-charged-error:
  - '%PREFIX% &cCó lỗi xảy ra khi nạp thẻ.'
  - '&cVui lòng liên hệ với admin để được hỗ trợ.'

card-cooldown: '&cVui lòng chờ %COOLDOWN% giây trước khi gửi thẻ cào mới.'
card-submit-banned: '&cBạn tạm thời không thể nạp thẻ cào do gửi thẻ lỗi 3 lần liên tiếp, hãy chờ &e%COOLDOWN% giây &choặc nạp qua ngân hàng &e(/bank)&c.'

ui-no-annoucement: '&eKhông có thông báo. \n Dùng lệnh &a/dotman thongbao &eđể thay đổi thông báo.'
ui-no-banking-location: '&cHiện tại chưa có hướng dẫn chuyển khoản. Hãy liên hệ Admin bổ sung nhé.'

error-unknown: '&cLỗi không xác định.'
error-unknown-card-type: '&cLoại thẻ không hợp lệ hoặc đang bảo trì.'
error-unknown-card-price: '&cMệnh giá thẻ không hợp lệ.'
error-seri-too-long: '&cSố seri quá dài, tối đa 20 kí tự.'
error-pin-too-long: '&cMã thẻ quá dài, tối đa 20 kí tự.'

log-output: '&a%ORDER%. &b%PLAYER% &d%CARD_TYPE%(%CARD_PRICE% VNĐ) &anhận &e%POINTS_RECEIVED% %POINT_UNIT% &angày &e%DATE%'
transaction-id-details-output:
  - '&aMã giao dịch: &e&l%TRANSACTION_ID%'
  - '・&aNgười chơi: &e%PLAYER%'
  - '・&aLoại thẻ: &e%CARD_TYPE%(%CARD_PRICE% VNĐ)'
  - '・&aNhận được: &e%POINTS_RECEIVED% %POINT_UNIT%'
  - '・&aServer nạp: &e%SERVER%'
  - '・&aNgày: &e%DATE%'

update-available: '%PREFIX% &aĐã có phiên bản mới: &e%NEW_VERSION% &a(phiên bản hiện tại &e%CURRENT_VERSION%&a).'
update-available-link: '&aTải về tại: &e%URL%'
update-latest: '%PREFIX% &aBạn đang sử dụng phiên bản mới nhất.'

point-added: '&aĐã cộng &e%AMOUNT% %POINT_UNIT% &acho &e%PLAYER_NAME%&a.'

bank-disabled: '&cServer hiện chưa hỗ trợ nạp qua ngân hàng hoặc ngân hàng đang bảo trì.'
bank-already-handling: '&cBạn đang có một giao dịch đang chờ xử lý, không thể tạo thêm giao dịch mới.'
bank-command-usage: '&eCú pháp lệnh: &a/bank <số tiền> &ehoặc &a/bank cancel &e- Huỷ giao dịch ngân hàng đang chờ'
bank-when-donate: '&eKhi nạp qua ngân hàng, cứ mỗi 1000 VNĐ sẽ nhận được %POINT% %POINT_UNIT%'
bank-extra: '&eHôm nay nếu nạp qua ngân hàng, bạn sẽ được thêm &d&l%PERCENT%% &egiá trị nạp.'
bank-invalid-amount: '&cSố tiền không hợp lệ'
bank-minimum-amount: '&cSố tiền nạp tối thiểu là %MIN_AMOUNT% VNĐ'
bank-multiple-of-1000: '&cSố tiền nạp phải là bội số của 1000'
bank-hand-occupied: '&cTay chính của bạn cần rảnh để cầm mã QR.'
bank-qr-creation: '&fĐang tạo mã QR...'
bank-details:
  - '&r'
  - '%PREFIX% &bTHÔNG TIN CHUYỂN KHOẢN'
  - '&eNgân hàng: &a&l%BANK_NAME%'
  - '&eSố tài khoản: &a&l%ACCOUNT%'
  - '&eChủ tài khoản: &a&l%ACCOUNT_NAME%'
  - '&eSố tiền: &a&l%AMOUNT% VNĐ'
  - '&eMã giao dịch: &a&l%TRANSACTION_KEY%'
  - '&r'
  - '%PREFIX% &bGiao dịch hiệu lực trong 10 phút. Hãy quét mã QR bằng app ngân hàng.'
  - '&eNếu nạp nhầm hoặc không nhận được %POINT_UNIT%, hãy liên hệ admin để được hỗ trợ.'
bank-payos-checkout-url: '&eNếu không thể quét mã QR, hãy chuyển khoản tại đây: &a%CHECKOUT_URL%'
bank-error-occurred: '&cCó lỗi xảy ra, vui lòng thử lại sau.'
bank-qr-cancel: '§cBạn đã hủy yêu cầu giao dịch ngân hàng!'
bank-qr-expired: '§cMã QR đã hết hạn'
bank-cooldown: '&cVui lòng chờ %COOLDOWN% giây trước khi tạo giao dịch ngân hàng mới.'
bank-no-active-transaction: '§cBạn không có giao dịch ngân hàng nào đang chờ xử lý.'
bank-successful-transaction: '§aNạp thành công %AMOUNT% VNĐ, bạn nhận được %POINT% %POINT_UNIT%.'
```
