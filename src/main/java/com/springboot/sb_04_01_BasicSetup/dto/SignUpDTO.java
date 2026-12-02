package com.springboot.sb_04_01_BasicSetup.dto;

import com.springboot.sb_04_01_BasicSetup.entities.enums.Permission;
import com.springboot.sb_04_01_BasicSetup.entities.enums.Role;
import lombok.Data;

import java.util.Set;

@Data
public class SignUpDTO {
    private String name;
    private String email;
    private String password;
    private Set<Role> roles;
    private Set<Permission> permissions;
}
