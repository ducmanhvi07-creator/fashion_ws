/**
 * Utility class để hash và verify password reset tokens
 * Sử dụng SHA-256 với pepper key
 * 
 * How to use:
 * java H
 * 
 * Output: Token + Hash giúp verify token trong database
 */
public class TokenHasher {
    public static void main(String[] args) {
        // ⚠️ THAY ĐỔI: Sử dụng pepper từ application.properties
        String pepper = "your-secret-pepper-key-12345";
        String email = "test@example.com";
        String[] tokens = {"613326", "701410", "701595", "945241"};
        
        System.out.println("Token Hasher - Sử dụng cho Password Reset");
        System.out.println("=".repeat(50));
        
        for (String token : tokens) {
            try {
                java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
                md.update((email + ":" + token + ":" + pepper).getBytes(java.nio.charset.StandardCharsets.UTF_8));
                byte[] hash = md.digest();
                
                StringBuilder sb = new StringBuilder();
                for (byte b : hash)
                    sb.append(String.format("%02x", b));
                
                System.out.println(token + " → " + sb.toString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
