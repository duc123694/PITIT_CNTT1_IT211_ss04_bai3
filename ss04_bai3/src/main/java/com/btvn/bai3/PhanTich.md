Tại sao lại quy định như vậy trong RESTful API?
Tình huống A (Xem chi tiết phim): Sử dụng @PathVariable. Bộ phim M001 là một tài nguyên (Resource) cụ thể và duy nhất tồn tại trong hệ thống. ID này đóng vai trò như một "chứng minh thư" để định vị chính xác thực thể đó, vì vậy nó phải là một phần cấu trúc của URL (/movies/{movieId}).

Tình huống B (Lọc theo thể loại): Sử dụng @RequestParam. Ở đây hành động chính vẫn là lấy danh sách phim (/movies), nhưng chúng ta kèm theo điều kiện lọc dữ liệu. Thể loại Sci-Fi không định danh cho một bộ phim duy nhất, nó chỉ là thuộc tính để sàng lọc. Hôm nay có thể có 5 phim Sci-Fi, ngày mai có thể có 10 phim.

Tại sao không nên hoán đổi?
Nếu bạn cố tình viết /movies?id=M001, về mặt kỹ thuật code vẫn chạy được, nhưng nó vi phạm tư duy RESTful (biến việc định danh tài nguyên thành một bộ lọc). Ngược lại, nếu viết /movies/Sci-Fi, hệ thống sẽ bị nhập nhằng (Ambiguous) không biết Sci-Fi là ID của một phim hay là một thể loại, gây khó khăn cho việc mở rộng API sau này.