# REQUIREMENTS AND TESTING

## 1. Danh sách yêu cầu

| Requirement ID | Mô tả yêu cầu |
|---|---|
| RQ_SB_01 | Hệ thống cho phép khởi tạo barrier với số lượng thread `n > 0`. |
| RQ_SB_02 | Mỗi thread khi đến barrier phải bị chặn nếu chưa đủ `n` thread. |
| RQ_SB_03 | Khi thread cuối cùng đến barrier, tất cả thread đang chờ được phép đi tiếp. |
| RQ_SB_04 | Không thread nào được đi tiếp trước khi đủ `n` thread. |
| RQ_SB_05 | Hệ thống phải ghi log được các mốc chính của từng thread. |
| RQ_SB_06 | Barrier phải báo lỗi nếu cấu hình số lượng thread không hợp lệ. |
| RQ_SB_07 | Hệ thống có phiên bản reusable barrier để minh họa nâng cao. |

## 2. Traceability Matrix

| Requirement ID | Test Case ID | Mô tả ca kiểm thử |
|---|---|---|
| RQ_SB_01 | TC_SB_01 | Khởi tạo barrier với `n = 3` thành công |
| RQ_SB_02 | TC_SB_02 | Hai thread đến trước phải bị chặn |
| RQ_SB_03 | TC_SB_03 | Thread cuối cùng đến sẽ giải phóng tất cả |
| RQ_SB_04 | TC_SB_04 | Không có sự kiện `after barrier` trước khi đủ số lượng |
| RQ_SB_05 | TC_SB_05 | Kiểm tra log có đủ các mốc chính |
| RQ_SB_06 | TC_SB_06 | Khởi tạo barrier với `n = 0` phải ném lỗi |
| RQ_SB_07 | TC_SB_07 | Reusable barrier hoạt động qua 2 vòng |

## 3. Verification checklist

- Yêu cầu có rõ đối tượng đồng bộ không?
- Có mô tả rõ điều kiện mở barrier không?
- Có phân biệt one-shot barrier và reusable barrier không?
- Có xác định rõ input sai (`n <= 0`) không?
- Có đủ tiêu chí để viết test case không?

## 4. Test scenarios

### TC_SB_01 - Valid configuration
- Input: `n = 3`
- Expected: tạo barrier thành công

### TC_SB_02 - Block before full arrival
- Input: 2/3 thread đến barrier
- Expected: chưa thread nào được đi tiếp

### TC_SB_03 - Release on last arrival
- Input: thread thứ 3 đến barrier
- Expected: tất cả thread được giải phóng

### TC_SB_04 - Ordering guarantee
- Expected: mọi log `before barrier` xuất hiện trước log `after barrier`

### TC_SB_05 - Logging check
- Expected: ghi nhận được STARTED, WORKING, REACHED_BARRIER, RELEASED_BARRIER, FINISHED

### TC_SB_06 - Invalid configuration
- Input: `n = 0`
- Expected: ném `IllegalArgumentException`

### TC_SB_07 - Reusable barrier
- Expected: barrier dùng được cho nhiều vòng đồng bộ

