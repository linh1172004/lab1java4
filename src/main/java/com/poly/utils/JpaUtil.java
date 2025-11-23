package com.poly.utils; // Tên package phải khớp

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JpaUtil {
    private static EntityManagerFactory factory;

    // Hàm này để lấy EntityManager
    public static EntityManager getEntityManager() {
        if (factory == null || !factory.isOpen()) {
            // Tên "PolyOE" phải khớp với 'persistence-unit name' trong file persistence.xml
            factory = Persistence.createEntityManagerFactory("PolyOE");
        }
        return factory.createEntityManager();
    }

    // Hàm này để đóng kết nối khi chương trình kết thúc
    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
        factory = null;
    }
}