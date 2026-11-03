
## Phần I - Phản biện lý thuyết và thẩm định mệnh đề

### Câu 1.1 - SRP, DIP và lớp trừu tượng

Lời khuyên của AI sai ở hai điểm chính:

1. **Vi phạm SRP:** `AbstractOrderProcessor` vừa điều phối xử lý đơn, vừa quyết định cách gửi email, vừa quyết định cách ghi dữ liệu vào MySQL. Ba lý do thay đổi khác nhau (quy trình đơn hàng, nhà cung cấp email, hệ quản trị CSDL) bị gom vào một lớp. Lớp trừu tượng không tự động làm cho thiết kế có một trách nhiệm.
2. **Vi phạm DIP:** lớp cấp cao vẫn phụ thuộc vào chi tiết `saveToMySQL()` và `sendEmail()`. Tạo lớp cha rồi cho lớp con kế thừa không đảo chiều phụ thuộc; abstraction đang mô tả công nghệ cụ thể thay vì hợp đồng ở mức nghiệp vụ. `OrderProcessor` nên phụ thuộc vào các interface như `OrderRepository` và `NotificationSender`, còn adapter MySQL/email triển khai những interface đó.

Nếu đổi MySQL sang PostgreSQL, cần thay adapter lưu trữ hoặc sửa logic trong lớp cha nếu lớp cha hiện thực hóa chi tiết. Nếu đổi email sang Zalo, cần thêm một kênh gửi mới nhưng phương thức `sendEmail()` và các lớp con đã gắn với email. Các thay đổi công nghệ có thể lan đến lớp xử lý đơn, tăng điều kiện rẽ nhánh, rủi ro hồi quy và khó kiểm thử độc lập. Thiết kế theo interface cho phép thay `MySqlOrderRepository` bằng adapter PostgreSQL và thêm `ZaloNotificationSender` mà không sửa luồng nghiệp vụ.

### Câu 1.2 - Garbage Collection và tài nguyên ngoài Heap

Phát biểu sai ở từ **“lập tức”** và ở việc cho rằng GC đóng kết nối CSDL. Gán `ticket = null` chỉ bỏ một tham chiếu. Nếu không còn đường đi nào từ GC roots (ví dụ biến cục bộ còn sống, static field, thread stack hay JNI reference) tới `Ticket`, đối tượng trở thành *eligible for garbage collection*. Thời điểm thu hồi không được đảm bảo; GC chạy khi JVM quyết định, có thể gom nhiều đối tượng cùng lúc và có thể không chạy trước khi tiến trình kết thúc.

GC thu hồi vùng nhớ do JVM quản lý trên Heap. File handle, socket và kết nối CSDL là tài nguyên hệ điều hành/driver hữu hạn, không phải vùng nhớ Heap; thu hồi wrapper Java không đồng nghĩa gọi `close()` trên tài nguyên đó. Dựa vào finalizer/GC để đóng tài nguyên gây rò rỉ và thời điểm đóng không xác định.

Lập trình viên phải giải phóng tài nguyên theo phạm vi sử dụng: ưu tiên `try-with-resources` với `AutoCloseable` (chẳng hạn JDBC `Connection`, `Statement`, `ResultSet`), hoặc gọi `close()` trong `finally`. Với kết nối do connection pool quản lý, trả kết nối về pool bằng `close()` theo hợp đồng của pool. Với đối tượng cần quy trình kết thúc nghiệp vụ, gọi phương thức đóng/giải phóng một cách tường minh; không xem `System.gc()` hay finalizer là cơ chế bảo đảm.

## Phần II - Phân tích và tối ưu hóa mã nguồn

### Câu 2.1 - Ba vi phạm kiến trúc

1. **DIP:** `OrderService` tự khởi tạo `MySQLDatabase` bằng `new`, phụ thuộc trực tiếp vào chi tiết hạ tầng. Khó thay DB hoặc thay bằng mock trong unit test.
2. **SRP:** một phương thức vừa chọn vận chuyển, tính thuế, lưu CSDL, vừa lên lịch gửi email. Nhiều lý do thay đổi và các trách nhiệm bị trộn trong `processOrder`.
3. **OCP:** mã `if/else` dựa trên chuỗi `shippingType` liệt kê cứng `FAST`/`EXPRESS`. Mỗi loại vận chuyển mới buộc sửa lớp xử lý đơn; chuỗi tùy ý còn có thể gây `NullPointerException` khi gọi `equals` trên `shippingType` null.

### Câu 2.2 - Refactoring
Tái cấu trúc đoạn mã nằm trong `src/order/`. 

`MySqlOrderRepository` và `EmailReminderSender` chỉ in thông báo để minh họa adapter, không thực hiện I/O tới dịch vụ thật. Thành phần hẹn giờ có thể được hiện thực bên ngoài bằng scheduler dùng chung và được inject dưới dạng `NotificationSender`; tránh tạo một `Timer` không được đóng cho mỗi lần xử lý.

## Phần III - Thiết kế hệ thống đặt vé và giữ chỗ
### Câu 3.1 - ADR: lựa chọn cổng thanh toán
**ADR-001: Tiêm `PaymentGateway` vào `TicketService`**  
**Trạng thái:** Chấp nhận  
**Bối cảnh:** Hệ thống cần hỗ trợ Momo, VNPay và có thể thêm cổng thanh toán khác.

| Tiêu chí | Phương án A: `new` gateway trong `TicketService` | Phương án B: interface + Dependency Injection |
|---|---|---|
| Unit test / mocking | Khó thay cổng thật bằng mock; test có thể phụ thuộc SDK, cấu hình hoặc mạng. | Inject mock/fake `PaymentGateway`; kiểm thử luồng thành công, thất bại và retry độc lập. |
| Thêm cổng thứ ba | Phải sửa `TicketService`, thêm điều kiện và khởi tạo lớp mới; dễ chạm mã đã ổn định. | Viết adapter mới triển khai interface rồi cấu hình inject; logic giữ vé không đổi. |
| SOLID | DIP bị vi phạm; thường kéo theo OCP kém. | `TicketService` phụ thuộc abstraction, phù hợp DIP và hỗ trợ OCP. |

**Quyết định:** chọn phương án B. `TicketService` phụ thuộc `PaymentGateway`; adapter `MomoGateway` và `VnPayGateway` triển khai interface đó. Việc chọn adapter đặt tại composition root/configuration. `PaymentResult` biểu diễn kết quả thay vì để tầng nghiệp vụ hiểu cấu trúc phản hồi riêng của SDK. Đây là lựa chọn có chi phí ban đầu là thêm interface/adapter, đổi lại có thể kiểm thử và mở rộng ít ảnh hưởng hơn.

### Câu 3.2 - UML lớp và thuộc tính

Sơ đồ lớp nằm ở diagram 

**Composition:** rạp quản lý vòng đời phòng chiếu; phòng chiếu quản lý vòng đời ghế trong mô hình này. **Liên kết/tham chiếu:** vé ghi nhận ghế đã đặt, nhưng ghế tồn tại độc lập với từng vé. Sơ đồ miền đơn giản hóa vòng đời; hệ thống thực tế thường gắn ghế với một suất chiếu để có trạng thái chỗ theo từng suất.

### Câu 3.3 - OCP và luồng giữ chỗ/thanh toán

`TicketService` làm việc qua `PricingPolicy` và `PaymentGateway`. Thêm quy tắc giá (ví dụ cuối tuần) bằng implementation mới của `PricingPolicy`; thêm cổng thanh toán bằng adapter mới của `PaymentGateway`. Lớp điều phối không cần biết SDK hoặc công thức cụ thể. Đây là cách đóng phần ổn định (luồng nghiệp vụ) trước thay đổi, đồng thời mở điểm mở rộng qua abstraction. Thay đổi chính sách cấu hình hoặc thay đổi hợp đồng nghiệp vụ vẫn có thể cần sửa phần tương ứng; OCP không có nghĩa là không bao giờ sửa mã.

Giữ chỗ tạo vé ở trạng thái `HELD`, chụp giá tại thời điểm đặt và đặt hạn giữ chỗ 10 phút. Khi thanh toán thành công, vé chuyển `PAID`; khi đã quá hạn, vé chuyển `EXPIRED`. Ví dụ Java xử lý hết hạn khi nhận yêu cầu tiếp theo; triển khai thực tế cần scheduler hoặc kiểm tra hết hạn ở repository và phải khóa/đặt chỗ nguyên tử để tránh hai khách giữ cùng ghế.
