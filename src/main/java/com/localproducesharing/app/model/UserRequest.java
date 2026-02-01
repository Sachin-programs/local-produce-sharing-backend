package com.localproducesharing.app.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;

public class UserRequest {

    @NotBlank(message = "name is required")
    @Size(min = 2,max = 50,message = "name must me between 2 to 50 characters")
    private String name;

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;

    @NotBlank(message = "phone number is required")
    @Size(min = 10,max = 10, message = "Please enter valid 10 digit number")
    private String phone;

    @NotBlank(message = "Password can not be blank")
    @Size(min=6)
    private String password;

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public UserRequest(){};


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
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }


}
