package com.vshk.safeconnect.event;


import com.vshk.safeconnect.entity.UserEntity;
import com.vshk.safeconnect.enumeration.EventType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
public class UserEvent {
    private UserEntity user;
    private EventType type;
    private Map<?,?> data;

}
