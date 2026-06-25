package com.app.quantitymeasurement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuantityMeasurementDTO {
    private Long id;
    private Double thisValue;
    private String thisUnit;
    private String thisMeasurementType;
    private Double thatValue;
    private String thatUnit;
    private String thatMeasurementType;
    private String operation;
    private String resultString;
    private Double resultValue;
    private String resultUnit;
    private String resultMeasurementType;
    private String errorMessage;
    private boolean error;
    private LocalDateTime createdAt;

    public static QuantityMeasurementDTO fromEntity(QuantityMeasurementEntity entity) {
        if (entity == null) {
            return null;
        }
        return QuantityMeasurementDTO.builder()
                .id(entity.getId())
                .thisValue(entity.getThisValue())
                .thisUnit(entity.getThisUnit())
                .thisMeasurementType(entity.getThisMeasurementType())
                .thatValue(entity.getThatValue())
                .thatUnit(entity.getThatUnit())
                .thatMeasurementType(entity.getThatMeasurementType())
                .operation(entity.getOperation())
                .resultString(entity.getResultString())
                .resultValue(entity.getResultValue())
                .resultUnit(entity.getResultUnit())
                .resultMeasurementType(entity.getResultMeasurementType())
                .errorMessage(entity.getErrorMessage())
                .error(entity.isError())
                .createdAt(entity.getCreatedAt())
                .build();
    }

    public QuantityMeasurementEntity toEntity() {
        return QuantityMeasurementEntity.builder()
                .id(this.id)
                .thisValue(this.thisValue)
                .thisUnit(this.thisUnit)
                .thisMeasurementType(this.thisMeasurementType)
                .thatValue(this.thatValue)
                .thatUnit(this.thatUnit)
                .thatMeasurementType(this.thatMeasurementType)
                .operation(this.operation)
                .resultString(this.resultString)
                .resultValue(this.resultValue)
                .resultUnit(this.resultUnit)
                .resultMeasurementType(this.resultMeasurementType)
                .errorMessage(this.errorMessage)
                .error(this.error)
                .createdAt(this.createdAt)
                .build();
    }

    public static List<QuantityMeasurementDTO> fromEntityList(List<QuantityMeasurementEntity> entities) {
        if (entities == null) {
            return java.util.Collections.emptyList();
        }
        return entities.stream()
                .map(QuantityMeasurementDTO::fromEntity)
                .collect(Collectors.toList());
    }
}
