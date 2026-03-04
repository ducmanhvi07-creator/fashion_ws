@echo off
REM Script chạy Spring Boot Server - TheHill API
REM Sử dụng: run.cmd hoặc double-click trực tiếp

echo.
echo ======================================
echo   TheHill API - Spring Boot Server
echo ======================================
echo.

REM Màu sắc
color 0A

echo [*] Kiểm tra Maven...
if not exist "mvnw.cmd" (
    echo [X] Lỗi: mvnw.cmd không tìm thấy
    echo [*] Hãy chắc chắn bạn đang ở trong thư mục d:\myproject\api
    pause
    exit /b 1
)

echo [✓] Maven wrapper tìm thấy

echo [*] Cleaning & Building...
call mvnw.cmd clean package -DskipTests -q

if %errorlevel% neq 0 (
    echo [X] Build thất bại
    echo [*] Lỗi: Kiểm tra cấu hình database trong application.properties
    pause
    exit /b 1
)

echo [✓] Build thành công

echo.
echo [*] Khởi động Spring Boot Server...
echo [*] Server sẽ chạy tại: http://localhost:8081 (hoặc port khác nếu bạn sửa)
echo [*] Nhấn Ctrl+C để dừng server
echo.

call mvnw.cmd spring-boot:run

pause
