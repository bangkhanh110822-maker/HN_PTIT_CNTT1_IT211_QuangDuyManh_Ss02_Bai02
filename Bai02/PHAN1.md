# Phần 1 - POST và PUT

## 1. Khác biệt cơ bản

- `POST` dùng để tạo mới một tài nguyên còn được quản lý bởi server. Mỗi lần gửi `POST`, server có thể tạo thêm một bản ghi mới.
- `PUT` dùng để cập nhật một tài nguyên đã được xác định bằng URL, thường là `/api/customers/{id}`.
- `POST` không idempotent: gửi lại cùng một request có thể tạo thêm bản ghi mới.
- `PUT` idempotent: gửi lại cùng một request với cùng dữ liệu sẽ cho kết quả như nhau trên cùng một tài nguyên.

## 2. Vì sao dùng `POST` cho cả tạo mới và cập nhật dễ gây trùng lặp

Khi API cập nhật vẫn dùng `POST`, server không biểu lộ rõ ràng rằng đây là thao tác cập nhật trên một tài nguyên cụ thể. Nếu logic kiểm tra `id` bị thiếu, sai, hoặc bản ghi không tìm thấy, server có thể rơi vào nhánh tạo mới. Kết quả là cùng một yêu cầu cập nhật có thể sinh thêm một dòng mới, dẫn đến trùng lặp dữ liệu.

Ngoài ra, khi người dùng bấm cập nhật nhiều lần, `POST` có thể tạo nhiều bản ghi nếu ứng dụng không chặn request lặp. `PUT` hợp với nghiệp vụ này hơn vì nó gắn với một URL cố định và chỉ thay đổi bản ghi đã tồn tại.

## 3. Cách dùng đúng trong bài

- `POST /api/customers`: tạo khách hàng mới, server sinh `id`.
- `PUT /api/customers/{id}`: cập nhật khách hàng hiện có.
- Nếu `id` không tồn tại khi `PUT` thì trả về `404 Not Found`.
