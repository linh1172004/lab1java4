package com.poly.test;

import com.poly.dao.UserDao;
import com.poly.entity.User;
import com.poly.utils.JpaUtil;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Khởi tạo UserDao
        UserDao dao = new UserDao();

        // --- CHUẨN BỊ USER CHO BÀI 3 & 4 ---
        // Thêm 15 user test (chỉ chạy 1 lần)
        System.out.println("--- Đang thêm user test cho Bài 3 & 4 ---");
        try {
            // Tạo 1 user admin có mail FPT
            User adminFpt = new User();
            adminFpt.setId("AdminFPT");
            adminFpt.setPassword("123");
            adminFpt.setFullname("Admin FPT");
            adminFpt.setEmail("admin@fpt.edu.vn");
            adminFpt.setAdmin(true);
            // dao.create(adminFpt); // (Bỏ comment để chạy 1 lần)

            // Tạo 1 user thường có mail FPT (để test Bài 3)
            User userFpt = new User();
            userFpt.setId("UserFPT");
            userFpt.setPassword("123");
            userFpt.setFullname("User FPT");
            userFpt.setEmail("user@fpt.edu.vn");
            userFpt.setAdmin(false);
             //dao.create(userFpt); // (Bỏ comment để chạy 1 lần)

            // Tạo 15 user test (để test Bài 4)
            for (int i = 1; i <= 15; i++) {
                User u = new User();
                u.setId("Test" + i);
                u.setPassword("123");
                u.setFullname("Test User " + i);
                u.setEmail("test" + i + "@other.com"); // Email khác
                u.setAdmin(false);
                 //dao.create(u); // (Bỏ comment để chạy 1 lần)
            }
            System.out.println("Đã thêm user test (Nếu bạn đã chạy 1 lần, hãy comment lại các lệnh create!)");
        } catch (Exception e) {
            System.out.println("Lỗi khi thêm user test (Có thể do user đã tồn tại): " + e.getMessage());
        }
        // --- KẾT THÚC CHUẨN BỊ ---


        System.out.println("\n--- 4. Test Find All (Kiểm tra tất cả user) ---");
        List<User> userList = dao.findAll();
        userList.forEach(u -> System.out.println("User: " + u.getFullname() + " - " + u.getEmail()));


        System.out.println("\n--- 5. Test BÀI 3 (Find by Email and Role) ---");
        System.out.println("Đang tìm user (email kết thúc bằng '@fpt.edu.vn' VÀ role=false)...");
        // Gọi hàm đã sửa:
        List<User> emailList = dao.findByEmailAndRole("%@fpt.edu.vn", false);
        emailList.forEach(u -> System.out.println("User tìm thấy (Bài 3): " + u.getFullname()));


        System.out.println("\n--- 6. Test BÀI 4 (Pagination) ---");
        // Yêu cầu: Lấy trang 3, mỗi trang 5 user
        int pageNumber = 3;
        int pageSize = 5;
        System.out.println("Đang lấy trang " + pageNumber + " với " + pageSize + " user/trang");
        // Gọi hàm với tham số mới:
        List<User> pageList = dao.findAllPaginated(pageNumber, pageSize);
        pageList.forEach(u -> System.out.println("Page " + pageNumber + " User: " + u.getFullname()));


        // Rất quan trọng: Đóng kết nối khi chương trình kết thúc
        JpaUtil.shutdown();
        System.out.println("\n--- Đã đóng kết nối JPA ---");
    }
}