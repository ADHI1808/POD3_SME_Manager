package com.smemanager.entity;

import com.smemanager.enums.UserRole;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
public class User implements UserDetails {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)               private String        fullName;
    @Column(nullable = false, unique = true) private String        email;
    @Column(nullable = false)               private String        password;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)               private UserRole      role;
    private String department;
    private String phone;
    private String teamsId;
    @Column(nullable = false)               private boolean       active = true;
    @Column(updatable = false)              private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public User() {}

    @PrePersist  void onCreate() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); }
    @PreUpdate   void onUpdate() { updatedAt = LocalDateTime.now(); }

    @Override public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }
    @Override public String  getUsername()             { return email; }
    @Override public boolean isAccountNonExpired()     { return true; }
    @Override public boolean isAccountNonLocked()      { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled()               { return active; }

    public Long          getId()          { return id; }
    public String        getFullName()    { return fullName; }
    public String        getEmail()       { return email; }
    public String        getPassword()    { return password; }
    public UserRole      getRole()        { return role; }
    public String        getDepartment()  { return department; }
    public String        getPhone()       { return phone; }
    public String        getTeamsId()     { return teamsId; }
    public boolean       isActive()       { return active; }
    public LocalDateTime getCreatedAt()   { return createdAt; }
    public LocalDateTime getUpdatedAt()   { return updatedAt; }

    public void setId(Long v)                       { id = v; }
    public void setFullName(String v)               { fullName = v; }
    public void setEmail(String v)                  { email = v; }
    public void setPassword(String v)               { password = v; }
    public void setRole(UserRole v)                 { role = v; }
    public void setDepartment(String v)             { department = v; }
    public void setPhone(String v)                  { phone = v; }
    public void setTeamsId(String v)                { teamsId = v; }
    public void setActive(boolean v)                { active = v; }
    public void setCreatedAt(LocalDateTime v)       { createdAt = v; }
    public void setUpdatedAt(LocalDateTime v)       { updatedAt = v; }
}
