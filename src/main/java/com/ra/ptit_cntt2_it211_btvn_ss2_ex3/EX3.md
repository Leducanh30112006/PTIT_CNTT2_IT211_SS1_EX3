Phần 1: Phân tích logic
1. Vai trò của HTTP Status Codes trong Robust API
   HTTP Status Codes là "ngôn ngữ chung" giữa Server và Client. Một API vững chắc (Robust)
2. không chỉ trả về dữ liệu mà còn phải trả về trạng thái của yêu cầu đó:

Phân loại rõ ràng: Nhóm 2xx (Thành công), 4xx (Lỗi phía Client), 5xx (Lỗi phía Server).

Tiết kiệm tài nguyên: Client không cần đọc nội dung (Body) vẫn biết được yêu cầu có thành công hay không chỉ qua Header.

2. Tại sao trả về null là một "thảm họa" cho Client?
   Ambiguity (Sự nhập nhằng): Nếu trả về null kèm mã 200 OK, Client sẽ hiểu rằng yêu cầu thành công nhưng
3. nội dung trống. Điều này gây khó khăn trong việc phân biệt giữa "Tìm thấy nhưng không có dữ liệu" và
4. "Không tồn tại tài nguyên".

Lỗi Runtime: Client có thể gặp lỗi NullPointerException nếu không kiểm tra kỹ dữ liệu trước khi xử lý.

Xử lý phức tạp: Client phải viết thêm logic if (data == null) thay vì chỉ cần bắt các mã lỗi
HTTP tiêu chuẩn bằng các thư viện như Axios, Fetch hoặc RestTemplate.

3. Vai trò của Jackson Dataformat XML
   Mặc định, Spring Boot sử dụng thư viện Jackson để làm việc với JSON. Tuy nhiên, JSON và XML
4. có cấu trúc khác nhau (XML cần thẻ mở/đóng, khai báo root element).

Jackson Dataformat XML là một "phụ tá" giúp Spring Boot hiểu cách chuyển đổi các POJO (Plain Old Java Objects)
sang định dạng XML một cách chuẩn xác.

Content Negotiation: Khi Client gửi Header Accept: application/xml, Spring sẽ tìm kiếm bộ chuyển đổi phù hợp.
Nếu không có thư viện này, Spring sẽ không thể tạo ra định dạng XML và thường trả về lỗi 406 Not Acceptable.