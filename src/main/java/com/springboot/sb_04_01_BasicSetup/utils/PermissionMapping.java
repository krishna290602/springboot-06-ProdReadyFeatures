package com.springboot.sb_04_01_BasicSetup.utils;

import com.springboot.sb_04_01_BasicSetup.entities.enums.Permission;
import com.springboot.sb_04_01_BasicSetup.entities.enums.Role;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.springboot.sb_04_01_BasicSetup.entities.enums.Permission.*;
import static com.springboot.sb_04_01_BasicSetup.entities.enums.Role.*;

public class PermissionMapping {

    private static final Map<Role, Set<Permission>> map = Map.of(
            USER, Set.of(USER_VIEW, POST_VIEW),
            CREATOR, Set.of(USER_VIEW, POST_VIEW, USER_UPDATE, POST_UPDATE),
            ADMIN, Set.of(USER_DELETE, POST_CREATE, POST_DELETE, USER_DELETE, USER_CREATE, POST_DELETE)
    );

    public static Set<SimpleGrantedAuthority> getAuthoritiesForRole(Role role) {
        return map.get(role).stream()
                .map(permission -> new SimpleGrantedAuthority(permission.name()))
                .collect(Collectors.toSet());
    }

}

