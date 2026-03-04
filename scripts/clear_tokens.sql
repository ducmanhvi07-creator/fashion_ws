-- Xóa tất cả password reset tokens
-- Chạy lệnh này khi cần clear database tokens
DELETE FROM password_reset_tokens;

-- Kiểm tra số lượng tokens còn lại
SELECT COUNT(*) FROM password_reset_tokens;
