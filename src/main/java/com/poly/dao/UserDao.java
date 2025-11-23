package com.poly.dao; // Tên package phải khớp

import com.poly.entity.User; // Import class User
import com.poly.utils.JpaUtil; // Import JpaUtil

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

public class UserDao {

    /**
     * BÀI 2: Thêm một User mới vào CSDL
     */
    public void create(User user) {
        EntityManager em = JpaUtil.getEntityManager(); // Lấy EntityManager
        EntityTransaction trans = em.getTransaction(); // Lấy Transaction
        try {
            trans.begin(); // Bắt đầu Transaction
            em.persist(user); // Lưu user
            trans.commit(); // Kết thúc Transaction
        } catch (Exception e) {
            trans.rollback(); // Rollback nếu có lỗi
            throw new RuntimeException(e);
        } finally {
            em.close(); // Đóng EntityManager
        }
    }

    /**
     * BÀI 2: Cập nhật một User
     */
    public void update(User user) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            em.merge(user); // Dùng merge để cập nhật
            trans.commit();
        } catch (Exception e) {
            trans.rollback();
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }

    /**
     * BÀI 2: Xóa một User theo ID
     */
    public void delete(String id) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            User user = em.find(User.class, id); // Tìm user
            if (user != null) {
                em.remove(user); // Xóa user
            }
            trans.commit();
        } catch (Exception e) {
            trans.rollback();
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }

    /**
     * BÀI 2: Tìm một User theo ID
     */
    public User findById(String id) {
        EntityManager em = JpaUtil.getEntityManager();
        User user = em.find(User.class, id); // Tìm theo khóa chính
        em.close();
        return user;
    }

    /**
     * BÀI 2: Lấy tất cả các User
     */
    public List<User> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        // HQL (Hibernate Query Language) - làm việc trên Entity (class)
        String hql = "SELECT o FROM User o";
        TypedQuery<User> query = em.createQuery(hql, User.class);
        List<User> list = query.getResultList();
        em.close();
        return list;
    }

    /**
     * BÀI 3: Tìm User theo email và vai trò (admin)
     */
    public List<User> findByEmailAndRole(String emailKeyword, boolean role) {
        EntityManager em = JpaUtil.getEntityManager();
        String hql = "SELECT o FROM User o WHERE o.email LIKE :email AND o.admin = :role";
        TypedQuery<User> query = em.createQuery(hql, User.class);

        // --- SỬA Ở ĐÂY ---
        // Xóa "%" + và + "%" để file Main.java có thể truyền vào "%@fpt.edu.vn"
        query.setParameter("email", emailKeyword); // Đặt tham số :email
        // ------------------

        query.setParameter("role", role); // Đặt tham số :role

        List<User> list = query.getResultList();
        em.close();
        return list;
    }

    /**
     * BÀI 4: Phân trang - Lấy User theo trang
     */
    public List<User> findAllPaginated(int pageNumber, int pageSize) {
        EntityManager em = JpaUtil.getEntityManager();
        String hql = "SELECT o FROM User o";
        TypedQuery<User> query = em.createQuery(hql, User.class);

        // Tính toán vị trí bắt đầu
        // Trang 1: (1 - 1) * 5 = 0 (bắt đầu từ 0)
        // Trang 2: (2 - 1) * 5 = 5 (bắt đầu từ 5)
        // Trang 3: (3 - 1) * 5 = 10 (bắt đầu từ 10)
        query.setFirstResult((pageNumber - 1) * pageSize);
        query.setMaxResults(pageSize); // Số lượng tối đa mỗi trang

        List<User> list = query.getResultList();
        em.close();
        return list;
    }
}