package com.hotel.reservation.dto;

public class LoginResponseDTO {
    private Integer userId;
    private String username;
    private String fullName;
    private String roleName;

    public LoginResponseDTO() {}

    public LoginResponseDTO(Integer userId, String username, String fullName, String roleName) {
        this.userId = userId;
        this.username = username;
        this.fullName = fullName;
        this.roleName = roleName;
    }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }
}
