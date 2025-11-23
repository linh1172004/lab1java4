package com.poly.entity; // Tên package phải khớp

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity // Đánh dấu đây là một Entity
@Table(name = "Users") // Chỉ rõ class này ánh xạ tới bảng tên là "Users"
public class User {

    @Id // Đánh dấu đây là khóa chính
    @Column(name = "Id") // Tên cột trong CSDL
    private String id;

    @Column(name = "Password")
    private String password;

    @Column(name = "Fullname")
    private String fullname;

    @Column(name = "Email")
    private String email;

    @Column(name = "Admin")
    private boolean admin = false; // Mặc định là false

    // ----- Getters and Setters -----
    // Bạn có thể tự gõ hoặc dùng IntelliJ generate (Alt + Insert > Getter and Setter)

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }
}