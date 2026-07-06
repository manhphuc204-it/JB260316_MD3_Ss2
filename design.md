## Hệ Thống Quản Lý Công Việc (Task & User Management System)
## 1. Nguyên Tắc Thiết Kế & Quy Tắc Đặt Tên (RESTful Best Practices)
- **Danh từ số nhiều (Plural Nouns):** Toàn bộ các resource endpoints sử dụng danh từ số nhiều làm định danh chính:
  - Quản lý người dùng: '/users'
  - Quản lý công việc: '/tasks'
- **Phương thức HTTP (HTTP Methods):**
  - `GET`: Lấy dữ liệu (không làm thay đổi trạng thái hệ thống).
  - `POST`: Tạo mới tài nguyên.
  - `PUT`: Cập nhật toàn bộ tài nguyên (thay thế).
  - `PATCH`: Cập nhật một phần tài nguyên (ví dụ: chỉ cập nhật trạng thái, vai trò).
  - `DELETE`: Xóa tài nguyên.
- **Quan hệ phân cấp (Sub-resources):** Sử dụng đường dẫn dạng `/users/{userId}/tasks` để liệt kê hoặc quản lý các công việc thuộc về một người dùng cụ thể.
- **Tìm kiếm và Lọc (Filtering & Query Params):** Sử dụng các Query Parameters (ví dụ: `?priority=high`) thay vì tạo các endpoint tĩnh không chuẩn.
- **HTTP Status Codes:**
  - `200 OK`: Yêu cầu thành công.
  - `201 Created`: Tạo mới tài nguyên thành công.
  - `204 No Content`: Xóa thành công hoặc không có dữ liệu trả về.
  - `400 Bad Request`: Dữ liệu gửi lên không hợp lệ (Validation fails).
  - `404 Not Found`: Tài nguyên yêu cầu không tồn tại.
---
## 2. Thiết Kế Cơ Sở Dữ Liệu & Thực Thể (Models)

### 2.1. User Model
```json
{
  "id": 1,
  "username": "hoangnv",
  "email": "hoangnv@example.com",
  "role": "MEMBER" 
}
```

### 2.2. Task Model
```json
{
  "id": 101,
  "title": "Hoàn thành tài liệu thiết kế API",
  "description": "Viết file design.md mô tả kiến trúc RESTful",
  "priority": "HIGH", 
  "status": "TODO",   
  "userId": 1         
}
```

---

## 3. Thiết Kế Chi Tiết Các Endpoints

### 3.1. Lấy toàn bộ danh sách công việc & người dùng
#### 3.1.1. Lấy danh sách công việc
- **Endpoint:** `GET /tasks`
- **Mô tả:** Lấy danh sách toàn bộ các task đang có trong hệ thống (Hỗ trợ phân trang và lọc nếu cần).
- **Phản hồi thành công (200 OK):**
  ```json
  [
    {
      "id": 101,
      "title": "Hoàn thành tài liệu thiết kế API",
      "description": "Viết file design.md",
      "priority": "HIGH",
      "status": "TODO",
      "userId": 1
    }
  ]
  ```

#### 3.1.2. Lấy danh sách người dùng
- **Endpoint:** `GET /users`
- **Mô tả:** Lấy danh sách tất cả người dùng trong hệ thống.
- **Phản hồi thành công (200 OK):**
  ```json
  [
    {
      "id": 1,
      "username": "hoangnv",
      "email": "hoangnv@example.com",
      "role": "MEMBER"
    }
  ]
  ```

---

### 3.2. Tạo mới công việc & người dùng
#### 3.2.1. Tạo mới công việc
- **Endpoint:** `POST /tasks`
- **Yêu cầu (Body - JSON):**
  ```json
  {
    "title": "Thiết kế cơ sở dữ liệu",
    "description": "Tạo các bảng cho dự án mới",
    "priority": "HIGH",
    "status": "TODO",
    "userId": 1
  }
  ```
- **Ràng buộc kiểm tra (Validation):**
  - `title`: Không được để trống (NotBlank), độ dài từ 5 - 150 ký tự.
  - `priority`: Phải là một trong các giá trị hợp lệ (`LOW`, `MEDIUM`, `HIGH`).
  - `userId`: Không được null (NotNull).
- **Phản hồi thành công (201 Created):**
  ```json
  {
    "id": 102,
    "title": "Thiết kế cơ sở dữ liệu",
    "description": "Tạo các bảng cho dự án mới",
    "priority": "HIGH",
    "status": "TODO",
    "userId": 1
  }
  ```

#### 3.2.2. Tạo mới người dùng
- **Endpoint:** `POST /users`
- **Yêu cầu (Body - JSON):**
  ```json
  {
    "username": "nguyenvanan",
    "email": "an.nv@example.com",
    "role": "MEMBER"
  }
  ```
- **Ràng buộc kiểm tra (Validation):**
  - `username`: Không được để trống, không chứa ký tự đặc biệt, từ 3-50 ký tự.
  - `email`: Định dạng email hợp lệ (Email), không được để trống.
  - `role`: Không được trống, mặc định có thể là `MEMBER`.
- **Phản hồi thành công (201 Created):**
  ```json
  {
    "id": 2,
    "username": "nguyenvanan",
    "email": "an.nv@example.com",
    "role": "MEMBER"
  }
  ```

---

### 3.3. Cập nhật trạng thái công việc & vai trò người dùng
#### 3.3.1. Cập nhật trạng thái công việc
- **Endpoint:** `PATCH /tasks/{id}/status` hoặc `PATCH /tasks/{id}`
  > *Khuyến nghị:* Dùng `PATCH /tasks/{id}` cho cập nhật một phần thực thể là chuẩn RESTful nhất.
- **Yêu cầu (Body - JSON):**
  ```json
  {
    "status": "IN_PROGRESS"
  }
  ```
- **Phản hồi thành công (200 OK):**
  ```json
  {
    "id": 101,
    "title": "Hoàn thành tài liệu thiết kế API",
    "description": "Viết file design.md",
    "priority": "HIGH",
    "status": "IN_PROGRESS",
    "userId": 1
  }
  ```

#### 3.3.2. Cập nhật vai trò người dùng
- **Endpoint:** `PATCH /users/{id}/role` hoặc `PATCH /users/{id}`
- **Yêu cầu (Body - JSON):**
  ```json
  {
    "role": "MANAGER"
  }
  ```
- **Phản hồi thành công (200 OK):**
  ```json
  {
    "id": 1,
    "username": "hoangnv",
    "email": "hoangnv@example.com",
    "role": "MANAGER"
  }
  ```

---

### 3.4. Xóa một công việc & một người dùng khỏi hệ thống
#### 3.4.1. Xóa một công việc
- **Endpoint:** `DELETE /tasks/{id}`
- **Mô tả:** Xóa công việc khỏi hệ thống theo ID.
- **Phản hồi thành công (204 No Content):** Không trả về body.

#### 3.4.2. Xóa một người dùng
- **Endpoint:** `DELETE /users/{id}`
- **Mô tả:** Xóa người dùng theo ID.
  > *Lưu ý (Foreign Key Logic):* Khi xóa người dùng, cần xử lý logic khóa ngoại (Ví dụ: Xóa toàn bộ task của người dùng đó bằng cascade, hoặc set `userId` của các task liên quan về `null`, hoặc từ chối xóa nếu người dùng còn task chưa hoàn thành).
- **Phản hồi thành công (204 No Content):** Không trả về body.

---

### 3.5. Tìm các công việc có mức độ ưu tiên là "high"
- **Endpoint:** `GET /tasks?priority=HIGH`
- **Mô tả:** Lọc danh sách công việc bằng cách sử dụng Query Parameter `priority`.
- **Phản hồi thành công (200 OK):**
  ```json
  [
    {
      "id": 101,
      "title": "Hoàn thành tài liệu thiết kế API",
      "description": "Viết file design.md",
      "priority": "HIGH",
      "status": "TODO",
      "userId": 1
    }
  ]
  ```

---

### 3.6. Tìm các công việc có độ ưu tiên là "high" và giao cho người dùng ID là 1
Có hai cách tiếp cận RESTful chuẩn cho yêu cầu này:

#### Cách 1: Sử dụng Query Parameters lọc trực tiếp (Khuyên dùng khi lọc đa tiêu chí trên toàn hệ thống)
- **Endpoint:** `GET /tasks?priority=HIGH&userId=1`
- **Mô tả:** Lọc trên danh sách tổng của tasks với hai tham số lọc.
- **Phản hồi thành công (200 OK):**
  ```json
  [
    {
      "id": 101,
      "title": "Hoàn thành tài liệu thiết kế API",
      "priority": "HIGH",
      "status": "TODO",
      "userId": 1
    }
  ]
  ```

#### Cách 2: Kết hợp Path Variable và Query Parameter (Bản chất quan hệ cha-con)
- **Endpoint:** `GET /users/1/tasks?priority=HIGH`
- **Mô tả:** Truy xuất tất cả công việc của user có ID = 1 và lọc các công việc có priority là HIGH.

---

### 3.7. Liệt kê toàn bộ công việc của 1 người dùng
- **Endpoint:** `GET /users/{userId}/tasks`
- **Mô tả:** Sử dụng Nested Resource URI để biểu thị mối quan hệ phân cấp của dữ liệu.
- **Ví dụ:** `GET /users/1/tasks`
- **Phản hồi thành công (200 OK):**
  ```json
  [
    {
      "id": 101,
      "title": "Hoàn thành tài liệu thiết kế API",
      "description": "Viết file design.md",
      "priority": "HIGH",
      "status": "TODO",
      "userId": 1
    }
  ]
  ```

---

### 3.8. Gắn công việc cho người dùng (Assign Task to User)
Gắn/phân công một công việc có sẵn cho một người dùng có thể thiết kế theo các cách sau tùy thuộc vào logic nghiệp vụ:

#### Cách 1: Sử dụng PATCH cập nhật trường `userId` của Task (Chuẩn RESTful nhất)
- **Endpoint:** `PATCH /tasks/{taskId}`
- **Yêu cầu (Body - JSON):**
  ```json
  {
    "userId": 1
  }
  ```
- **Phản hồi thành công (200 OK):** Trả về đối tượng Task đã cập nhật `userId`.

#### Cách 2: Endpoint chuyên biệt cho hành động Phân Công (Assignment)
- **Endpoint:** `PUT /tasks/{taskId}/assignee`
- **Yêu cầu (Body - JSON):**
  ```json
  {
    "userId": 1
  }
  ```
- **Phản hồi thành công (200 OK):**
  ```json
  {
    "id": 101,
    "title": "Hoàn thành tài liệu thiết kế API",
    "userId": 1
  }
  ```

---

## 4. Minh Họa Code Spring Boot & Validation (Tham Khảo)

Dưới đây là cấu trúc code Java tham khảo để xử lý các dữ liệu JSON và Validation được yêu cầu:

### 4.1. Lớp DTO nhận yêu cầu & Validation

```java
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TaskCreateRequest {
    @NotBlank(message = "Tiêu đề công việc không được để trống")
    @Size(min = 5, max = 150, message = "Tiêu đề công việc phải từ 5 đến 150 ký tự")
    private String title;

    private String description;

    @NotBlank(message = "Độ ưu tiên không được để trống")
    @Pattern(regexp = "^(LOW|MEDIUM|HIGH)$", message = "Độ ưu tiên phải là LOW, MEDIUM hoặc HIGH")
    private String priority;

    @NotBlank(message = "Trạng thái không được để trống")
    @Pattern(regexp = "^(TODO|IN_PROGRESS|DONE)$", message = "Trạng thái phải là TODO, IN_PROGRESS hoặc DONE")
    private String status;

    @NotNull(message = "ID người dùng không được để trống")
    private Long userId; // Foreign Key association logic
}
```

### 4.2. Controller xử lý RESTful API

```java
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class TaskController {

    // 2. Create a new task (Use @PostMapping and @RequestBody with @Valid for validation)
    @PostMapping("/tasks")
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskCreateRequest request) {
        // Save to database via Service layer
        TaskResponse response = taskService.createTask(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 5 & 6. Find tasks by priority or assigned user
    @GetMapping("/tasks")
    public ResponseEntity<List<TaskResponse>> getTasks(
            @RequestParam(value = "priority", required = false) String priority,
            @RequestParam(value = "userId", required = false) Long userId) {
        
        List<TaskResponse> tasks = taskService.getTasks(priority, userId);
        return ResponseEntity.ok(tasks);
    }

    // 7. List all tasks of a specific user
    @GetMapping("/users/{userId}/tasks")
    public ResponseEntity<List<TaskResponse>> getTasksByUserId(@PathVariable Long userId) {
        List<TaskResponse> tasks = taskService.getTasksByUserId(userId);
        return ResponseEntity.ok(tasks);
    }
}
```

---
**Tổng Kết Danh Sách Đường Dẫn (Cheat Sheet API):**

| STT | Chức năng | Method | URI | Query Params / Body |
|---|---|---|---|---|
| 1.a | Lấy toàn bộ công việc | `GET` | `/tasks` | Không |
| 1.b | Lấy toàn bộ người dùng | `GET` | `/users` | Không |
| 2.a | Tạo mới công việc | `POST` | `/tasks` | Request Body (JSON) |
| 2.b | Tạo mới người dùng | `POST` | `/users` | Request Body (JSON) |
| 3.a | Cập nhật trạng thái công việc | `PATCH` | `/tasks/{id}` | `{"status": "..."}` |
| 3.b | Cập nhật vai trò người dùng | `PATCH` | `/users/{id}` | `{"role": "..."}` |
| 4.a | Xóa một công việc | `DELETE`| `/tasks/{id}` | Không |
| 4.b | Xóa một người dùng | `DELETE`| `/users/{id}` | Không |
| 5 | Tìm công việc độ ưu tiên "high" | `GET` | `/tasks` | `?priority=HIGH` |
| 6 | Tìm công việc "high" của user 1 | `GET` | `/tasks` hoặc `/users/1/tasks` | `?priority=HIGH&userId=1` hoặc `?priority=HIGH` |
| 7 | Liệt kê công việc của 1 user | `GET` | `/users/{userId}/tasks` | Không |
| 8 | Gắn công việc cho người dùng | `PATCH` | `/tasks/{taskId}` | `{"userId": userId}` |
