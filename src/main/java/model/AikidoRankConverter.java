package model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class AikidoRankConverter implements AttributeConverter<AikidoRank, String> {
    @Override
    public String convertToDatabaseColumn(AikidoRank attribute) {
        return attribute != null ? attribute.name() : null; // store "WHITE_BELT"
    }

    @Override
    public AikidoRank convertToEntityAttribute(String dbData) {
        return dbData != null ? AikidoRank.valueOf(dbData) : null;
    }
}
