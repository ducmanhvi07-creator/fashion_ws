# 🚀 TheHill API - Multi-Member Development Setup

## ✅ Những gì đã được tối ưu

### 1. **Giải quyết vấn đề Config conflict**
- ✅ `application.properties` **KHÔNG còn tracked** trên Git
- ✅ Mỗi thành viên có cấu hình cục bộ riêng
- ✅ Tạo file mẫu `application-example.properties` để share

### 2. **Tối ưu cấu trúc dự án**
- ✅ Đã xóa file dư thừa: `HELP.md`, `rewrite.yml`, `H.java`
- ✅ Tạo thư mục `/scripts` để quản lý SQL scripts và utilities
- ✅ Tổ chức lại code sạch sẽ và gọn gàng

### 3. **Cập nhật .gitignore**
- ✅ Thêm ignore cho `application.properties`
- ✅ Thêm ignore cho `.env` files
- ✅ Thêm ignore cho `*.log` files

---

## 📋 Hướng dẫn cho từng thành viên

### **THÀNH VIÊN 1 (Bạn - đang setup)**

#### 1️⃣ Cập nhật cấu hình cục bộ
```powershell
# File cần sửa:
notepad src/main/resources/application.properties
```

**Thay đổi những giá trị này theo máy của bạn:**

```properties
# Port - THAY ĐỔI THÀNH 8081 (riêng cho bạn)
server.port=8081

# Database - Sửa NẾAM postgres của bạn dùng cấu hình khác
spring.datasource.url=jdbc:postgresql://localhost:5432/thehill_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD_HERE

# Email - Sửa nếu muốn test gửi email
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password_here
```

#### 2️⃣ Chạy dự án
```powershell
cd d:\myproject\api
mvn clean install spring-boot:run
```

**Database sẽ tự tạo từ JPA entities** ✅ (không cần script SQL)

---

### **THÀNH VIÊN 2 & 3 (Các thành viên khác)**

#### 1️⃣ Clone/Pull repository
```powershell
git clone <repo-url>
cd myproject\api
```

#### 2️⃣ Tạo file cấu hình cục bộ
```powershell
# Copy từ mẫu
Copy-Item src/main/resources/application-example.properties `
          src/main/resources/application.properties
```

#### 3️⃣ Sửa cấu hình
```powershell
notepad src/main/resources/application.properties
```

**Cấu hình QUAN TRỌNG (mỗi người khác nhau):**

| Người | Port | Ghi chú |
|------|------|--------|
| **Thành viên 1** | `8081` | Người đang setup |
| **Thành viên 2** | `8082` | Thay đổi ở `server.port=8082` |
| **Thành viên 3** | `8083` | Thay đổi ở `server.port=8083` |

**Database & Mail:**
- Database: Sửa `spring.datasource` theo cấu hình PostgreSQL cục bộ
- Mail: Cập nhật `spring.mail.username` và `spring.mail.password`

#### 4️⃣ Chạy dự án
```powershell
cd d:\myproject\api
mvn clean install spring-boot:run
```

---

## 📂 Cấu trúc dự án sau khi tối ưu

```
api/
├── scripts/                           # 📝 SQL scripts & utilities
│   ├── clear_tokens.sql              # Script xóa reset tokens
│   └── TokenHasher.java              # Utility hash tokens
│
├── src/
│   └── main/
│       └── resources/
│           ├── application-example.properties  ✅ SHARE trên Git (mẫu)
│           ├── application.properties          ❌ Cục bộ (git ignored)
│           ├── static/
│           └── templates/
│
├── pom.xml                            # Dependencies
├── SETUP_GUIDE.md                     # Hướng dẫn chi tiết
├── README.md                          # File này
├── .gitignore                         # Git configuration (đã cập nhật)
└── ...
```

---

## 🔄 Quy trình Push/Pull an toàn

### ✅ **Trước khi PUSH**
```powershell
# 1. Kiểm tra git status
git status

# 2. Xác nhận application.properties KHÔNG trong danh sách commit
# Output sẽ hiển thị nó đã bị git ignore ✓

# 3. Commit & push code
git add .
git commit -m "Tính năng: thêm..."
git push
```

### ✅ **Sau khi PULL**
```powershell
# Cấu hình cục bộ của bạn VẪN GIỮ NGUYÊN - không cần làm gì!
git pull

# Nếu có dependency mới, cập nhật
mvn clean install
```

---

## 🐛 Xử lý lỗi thường gặp

### ❌ Lỗi 1: "ERROR o.a.c.c.StandardEngine: Exception loading sessions"
```
Nguyên nhân: Password database sai hoặc database không chạy
Cách sửa:
1. Kiểm tra PostgreSQL chạy: 
   psql -U postgres -c "SELECT 1"
2. Sửa password trong application.properties
3. Chạy lại: mvn clean install spring-boot:run
```

### ❌ Lỗi 2: "Address already in use :8081"
```powershell
# Tìm process
netstat -ano | findstr :8081

# Tắt process (thay PID)
taskkill /PID 1234 /F

# Hoặc đổi port trong application.properties thành 8084
```

### ❌ Lỗi 3: "No suitable driver found"
```
Nguyên nhân: PostgreSQL driver hoặc JDBC_URL sai
Cách sửa:
1. Kiểm tra spring.datasource.url có đúng không
2. Format: jdbc:postgresql://localhost:PORT/DATABASE
3. Chạy lại build: mvn clean compile
```

### ❌ Lỗi 4: "Conflicted files" sau khi pull
```powershell
# Nếu application.properties xuất hiện trong conflict
# Đừng lo, nó đã được git ignore
# CHỈ giữ cấu hình cục bộ của bạn!

git checkout --theirs src/main/resources/application.properties
git add .
git commit -m "Resolve: keep local config"
```

---

## 💾 Backup Database Reset Tokens

Nếu cần xóa tất cả password reset tokens:

```powershell
# Chạy SQL script
psql -U postgres -d thehill_db -f scripts/clear_tokens.sql

# Hoặc chạy lệnh trực tiếp
psql -U postgres -d thehill_db -c "DELETE FROM password_reset_tokens;"
```

---

## 🔐 Bảo mật - QUAN TRỌNG

### ⚠️ KHÔNG BỀO GIỜ:
- ❌ Commit `application.properties` thực tế
- ❌ Share password thật trên Git/Slack
- ❌ Để credentials trong code comment
- ❌ Push `.env` file nếu sử dụng

### ✅ LUÔN:
- ✅ Giữ `application.properties` cục bộ
- ✅ Sử dụng `.gitignore` để bỏ config files
- ✅ Cộp credentials từ `application-example.properties.`
- ✅ Yêu cầu team lead nếu cần shared credentials

---

## 🚀 Chạy Server - Lệnh nhanh

### Lần đầu tiên (sau khi clone):
```powershell
cd d:\myproject\api
Copy-Item src/main/resources/application-example.properties `
          src/main/resources/application.properties
# Sau đó sửa application.properties theo cấu hình của bạn
mvn clean install spring-boot:run
```

### Lần tiếp theo:
```powershell
cd d:\myproject\api
mvn clean install spring-boot:run
```

### Nếu muốn rebuild nhanh hơn:
```powershell
cd d:\myproject\api
mvn spring-boot:run
```

---

## 📞 Hỗ trợ

Nếu gặp vấn đề:
1. Kiểm tra file bạn sửa: `src/main/resources/application.properties`
2. Đọc lại hướng dẫn trên cho phần lỗi tương tự
3. Liên hệ team lead với thông báo lỗi chi tiết

---

**Last updated:** March 4, 2026  
**Version:** 1.0 - Multi-Member Config Setup

✨ **Now you're all set!** Start coding! 🎉
