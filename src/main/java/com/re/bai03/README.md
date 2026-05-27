# Phần 1 – Lý thuyết

# So sánh @PathVariable và @RequestParam

| Tiêu chí | @PathVariable | @RequestParam |
|---|---|---|
| Vị trí trên URL | Nằm trong path URL | Nằm sau dấu `?` |
| Mục đích | Định danh tài nguyên cụ thể | Lọc, tìm kiếm, phân trang |
| Bắt buộc | Thường bắt buộc | Có thể optional |
| RESTful | Đại diện tài nguyên | Đại diện điều kiện truy vấn |
| Ví dụ | `/movies/M001` | `/movies?genre=Sci-Fi` |

---

# 1. @PathVariable là gì?

`@PathVariable` dùng để lấy dữ liệu trực tiếp từ đường dẫn URL.

Ví dụ:

```http
GET /api/v1/movies/M001
```

Trong URL trên:

```text
M001
```

là định danh của tài nguyên movie.

Code:

```java
@GetMapping("/movies/{movieId}")
public Movie getMovieById(@PathVariable String movieId)
```

Spring sẽ lấy:

```text
M001
```

gán vào biến:

```java
movieId
```

---

# 2. Khi nào dùng @PathVariable?

Dùng khi:

- truy cập tài nguyên cụ thể
- dữ liệu là ID duy nhất
- tài nguyên tồn tại độc lập

Ví dụ thực tế:

```http
/users/10
/orders/1001
/products/P001
/movies/M001
```

Đây đều là định danh của tài nguyên.

---

# 3. @RequestParam là gì?

`@RequestParam` dùng để lấy tham số query trên URL.

Ví dụ:

```http
GET /api/v1/movies?genre=Sci-Fi
```

Trong đó:

```text
genre=Sci-Fi
```

là query parameter.

Code:

```java
@GetMapping("/movies")
public List<Movie> getMoviesByGenre(@RequestParam String genre)
```

Spring sẽ lấy:

```text
Sci-Fi
```

gán vào biến:

```java
genre
```

---

# 4. Khi nào dùng @RequestParam?

Dùng khi:

- lọc dữ liệu
- tìm kiếm
- sắp xếp
- phân trang

Ví dụ:

```http
/products?category=phone
/users?page=1
/movies?genre=Drama
/orders?status=pending
```

Đây không phải ID tài nguyên mà chỉ là điều kiện truy vấn.

---

# 5. Tình huống nào dùng gì?

## Tình huống A — Xem chi tiết phim

Request:

```http
GET /api/v1/movies/M001
```

Phải dùng:

```java
@PathVariable
```

vì:

- M001 là ID của movie
- đang truy cập tài nguyên cụ thể
- movie tồn tại độc lập

---

## Tình huống B — Lọc theo thể loại

Request:

```http
GET /api/v1/movies?genre=Sci-Fi
```

Phải dùng:

```java
@RequestParam
```

vì:

- genre chỉ là điều kiện lọc
- không phải định danh movie
- có thể thay đổi linh hoạt

---

# 6. Tại sao không thể hoán đổi?

Nếu dùng sai:

```http
/api/v1/movies/Sci-Fi
```

thì hệ thống sẽ hiểu:

```text
Sci-Fi
```

là ID của movie chứ không phải thể loại.

Điều này làm URL mất ý nghĩa RESTful.

Ngược lại:

```http
/api/v1/movies?id=M001
```

vẫn chạy được nhưng không RESTful bằng:

```http
/api/v1/movies/M001
```

vì ID tài nguyên nên nằm trong path.

---

# 7. Thiết kế RESTful chuẩn hơn là gì?

RESTful chuẩn:

## Định danh tài nguyên

```http
GET /api/v1/movies/M001
```

Dùng:

```java
@PathVariable
```

---

## Lọc/tìm kiếm tài nguyên

```http
GET /api/v1/movies?genre=Sci-Fi
```

Dùng:

```java
@RequestParam
```

---

# 8. Kết luận

- `@PathVariable` dùng cho ID tài nguyên
- `@RequestParam` dùng cho lọc/tìm kiếm
- Không nên hoán đổi vì sẽ làm sai ý nghĩa RESTful của URL
- URL RESTful cần thể hiện rõ:
    - tài nguyên nằm ở path
    - điều kiện truy vấn nằm ở query parameter