# 📋 HƯỚNG DẪN SETUP DỰ ÁN CHO CÁC THÀNH VIÊN

## 🎯 Vấn đề được giải quyết
Mỗi thành viên có cấu hình cục bộ khác nhau (port, password, database name). 
File `application.properties` **KHÔNG còn** được track trên Git nữa, tránh xung đột khi push/pull.

---

## 📥 Lần đầu tiên nhận dự án

### 1. Clone repository
```powershell
git clone <your-repo-url>
cd myproject/api
```

### 2. Tạo file cấu hình cục bộ
```powershell
# Copy từ file mẫu
Copy-Item src/main/resources/application-example.properties src/main/resources/application.properties
```

### 3. Chỉnh sửa cấu hình cho máy của bạn
```powershell
# Mở file với editor
notepad src/main/resources/application.properties
```

**THAY ĐỔI CÀC GIỐNG NHƯ SAU:**

| Thông tin | Ví dụ | Ghi chú |
|-----------|-------|--------|
| `server.port` | `8081` hoặc `8082` | **Mỗi người dùng port khác** - person1: 8081, person2: 8082, person3: 8083 |
| `spring.datasource.url` | `jdbc:postgresql://localhost:5432/thehill_db` | Thay `5432` nếu PostgreSQL của bạn dùng port khác |
| `spring.datasource.username` | `postgres` | Username PostgreSQL của bạn |
| `spring.datasource.password` | `your_password` | **Password PostgreSQL của bạn** |
| `spring.mail.username` | `your_email@gmail.com` | Email Gmail của bạn (nếu dùng feature email) |
| `spring.mail.password` | `app_password` | App password Gmail (không phải mật khẩu thường) |

### 4. Kiểm tra PostgreSQL đang chạy
```powershell
# Windows - kiểm tra services đang chạy
Get-Service postgresql* | Select-Object Status, Name

# Hoặc kết nối test
psql -U postgres -d thehill_db -c "SELECT 1"
```

### 5. Chạy dự án
```powershell
cd d:\myproject\api
mvn clean install spring-boot:run
```

---

## 📝 Mỗi lần push/pull code

### ✅ Trước khi push
```powershell
# Kiểm tra git status - application.properties KHÔNG được included
git status

# Nếu application.properties xuất hiện trong unstaged changes, đừng push!
# Nó đã được git ignore, không cần lo lắng
```

### ✅ Sau khi pull code
**KHÔNG CẦN gì đặc biệt** - cấu hình cục bộ của bạn vẫn giữ nguyên!

---

## 🔒 **QUAN TRỌNG**
- ❌ **KHÔNG bao giờ** commit `application.properties`
- ❌ **KHÔNG bao giờ** share password thật trên Git
- ✅ Mỗi thành viên giữ `application.properties` cục bộ
- ✅ Chỉ `application-example.properties` được share trên Git

---

## 🐛 Nếu gặp lỗi

### Lỗi: "Connection refused" (Database)
```
Nguyên nhân: Database không chạy hoặc port không đúng
Cách sửa: 
1. Kiểm tra PostgreSQL service: Get-Service postgresql*
2. Xác nhận cổng trong application.properties khớp với cấu hình PostgreSQL
```

### Lỗi: "Port already in use"
```powershell
# Tìm process dùng port
netstat -ano | findstr :8081

# Tắt process (thay 1234 bằng PID)
taskkill /PID 1234 /F

# Hoặc đổi port trong application.properties (ví dụ thành 8084)
```

### Lỗi: "Invalid password"
```
Cách sửa: 
1. Kiểm tra password PostgreSQL: psql -U postgres
2. Cập nhật spring.datasource.password trong application.properties
```

---

## 📊 Cấu trúc dự án
```
api/
├── src/
│   └── main/
│       └── resources/
│           ├── application-example.properties  ✅ Share trên Git (mẫu)
│           └── application.properties          ❌ Cục bộ (git ignored)
├── pom.xml
├── mvnw / mvnw.cmd
└── ...
```

---

## 💡 Tips
- Mỗi lần thay đổi cấu hình, chỉ cần sửa `application.properties` cục bộ
- Không cần restart IDE, chỉ cần restart Spring Boot
- Nếu thêm cài đặt mới, cập nhật lại `application-example.properties` để thành viên khác copy

---

**Bất kỳ vấn đề? Liên hệ với team lead!** 🚀
