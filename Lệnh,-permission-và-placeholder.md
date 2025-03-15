# Danh sách lệnh và permission

Permission cho phép xem lịch sử nạp của một server cụ thể: `dotman.logs.serverfilter`.

Các lệnh bắt đầu bằng `/dotman` là các lệnh admin nâng cao, hãy dùng permission `dotman.admin` để có quyền sử dụng tất cả các lệnh này.

|Lệnh|Alias|Chức năng|Cú pháp|Permission|Free|Premium|
|--|--|--|--|--|--|--|
|`/napthe`||Nạp thẻ|`<loại thẻ> <mệnh giá> <số seri> <mã thẻ> (nạp nhanh)`|Không yêu cầu|✅|✅|
|`/bank`|`/chuyenkhoan`|Nạp thẻ qua ngân hàng|`<số tiền>`|Không yêu cầu|❌|✅|
|`/topnap`||Top nạp thẻ toàn thời gian|`[số trang]`|dotman.topnap|✅|✅|
|`/topnaptuan`||Top nạp thẻ tuần||dotman.topnaptuan|❌|✅|
|`/topnapthang`||Top nạp thẻ tháng||dotman.topnapthang|❌|✅|
|`/congpoint`|`/cp`, `/addpoint`, `/addp`, `/cpoint`|Cộng point cho người chơi|`<tên người chơi> <số lượng> [lý do cộng]`|dotman.congpoint|❌|✅|
|`/dotman reload`||Reload plugin||dotman.admin|✅|✅|
|`/dotman thongbao`||Thay đổi thông báo trong giao diện nạp thẻ|`<nội dung>` hoặc để trống để xoá|dotman.admin|✅|✅|
|`/dotman setbanklocation`|`/dotman chuyenkhoan`|Đặt vị trí xem hướng dẫn chuyển khoản||dotman.admin|✅|✅|
|`/dotman history`|`/dotman lichsu/lichsunap`|Xem lịch sử nạp thẻ|`-p <tên người chơi> -m <tháng cần tra> -s <tên server> <Số trang>`|dotman.admin|✅|✅|
|`/dotman pointlog`|`/dotman lichsupoint`|Xem lịch sử point||dotman.admin|❌|✅|
|`/dotman calendar`|`/dotman lich`|Mở lịch thống kê lịch sử nạp|`-s <tên server>`|dotman.admin|✅|✅|
|`/dotman napthucong`|`/dotman manual`|Nạp tiền thủ công cho người chơi|`<tên người chơi> <số tiền> [-p <số point nhận>] [-d <nội dung nạp>] [-f force offline]`|dotman.admin|❌|✅|
|`/dotman setadminpassword`|`/dotman setadminpass/adminpass`|Đặt hoặc đổi mật khẩu xác minh cho các lệnh nhạy cảm|`<mật khẩu mới>` hoặc `<mật khẩu cũ> <mật khẩu mới>`|dotman.admin|❌|✅|
|`/dotman configdb`||Chuyển cấu hình API nạp thẻ và ngân hàng lên database|`<mật khẩu xác minh>`|dotman.admin|❌|✅|
|`/dotman tracuugd`|`/dotman magiaodich`|Tra cứu thông tin qua mã giao dịch trên cổng gạch thẻ|`<mã giao dịch>`|dotman.admin|✅|✅|

# Placeholder

Placeholder có thể sử dụng để hiển thị top nạp:

| Placeholder                          | Chức năng                         | Ghi chú                                                                                                           |
|--------------------------------------|-----------------------------------|-------------------------------------------------------------------------------------------------------------------|
| %DOTMAN_TOP_DONATE_TOTAL_XXX_PLAYER% | Trả về tên người chơi đứng top    | XXX là thứ hạng<br>✨Premium: Thay đổi `TOP` thành `TOPWEEK` hoặc `TOPMONTH` hoặc `TOPDAY` để trả về dữ liệu top tuần/tháng/ngày |
| %DOTMAN_TOP_DONATE_TOTAL_XXX_VALUE%  | Trả về giá trị của người chơi đó  | XXX là thứ hạng<br>✨Premium: Thay đổi `TOP` thành `TOPWEEK` hoặc `TOPMONTH` hoặc `TOPDAY` để trả về dữ liệu top tuần/tháng/ngày |
| %DOTMAN_DATA_DONATE_TOTAL%           | Trả về số point người chơi đã nạp | Thay đổi `DATA` thành `DATAWEEK` hoặc `DATAMONTH` hoặc `DATADAY` để trả về dữ liệu top tuần/tháng/ngày                           |

**Ví dụ:**

- `%DOTMAN_TOP_DONATE_TOTAL_1_PLAYER% - %DOTMAN_TOP_DONATE_TOTAL_1_VALUE%` sẽ trả về tên và số tiền nạp của người chơi đứng top 1 toàn thời gian.
- `%DOTMAN_TOPWEEK_DONATE_TOTAL_1_PLAYER% - %DOTMAN_TOPWEEK_DONATE_TOTAL_1_VALUE%` sẽ trả về tên và số tiền nạp của người chơi đứng top 1 tuần.
- `%DOTMAN_TOPMONTH_DONATE_TOTAL_1_PLAYER% - %DOTMAN_TOPMONTH_DONATE_TOTAL_1_VALUE%` sẽ trả về tên và số tiền nạp của người chơi đứng top 1 tháng.
- `%DOTMAN_TOPDAY_DONATE_TOTAL_1_PLAYER% - %DOTMAN_TOPDAY_DONATE_TOTAL_1_VALUE%` sẽ trả về tên và số tiền nạp của người chơi đứng top 1 ngày.
- `%DOTMAN_DATA_DONATE_TOTAL%` sẽ trả về số point người chơi đã nạp toàn thời gian.
- `%DOTMAN_DATAWEEK_DONATE_TOTAL%` sẽ trả về số point người chơi đã nạp trong tuần.
- `%DOTMAN_DATAMONTH_DONATE_TOTAL%` sẽ trả về số point người chơi đã nạp trong tháng.
- `%DOTMAN_DATADAY_DONATE_TOTAL%` sẽ trả về số point người chơi đã nạp trong ngày.
