package com.participatehere.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users", indexes = {
    @Index(name = "idx_user_email", columnList = "email")
})
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "student_id", nullable = false, length = 50)
    private String studentId;

    @Column(nullable = false, unique = true, length = 200)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Participation> participations = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Notification> notifications = new ArrayList<>();

    public enum Role { STUDENT, ADMIN }

    public User() {}
    public User(Long id, String firstName, String lastName, String studentId, String email, String password, Role role, LocalDateTime createdAt, List<Participation> participations, List<Notification> notifications) {
        this.id = id; this.firstName = firstName; this.lastName = lastName;
        this.studentId = studentId; this.email = email; this.password = password;
        this.role = role; this.createdAt = createdAt;
        this.participations = participations; this.notifications = notifications;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public List<Participation> getParticipations() { return participations; }
    public void setParticipations(List<Participation> participations) { this.participations = participations; }
    public List<Notification> getNotifications() { return notifications; }
    public void setNotifications(List<Notification> notifications) { this.notifications = notifications; }

    public static UserBuilder builder() { return new UserBuilder(); }
    public static class UserBuilder {
        private String firstName, lastName, studentId, email, password;
        private Role role;
        public UserBuilder firstName(String fn) { this.firstName = fn; return this; }
        public UserBuilder lastName(String ln) { this.lastName = ln; return this; }
        public UserBuilder studentId(String id) { this.studentId = id; return this; }
        public UserBuilder email(String e) { this.email = e; return this; }
        public UserBuilder password(String p) { this.password = p; return this; }
        public UserBuilder role(Role r) { this.role = r; return this; }
        public User build() {
            User u = new User(); u.setFirstName(firstName); u.setLastName(lastName);
            u.setStudentId(studentId); u.setEmail(email); u.setPassword(password);
            u.setRole(role); return u;
        }
    }
}
