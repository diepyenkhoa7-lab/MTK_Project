# DPS Lab 6 - Design Patterns (Chương 6.2)

**Sinh viên:** Diệp Yến Khoa  
**MSSV:** 24150009

## Bài 1 - Abstract Factory: mô phỏng thiết bị IoT

### Yêu cầu 1 - Phân tích thiết kế

**a.** Hai họ sản phẩm cần trừu tượng hóa là `Sensor` (cảm biến) và `Controller` (bộ điều khiển). Các sản phẩm cùng một môi trường phải tương thích: cảm biến nhiệt độ đi với bộ điều khiển đèn trong Smart Home; cảm biến độ ẩm đất đi với bộ điều khiển máy bơm trong Smart Farm.

**b.** Chuỗi `if-else` buộc lớp khởi tạo biết mọi loại môi trường và lớp cụ thể. Thêm môi trường đòi sửa nhánh điều kiện; nhiều nơi cùng lựa chọn thiết bị sẽ làm logic trùng lặp, tăng phụ thuộc và có thể ghép nhầm thiết bị giữa các họ.

**c.** Abstract Factory cung cấp một giao diện tạo cả họ thiết bị. Client chỉ làm việc với interface, còn factory cụ thể đảm bảo các sản phẩm được tạo cùng môi trường. Môi trường mới có thể được thêm bằng factory mới, không cần sửa client đang dùng abstraction.

### Yêu cầu 2 - Mô hình lớp

Sơ đồ đầy đủ nằm tại diagrams

### Yêu cầu 3 - Mở rộng

1. Thêm `VibrationSensor`, `ProductionLineController` (triển khai `Sensor`, `Controller`) và `SmartFactoryDeviceFactory` (triển khai `DeviceFactory`).
2. Các lớp Home/Farm hiện tại và client dùng interface không cần sửa. Cấu hình điểm khởi tạo cần chọn factory mới, hoặc dùng dependency injection/registry để cấu hình mà không sửa logic nghiệp vụ.
3. Thêm sản phẩm `SafetyMonitor` nghĩa là thêm abstraction/phương thức `createSafetyMonitor()` vào factory và triển khai ở mọi factory cụ thể. Vì vậy các factory cũ phải sửa. Đây là hạn chế của Abstract Factory khi họ sản phẩm thường xuyên tăng thêm loại: thay đổi interface ảnh hưởng tất cả factory. Mẫu này phù hợp hơn khi số loại sản phẩm ổn định và thường thêm biến thể/họ sản phẩm.

## Bài 2 - Factory Method: xử lý tài liệu đa định dạng

### Yêu cầu 1 - Trách nhiệm

**a.** Quy trình chung gồm nhận nội dung, tạo parser thông qua factory method, phân tích và trả kết quả chuẩn hóa.  
**b.** Lớp con chọn loại parser bằng cách cài đặt `createParser()`.  
**c.** Nếu lớp xử lý duy nhất dùng `switch`, mọi định dạng mới buộc thay lớp đó; nhánh lựa chọn phình to, lớp cấp cao phụ thuộc các parser cụ thể và dễ vi phạm nguyên tắc đóng/mở.

### Yêu cầu 2 - Thiết kế và mã

`Parser` định nghĩa thao tác phân tích; `DocumentProcessor.process()` giữ quy trình chung và gọi `createParser()`. `CsvProcessor`, `JsonProcessor`, `XmlProcessor` tạo parser tương ứng. Mã hoàn chỉnh ở `src/bai2`.

### Yêu cầu 3 - Phản biện switch

1. Đoạn `createParser(String type)` là một simple factory (factory tập trung), không phải cấu trúc Factory Method kinh điển: Factory Method dùng lớp con ghi đè phương thức tạo sản phẩm.
2. Thêm YAML đòi thêm `YamlParser`, một `YamlProcessor` nếu dùng Factory Method; với switch thì cần sửa factory trung tâm và có thể sửa nơi gọi để truyền loại mới.
3. Simple factory hợp lý khi danh sách loại nhỏ, ổn định, một nơi chịu trách nhiệm khởi tạo, và sự đơn giản quan trọng hơn mở rộng độc lập; cũng có thể đặt switch ở composition root.

## Bài 3 - Prototype: nhân bản quy trình phê duyệt

### Yêu cầu 1 - Phân tích

**a.** Quy trình thường được tạo từ mẫu đã cấu hình và kiểm chứng; sao chép mẫu giúp tiết kiệm khởi tạo, giữ cấu hình tốt và cho phép tùy chỉnh nhanh.  
**b.** Tên có thể đặt lại sau khi sao chép. Danh sách bước, từng `ApprovalStep`, danh sách approver và các điều kiện chuyển bước cần sao chép sâu nếu có thể chỉnh sửa. Giá trị bất biến có thể dùng chung an toàn.  
**c.** Nếu chia sẻ danh sách hoặc đối tượng bước, sửa một quy trình có thể vô tình đổi quy trình kia (aliasing).

### Yêu cầu 2 - Cơ chế copy

`ApprovalWorkflow.copy(String newName)` tạo danh sách bước mới và gọi `copy()` trên từng bước; mỗi bước cũng sao chép danh sách approver. Tên mới được truyền rõ ràng. Đây là deep copy cho các thành phần mutable đang có.

### Yêu cầu 3 - Kiểm thử đề xuất

1. Sao chép mẫu thành công: xác nhận tên mới, số bước và cấu hình ban đầu được giữ nguyên.
2. Thêm/xóa approver trên bước của bản sao: xác nhận danh sách approver gốc không đổi; đồng thời có thể sửa bước bản sao để đảm bảo đối tượng bước không bị dùng chung.

Chỉ kiểm tra hai workflow khác tham chiếu không chứng minh các danh sách lồng nhau cũng khác tham chiếu. Một bản sao nông vẫn tạo workflow mới nhưng chia sẻ list hoặc step bên trong.

## Bài 4 - Builder: bộ lọc bất động sản

### Yêu cầu 1 - Nhược điểm constructor nhiều tham số

1. Thứ tự nhiều tham số cùng kiểu dễ truyền nhầm mà compiler không phát hiện.
2. Nhiều tổ hợp tùy chọn tạo ra nhiều constructor hoặc giá trị mặc định khó hiểu.
3. Lời gọi khó đọc, khó biết ý nghĩa từng giá trị tại chỗ sử dụng.
4. Thêm tiêu chí mới buộc sửa các lời gọi hiện hữu và dễ gây lỗi.

### Yêu cầu 2 - Builder và quy tắc hợp lệ

`SearchCriteria.builder()` cung cấp lời gọi có tên, còn `build()` kiểm tra hai quy tắc: khu vực không null/rỗng và giá tối thiểu không lớn hơn giá tối đa nếu cả hai có mặt. Diện tích tối thiểu phải dương khi có mặt; số phòng ngủ không âm. Các kiểm tra này bảo vệ bất biến của đối tượng tại thời điểm tạo.

### Yêu cầu 3 - Khi thêm nearPublicTransport

1. Nếu là tùy chọn, thêm `nearPublicTransport(Boolean)` vào builder và field tương ứng; lời gọi cũ vẫn dùng được nếu giá trị mặc định phù hợp.
2. Constructor nhiều tham số cần thêm đối số và cập nhật mọi lời gọi; các tham số boolean liền nhau dễ bị đảo thứ tự.
3. Kiểm tra tập trung trong `build()` đảm bảo mọi đối tượng được tạo qua builder đều hợp lệ, thay vì phân tán kiểm tra ở các nơi sử dụng.

## Bài 5 - Singleton: quản lý chính sách tính phí

### Yêu cầu 1 - Phân tích

**a.** Một manager dùng chung cung cấp điểm truy cập nhất quán đến chính sách hiện hành, tránh mỗi module giữ một bản cấu hình riêng.  
**b.** Singleton chỉ giới hạn số instance; nó không tự bảo vệ các field mutable hoặc đảm bảo các thao tác đọc/ghi an toàn đa luồng.  
**c.** Một instance không tự giải quyết cập nhật đồng thời. Cần đồng bộ hóa, immutable snapshot, lock hoặc cơ chế nguyên tử để tránh đọc trạng thái dở dang và mất cập nhật.

### Yêu cầu 2 - Thiết kế

`FeePolicyManager` dùng enum singleton. `volatile` tham chiếu đến `FeePolicy` immutable; cập nhật tạo snapshot mới rồi thay tham chiếu dưới `synchronized`, đọc lấy snapshot hiện hành. Các reader luôn thấy một chính sách hoàn chỉnh; cập nhật đồng thời được tuần tự hóa. Không trả đối tượng mutable ra ngoài.

### Yêu cầu 3 - Phản biện kiến trúc

1. Thuộc tính `static` chia sẻ dữ liệu cấp lớp nhưng không biểu diễn rõ một đối tượng quản lý, vòng đời, hành vi hay khả năng thay thế; Singleton đóng gói trạng thái và API trong một instance duy nhất.
2. Mọi module gọi trực tiếp singleton phụ thuộc toàn cục vào lớp cụ thể, làm khó thay thế, kiểm thử và tái sử dụng trong ngữ cảnh khác.
3. Test có thể rò trạng thái giữa nhau, phụ thuộc thứ tự chạy và khó chạy song song với các chính sách khác nhau.
4. Giảm phụ thuộc bằng cách để module nhận `FeePolicyProvider`/interface qua constructor (dependency injection); ứng dụng production cung cấp adapter lấy dữ liệu từ singleton, còn test cung cấp implementation riêng.

## Biên dịch và chạy

Từ thư mục gốc repository, biên dịch và chạy demo:

```powershell
javac -encoding UTF-8 -d Lab6\bin (Get-ChildItem Lab6\src -Recurse -Filter *.java).FullName
java -Dfile.encoding=UTF-8 -cp Lab6\bin App
```

