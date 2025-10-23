package com.company.projectname.domain.user.domain;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class User {
    
    private Long id;
    private String email;
    private String name;
    private String phoneNumber;
    private UserStatus status;
    
    public static User create(String email, String name, String phoneNumber) {
        return User.builder()
                .email(email)
                .name(name)
                .phoneNumber(phoneNumber)
                .status(UserStatus.ACTIVE)
                .build();
    }
    
    public void updateInfo(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }
    
    public void deactivate() {
        this.status = UserStatus.INACTIVE;
    }
    
    public boolean isActive() {
        return this.status == UserStatus.ACTIVE;
    }
}
