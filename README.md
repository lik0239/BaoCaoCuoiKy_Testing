# semaphore-barrier

Đồ án môn học **Đảm bảo chất lượng & kiểm thử phần mềm**.

Project mô phỏng bài toán **Semaphore-based barrier**: mọi tiến trình/luồng phải “đến đủ” mới được đi tiếp.

## 1. Mục tiêu

Project này được xây dựng để phục vụ 2 hướng chính:

- **Verification**: kiểm chứng yêu cầu, logic đồng bộ, tính đầy đủ và nhất quán.
- **Testing**: chạy thực nghiệm để xác nhận rằng không luồng nào vượt barrier trước khi đủ số lượng `n`.

Ý tưởng này bám sát hướng trình bày trong tài liệu ban đầu: tập trung vào một module chính, dùng Verification để review yêu cầu/logic và Testing để kiểm tra hành vi thực tế của hệ thống.

## 2. Phạm vi

### In scope
- Cài đặt barrier bằng semaphore.
- Mô phỏng nhiều worker thread đến barrier.
- Kiểm tra luồng hợp lệ: đủ `n` thread thì tất cả được đi tiếp.
- Kiểm tra logic chặn trước khi đủ `n`.
- Kiểm tra reusable barrier cho nhiều vòng đồng bộ.
- Ghi log sự kiện để phục vụ báo cáo kiểm thử.

### Out of scope
- Giao diện web/mobile.
- Cơ sở dữ liệu production.
- Phân tán nhiều máy.
- Hiệu năng quy mô lớn.

## 3. Công nghệ sử dụng

- **Java 17**
- **Maven**
- **JUnit 5**
- `java.util.concurrent.Semaphore`

Không dùng database vì đề tài tập trung vào **cơ chế đồng bộ** và **kiểm thử logic**, không phải hệ thống CRUD hay quản trị dữ liệu.

## 4. Cấu trúc thư mục

```text
semaphore-barrier/
├── pom.xml
├── README.md
├── docs/
│   └── REQUIREMENTS_AND_TESTING.md
├── src/main/java/com/example/semaphorebarrier/
│   ├── app/
│   │   ├── Main.java
│   │   └── WorkerTask.java
│   ├── core/
│   │   ├── SemaphoreBarrier.java
│   │   └── ReusableSemaphoreBarrier.java
│   ├── model/
│   │   ├── EventType.java
│   │   └── ThreadEvent.java
│   └── util/
│       └── EventLogger.java
└── src/test/java/com/example/semaphorebarrier/core/
    ├── SemaphoreBarrierTest.java
    └── ReusableSemaphoreBarrierTest.java
```

## 5. Ý nghĩa các lớp chính

### `SemaphoreBarrier`
Barrier một lần (one-shot barrier): tất cả thread phải đợi tại barrier, thread cuối cùng đến sẽ giải phóng toàn bộ.

### `ReusableSemaphoreBarrier`
Barrier tái sử dụng theo mô hình hai turnstile, phù hợp để minh họa nâng cao.

### `WorkerTask`
Mô phỏng worker thực hiện việc riêng, đến barrier, chờ đủ số lượng, sau đó đi tiếp.

### `EventLogger`
Ghi log các mốc:
- bắt đầu
- đang làm việc
- đã đến barrier
- được giải phóng khỏi barrier
- kết thúc

## 6. Cách chạy project

### Build
```bash
mvn clean package
```

### Chạy demo
```bash
java -jar target/semaphore-barrier-1.0.0.jar
```

Hoặc truyền số lượng thread:
```bash
java -jar target/semaphore-barrier-1.0.0.jar 5
```

## 7. Cách chạy test

```bash
mvn test
```

## 8. Các ca kiểm thử tiêu biểu

Project hiện có các test tự động phản ánh tinh thần của bộ test case trong tài liệu gốc: có kiểm thử trường hợp hợp lệ, kiểm tra điều kiện chặn, và xác nhận hành vi sau khi đủ điều kiện.

Các test đã cài đặt:
- `shouldBlockUntilAllThreadsArrive`
- `shouldReleaseAllThreadsOnlyAfterLastArrival`
- `shouldRejectInvalidPartyCount`
- `shouldWorkAcrossTwoRounds`

## 9. Gợi ý mở rộng đồ án

- Thêm xuất log ra file CSV.
- Thêm đo thời gian chờ của từng thread.
- Thêm báo cáo test tự động.
- Thêm phiên bản dùng `CyclicBarrier` để so sánh với semaphore-based barrier.
- Thêm giao diện JavaFX nếu cần demo trực quan.

## 10. Hướng nộp bài

Bạn có thể dùng project này làm phần **source code chính**, còn 2 file Word/Excel/PPT đã tạo trước đó làm phần:
- tài liệu Verification
- test design
- decision table
- báo cáo thuyết trình

