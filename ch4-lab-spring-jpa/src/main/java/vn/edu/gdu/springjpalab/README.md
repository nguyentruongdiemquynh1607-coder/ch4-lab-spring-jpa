CÂU TRẢ LỜI CÂU HỎI ÔN TẬP VÀ CỦNG CỐ KẾT QUẢ

1. Phân biệt JDBC và ORM (Liệt kê 3 hạn chế cốt lõi của JDBC)

Hạn chế 1: Viết code thủ công quá nhiều: JDBC bắt buộc phải viết đi viết lại các khối lệnh mở,đóng kết nối (`Connection`, `PreparedStatement`, `ResultSet`) trong khối lệnh try-catch rất rườm rà. ORM sẽ đóng gói toàn bộ và tự động xử lý ngầm.

Hạn chế 2: Khó khăn khi ánh xạ dữ liệu (Object Mapping): JDBC bắt người lập trình phải dùng các hàm `result.getString("column_name")`, `result.getLong("id")` để gán thủ công từng thuộc tính vào đối tượng Java. ORM sẽ tự động ánh xạ trực tiếp các dòng dữ liệu thành Object Java chỉ qua các Annotation. 

Hạn chế 3: Phụ thuộc chặt chẽ vào cú pháp của một hệ CSDL (SQL Dependency): Nếu viết câu lệnh SQL thuần bằng JDBC cho MySQL, khi chuyển dự án sang Oracle hay SQL Server rất dễ bị lỗi cú pháp. ORM sử dụng cơ chế JPQL và Dialect giúp ứng dụng tự động dịch câu lệnh tương thích với mọi hệ CSDL mà không cần sửa code Java.

3. Kiến trúc phân tầng giữa các công nghệ dữ liệu
Mối quan hệ phân tầng từ cao xuống thấp được mô tả theo cấu trúc lớp:
`Spring Data JPA (Tầng giao tiếp cao nhất) -> JPA (Bộ đặc tả chuẩn) -> Hibernate (Lõi thực thi ORM) -> JDBC (Tầng kết nối driver cơ bản) -> Driver MySQL`.

Tại sao Spring Data JPA không thể hoạt động nếu thiếu Hibernate?

-Vì bản chất Spring Data JPA chỉ là một lớp trừu tượng cung cấp các Interface tiện ích (`JpaRepository`), nó không tự xử lý logic ánh xạ và bắt buộc phải có một "Provider" triển khai chi tiết các quy tắc đó bên dưới, và Hibernate đóng vai trò là thư viện công cụ chính để thực hiện mọi hành vi tương tác thực tế này.

4. Tầm quan trọng của Constructor không tham số trong Entity
-Entity class bắt buộc phải có một Constructor không tham số (thường để phạm vi truy cập là `protected` hoặc `public`).

-Hibernate sử dụng một kỹ thuật hệ thống gọi là Java Reflection để tạo ra các đối tượng thực thể một cách tự động khi truy vấn dữ liệu từ database lên.

-Hệ quả Khi ứng dụng khởi chạy hoặc khi bạn thực hiện gọi hàm tìm kiếm dữ liệu, hệ thống sẽ lập tức crash và văng ra lỗi dữ liệu `InstantiationException` hoặc `No default constructor for entity`.

6. Phân tích tính an toàn của chế độ "ddl-auto"

-Chế độ cực kỳ nguy hiểm trong Production:`create` và `create-drop` là nguy hiểm nhất, kế tiếp là `update`. Chế độ `create` sẽ thực hiện xóa sạch toàn bộ các bảng hiện có (`DROP TABLE`) rồi mới tạo lại bảng mới mỗi lần server khởi động lại, làm mất trắng toàn bộ dữ liệu người dùng thực tế.

-Chế độ phù hợp cho Production: Bắt buộc phải cấu hình là **`none`** (Không can thiệp cấu trúc dữ liệu) hoặc **`validate`** (Chỉ kiểm tra đối chiếu cấu trúc xem có khớp không, nếu sai lệch thì dừng chương trình chứ không tự sửa database).

8. Ý nghĩa các thuộc tính của `@Column` và lựa chọn kiểu tiền tệ

-`name`: Định nghĩa tên cột hiển thị thực tế dưới Database bảng.

-`nullable = false`: Ràng buộc cột không được phép để trống.

-`unique = true`: Thiết lập giá trị trong cột không được trùng lặp trên toàn hệ thống bảng.

-`length`: Quy định số lượng ký tự tối đa cho cột dữ liệu chuỗi văn bản (Varchar).

-`precision`: Tổng số chữ số có thể lưu trữ (Bao gồm cả phần số trước và sau dấu phẩy).

-`scale`: Số lượng chữ số thập phân nằm ở phía sau dấu phẩy.

Tại sao dùng BigDecimal thay vì double cho tiền tệ?

-Vì Kiểu dữ liệu `double` và `float` lưu trữ số theo cơ chế dấu phẩy động nhị phân của phần cứng, dẫn đến việc xuất hiện các sai số làm tròn nhỏ sau nhiều phép tính (Ví dụ: `0.1 + 0.2` có thể ra `0.30000000000000004`). Kiểu dữ liệu `BigDecimal` xử lý tính toán dựa trên hệ thập phân chính xác tuyệt đối, đảm bảo tính đúng đắn cho các ứng dụng liên quan đến tài chính, tiền tệ.

10. Thực hành bổ sung: Câu lệnh ALTER TABLE khi thêm trường description
Khi tiến hành bổ sung thuộc tính description vào file `Product.java`:

@Column(name = "description", length = 500, nullable = true)
private String description;

-Câu hiện trên SQL:

Hibernate: 
    alter table products 
        add column description varchar(500)
