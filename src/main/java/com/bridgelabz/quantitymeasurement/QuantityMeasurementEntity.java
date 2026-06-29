package com.bridgelabz.quantitymeasurement;

import java.io.Serializable;

public class QuantityMeasurementEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    private String operationType;
    private double firstValue;
    private String firstUnit;
    private double secondValue;
    private String secondUnit;
    private String targetUnit;
    private double result;
    private String resultUnit;
    private boolean hasError;
    private String errorMessage;

    // Default constructor for serialization
    public QuantityMeasurementEntity() {
    }

    // Constructor for single operand success (Convert)
    public QuantityMeasurementEntity(String operationType, QuantityModel<IMeasurable> operand, IMeasurable targetUnit, double result) {
        this.operationType = operationType;
        this.firstValue = operand.getValue();
        this.firstUnit = operand.getUnit().getUnitName();
        this.targetUnit = targetUnit.getUnitName();
        this.result = result;
        this.resultUnit = targetUnit.getUnitName();
        this.hasError = false;
    }

    // Constructor for binary operand success with target unit (Add, Subtract)
    public QuantityMeasurementEntity(String operationType, QuantityModel<IMeasurable> model1, QuantityModel<IMeasurable> model2, IMeasurable targetUnit, double result) {
        this.operationType = operationType;
        this.firstValue = model1.getValue();
        this.firstUnit = model1.getUnit().getUnitName();
        this.secondValue = model2.getValue();
        this.secondUnit = model2.getUnit().getUnitName();
        this.targetUnit = targetUnit.getUnitName();
        this.result = result;
        this.resultUnit = targetUnit.getUnitName();
        this.hasError = false;
    }

    // Constructor for binary operand success without target unit (Divide, Compare)
    public QuantityMeasurementEntity(String operationType, QuantityModel<IMeasurable> model1, QuantityModel<IMeasurable> model2, double result) {
        this.operationType = operationType;
        this.firstValue = model1.getValue();
        this.firstUnit = model1.getUnit().getUnitName();
        this.secondValue = model2.getValue();
        this.secondUnit = model2.getUnit().getUnitName();
        this.result = result;
        this.hasError = false;
    }

    // Constructor for single operand error (Convert)
    public QuantityMeasurementEntity(String operationType, QuantityDTO operand, String targetUnit, String errorMessage) {
        this.operationType = operationType;
        this.firstValue = operand.getValue();
        this.firstUnit = operand.getUnit();
        this.targetUnit = targetUnit;
        this.hasError = true;
        this.errorMessage = errorMessage;
    }

    // Constructor for binary operand error with target unit (Add, Subtract)
    public QuantityMeasurementEntity(String operationType, QuantityDTO q1, QuantityDTO q2, String targetUnit, String errorMessage) {
        this.operationType = operationType;
        this.firstValue = q1.getValue();
        this.firstUnit = q1.getUnit();
        this.secondValue = q2.getValue();
        this.secondUnit = q2.getUnit();
        this.targetUnit = targetUnit;
        this.hasError = true;
        this.errorMessage = errorMessage;
    }

    // Constructor for binary operand error without target unit (Divide, Compare)
    public QuantityMeasurementEntity(String operationType, QuantityDTO q1, QuantityDTO q2, String errorMessage) {
        this.operationType = operationType;
        this.firstValue = q1.getValue();
        this.firstUnit = q1.getUnit();
        this.secondValue = q2.getValue();
        this.secondUnit = q2.getUnit();
        this.hasError = true;
        this.errorMessage = errorMessage;
    }

    public String getOperationType() {
        return operationType;
    }

    public double getFirstValue() {
        return firstValue;
    }

    public String getFirstUnit() {
        return firstUnit;
    }

    public double getSecondValue() {
        return secondValue;
    }

    public String getSecondUnit() {
        return secondUnit;
    }

    public String getTargetUnit() {
        return targetUnit;
    }

    public double getResult() {
        return result;
    }

    public String getResultUnit() {
        return resultUnit;
    }

    public boolean isHasError() {
        return hasError;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    @Override
    public String toString() {
        if (hasError) {
            return "QuantityMeasurementEntity{Error in " + operationType + ": " + errorMessage + "}";
        }
        return "QuantityMeasurementEntity{" +
                "operationType='" + operationType + '\'' +
                ", firstOperand=" + firstValue + " " + firstUnit +
                (operationType.equals("ADD") || operationType.equals("SUBTRACT") || operationType.equals("COMPARE") || operationType.equals("DIVIDE") ?
                        ", secondOperand=" + secondValue + " " + secondUnit : "") +
                ", result=" + result + (resultUnit != null ? " " + resultUnit : "") +
                '}';
    }
}
