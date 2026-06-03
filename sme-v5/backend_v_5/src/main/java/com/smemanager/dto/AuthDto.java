package com.smemanager.dto;

public class AuthDto {

    public static class LoginRequest {
        private String email;
        private String password;
        public LoginRequest() {}
        public String getEmail()    { return email; }
        public String getPassword() { return password; }
        public void setEmail(String v)    { email    = v; }
        public void setPassword(String v) { password = v; }
    }

    public static class AuthResponse {
        private String token;
        private String role;
        private String fullName;
        private String email;
        private Long   userId;
        public AuthResponse() {}
        public String getToken()    { return token; }
        public String getRole()     { return role; }
        public String getFullName() { return fullName; }
        public String getEmail()    { return email; }
        public Long   getUserId()   { return userId; }
        public void setToken(String v)    { token    = v; }
        public void setRole(String v)     { role     = v; }
        public void setFullName(String v) { fullName = v; }
        public void setEmail(String v)    { email    = v; }
        public void setUserId(Long v)     { userId   = v; }
    }

    public static class RegisterRequest {
        private String fullName;
        private String email;
        private String password;
        private String role;
        private String department;
        private String phone;
        private String teamsId;
        public RegisterRequest() {}
        public String getFullName()   { return fullName; }
        public String getEmail()      { return email; }
        public String getPassword()   { return password; }
        public String getRole()       { return role; }
        public String getDepartment() { return department; }
        public String getPhone()      { return phone; }
        public String getTeamsId()    { return teamsId; }
        public void setFullName(String v)   { fullName   = v; }
        public void setEmail(String v)      { email      = v; }
        public void setPassword(String v)   { password   = v; }
        public void setRole(String v)       { role       = v; }
        public void setDepartment(String v) { department = v; }
        public void setPhone(String v)      { phone      = v; }
        public void setTeamsId(String v)    { teamsId    = v; }
    }
}
