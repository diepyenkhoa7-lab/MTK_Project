# Design Project

Dự án này chia thành 4 bài thực hành riêng biệt theo từng mẫu thiết kế:

- ex01: Rick's Guitar (Enum + Spec + Inventory)
- ex02: Duck (Strategy Pattern)
- ex03: Observer Pattern
- ex04: Instrument Inventory (Generic Spec using Map)

## Chạy từng gói riêng

Mỗi gói đều có file `package.json` riêng, nên bạn phải vào thư mục tương ứng rồi chạy:

```bash
cd src/ex01
npm run dev
```

```bash
cd src/ex02
npm run dev
```

```bash
cd src/ex03
npm run dev
```

```bash
cd src/ex04
npm run dev
```

## Cấu trúc project

```text
src/
  App.java
  ex01/
  ex02/
  ex03/
  ex04/
```

## 1. ex01 - Rick's Guitar

Gói này minh họa việc thay thế chuỗi String bằng Enum và tách thông số kỹ thuật khỏi đối tượng chính.

- `Builder.java`, `Type.java`, `Wood.java`: định nghĩa các enum ràng buộc giá trị hợp lệ.
- `GuitarSpec.java`: gom các thuộc tính kỹ thuật (`builder`, `model`, `type`, `backWood`, `topWood`) và có phương thức `matches(GuitarSpec)` để so khớp.
- `Guitar.java`: đại diện cho cây đàn, chứa `serialNumber`, `price`, và tham chiếu đến `GuitarSpec`.
- `Inventory.java`: lưu danh sách `Guitar` và thực hiện `search(GuitarSpec)`.
- `FindGuitarTester.java`: khởi tạo kho đàn và in ra danh sách các cây đàn phù hợp.

Liên kết: `Inventory` dùng `GuitarSpec` để tìm kiếm; `Guitar` chứa `GuitarSpec`; `GuitarSpec` so sánh các thông số với nhau và trả về true/false.

## 2. ex02 - Duck

Gói này minh họa Strategy Pattern: hành vi bay và kêu được tách khỏi lớp `Duck`.

- `FlyBehavior.java`: giao diện cho hành vi bay.
- `QuackBehavior.java`: giao diện cho hành vi kêu.
- `FlyWithWings.java`, `FlyNoWay.java`, `FlyRocketPowered.java`: các chiến lược bay khác nhau.
- `Quack.java`, `Squeak.java`, `MuteQuack.java`: các chiến lược kêu khác nhau.
- `Duck.java`: lớp trừu tượng, chứa tham chiếu đến `FlyBehavior` và `QuackBehavior` và có các setter để thay đổi hành vi tại runtime.
- `ModelDuck.java`: khởi tạo mặc định `FlyNoWay`, sau đó có thể chuyển sang `FlyRocketPowered`.
- `DuckSimulator.java`: chạy demo thay đổi hành vi bay trong lúc chương trình chạy.

Liên kết: `Duck` không biết cách bay hay kêu trực tiếp; nó ủy quyền cho `FlyBehavior` và `QuackBehavior`.

## 3. ex03 - Observer Pattern

Gói này minh họa cách `WeatherData` gửi dữ liệu cho các màn hình mà không cần biết cụ thể từng màn hình.

- `Subject.java`: giao diện cho đối tượng quan sát (`registerObserver`, `removeObserver`, `notifyObservers`).
- `Observer.java`: giao diện nhận thông báo cập nhật.
- `DisplayElement.java`: giao diện bắt buộc màn hình phải có `display()`.
- `WeatherData.java`: lưu danh sách `Observer`, cập nhật nhiệt độ/độ ẩm/áp suất và gọi `notifyObservers()`.
- `CurrentConditionsDisplay.java`: màn hình hiển thị điều kiện thời tiết hiện tại.
- `HeatIndexDisplay.java`: màn hình mở rộng tính chỉ số nhiệt cảm giác mà không cần sửa `WeatherData`.
- `WeatherStation.java`: mô phỏng hệ thống thời tiết.

Liên kết: `WeatherData` là subject; các màn hình `CurrentConditionsDisplay` và `HeatIndexDisplay` là observer; `WeatherStation` là nơi gắn các observer vào subject.

## 4. ex04 - Instrument Inventory

Gói này mở rộng bài toán kho nhạc cụ, sử dụng cấu trúc `Map<String, Object>` để mô tả thông số kỹ thuật.

- `Instrument.java`: lớp cơ sở cho nhạc cụ.
- `Mandolin.java`, `Banjo.java`, `Fiddle.java`: các loại nhạc cụ cụ thể.
- `InstrumentSpec.java`: lưu tập hợp thuộc tính dưới dạng `Map<String, Object>` và triển khai `matches(InstrumentSpec)`.
- `InstrumentInventory.java`: lưu danh sách nhạc cụ và tìm kiếm bằng `InstrumentSpec`.
- `InstrumentTester.java`: tạo dữ liệu demo và chạy tìm kiếm nhạc cụ.

Liên kết: `InstrumentInventory` lưu `Instrument`; mỗi `Instrument` có `InstrumentSpec`; `InstrumentSpec` tự so khớp với `Map` linh hoạt để tìm kiếm.

## Mối liên kết tổng quát giữa các gói

Các gói trong project là các bài thực hành độc lập, mỗi gói thể hiện một mẫu thiết kế khác nhau:

- `ex01`: Enum + Encapsulation + Delegation
- `ex02`: Strategy Pattern
- `ex03`: Observer Pattern
- `ex04`: Generic Spec with Map + Flexible Extension

Mỗi gói có file `package.json` riêng để chạy độc lập, không phụ thuộc trực tiếp vào gói khác.
