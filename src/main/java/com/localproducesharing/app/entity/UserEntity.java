package com.localproducesharing.app.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique=true)
    private String name;
    @Column(nullable = false, unique=true)
    private String email;
    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private  String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;
    @Column(nullable = false)
    private int creditCoins=0;

    private String refreshToken;
    private LocalDateTime refreshTokenExpiry;

    @Column(nullable = false)
    private int creditBalance = 0;




    public int getCreditBalance() {
        return creditBalance;
    }
    public void setCreditBalance(int creditBalance) {
        this.creditBalance = creditBalance;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public LocalDateTime getRefreshTokenExpiry() {
        return refreshTokenExpiry;
    }

    public void setRefreshTokenExpiry(LocalDateTime refreshTokenExpiry) {
        this.refreshTokenExpiry = refreshTokenExpiry;
    }

    @Column
    private String address;

    @Column(nullable = false)
    private boolean emailVerified = false;

    @Column
    private String confirmationCode;

    @Column
    private LocalDateTime confirmationExpiry;


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public int getCreditCoins() {
        return creditCoins;
    }
    public void setCreditCoins(int creditCoins) {
        this.creditCoins = creditCoins;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isEmailVerified() {
        return emailVerified;
    }

    public void setEmailVerified(boolean emailVerified) {
        this.emailVerified = emailVerified;
    }

    public String getConfirmationCode() {
        return confirmationCode;
    }

    public void setConfirmationCode(String confirmationCode) {
        this.confirmationCode = confirmationCode;
    }

    public LocalDateTime getConfirmationExpiry() {
        return confirmationExpiry;
    }

    public void setConfirmationExpiry(LocalDateTime confirmationExpiry) {
        this.confirmationExpiry = confirmationExpiry;
    }

}
