package com.vshk.safeconnect.enumeration;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static com.vshk.safeconnect.constant.Constants.*;


@Getter
@AllArgsConstructor
public enum Authority {
    USER(USER_AUTHORITIES )    ,
    ADMIN(ADMIN_AUTHORITIES),
    SUPER_ADMIN(SUPER_ADMIN_AUTHORITIES),
    MANAGER(MANAGER_AUTHORITIES);

    private final String value;

}
