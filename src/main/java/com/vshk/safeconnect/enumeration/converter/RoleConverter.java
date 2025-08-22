package com.vshk.safeconnect.enumeration.converter;

import com.vshk.safeconnect.enumeration.Authority;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Convert;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class RoleConverter implements AttributeConverter<Authority,String> {
    @Override
    public String convertToDatabaseColumn(Authority authority) {
        if (authority == null)
            return  null;

        return authority.getValue();
    }

    @Override
    public Authority convertToEntityAttribute(String s) {
        if(s == null)
            return null;
        return Stream.of(Authority.values()).filter(authority -> authority.getValue().equals(s)).findFirst().orElseThrow(IllegalArgumentException::new);
    }
}
