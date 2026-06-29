package com.app.quantitymeasurement;

import com.app.quantitymeasurement.controller.QuantityMeasurementController;
import com.app.quantitymeasurement.model.*;
import com.app.quantitymeasurement.unit.*;
import com.app.quantitymeasurement.repository.QuantityMeasurementRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

public class QuantityMeasurementApp {
    private static final Logger logger = LoggerFactory.getLogger(QuantityMeasurementApp.class);
    private static QuantityMeasurementApp instance;
    private final QuantityMeasurementController controller;
    private final QuantityMeasurementRepository repository;

    private QuantityMeasurementApp(ApplicationContext context) {
        logger.info("Initializing Quantity Measurement Application from Spring Context...");
        this.repository = context != null ? context.getBean(QuantityMeasurementRepository.class) : null;
        this.controller = context != null ? context.getBean(QuantityMeasurementController.class) : null;
    }

    public static synchronized QuantityMeasurementApp getInstance() {
        if (instance == null) {
            instance = new QuantityMeasurementApp(null);
        }
        return instance;
    }

    public QuantityMeasurementController getController() {
        return controller;
    }

    public QuantityMeasurementRepository getRepository() {
        return repository;
    }

    public void closeResources() {
        logger.info("Closing resources held by repository...");
    }

    public void deleteAllMeasurements() {
        logger.info("Deleting all measurements from repository...");
        if (repository != null) {
            repository.deleteAll();
        }
    }

    // =========================================================================
    // BACKWARD COMPATIBILITY CODE (Do not modify to ensure legacy tests pass)
    // =========================================================================

    public static class Feet {
        private final Quantity quantity;

        public Feet(double value) {
            this.quantity = new Quantity(value, LengthUnit.FEET);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Feet other = (Feet) obj;
            return this.quantity.equals(other.quantity);
        }
    }

    public static class Inches {
        private final Quantity quantity;

        public Inches(double value) {
            this.quantity = new Quantity(value, LengthUnit.INCH);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Inches other = (Inches) obj;
            return this.quantity.equals(other.quantity);
        }
    }

    public static boolean compareFeet(double f1, double f2) {
        return new Feet(f1).equals(new Feet(f2));
    }

    public static boolean compareInches(double i1, double i2) {
        return new Inches(i1).equals(new Inches(i2));
    }

    public static double demonstrateConversion(double value, IMeasurable fromUnit, IMeasurable toUnit) {
        if (fromUnit.getClass() != toUnit.getClass()) {
            throw new IllegalArgumentException("Incompatible categories");
        }
        return fromUnit.convertToBaseUnit(value) / toUnit.getConversionFactor();
    }

    public static <U extends IMeasurable> Quantity<U> demonstrateConversion(Quantity<U> quantity, U targetUnit) {
        return quantity.convertTo(targetUnit);
    }

    public static boolean demonstrateEquality(Quantity<?> q1, Quantity<?> q2) {
        if (q1 == null) {
            return q2 == null;
        }
        return q1.equals(q2);
    }

    public static boolean demonstrateComparison(double v1, IMeasurable u1, double v2, IMeasurable u2) {
        if (u1.getClass() != u2.getClass()) {
            return false;
        }
        Quantity<IMeasurable> q1 = new Quantity<>(v1, u1);
        Quantity<IMeasurable> q2 = new Quantity<>(v2, u2);
        return demonstrateEquality(q1, q2);
    }

    public static <U extends IMeasurable> Quantity<U> demonstrateAddition(Quantity<U> q1, Quantity<U> q2) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.add(q2);
    }

    public static <U extends IMeasurable> Quantity<U> demonstrateAddition(Quantity<U> q1, Quantity<U> q2, U targetUnit) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.add(q2, targetUnit);
    }

    public static <U extends IMeasurable> Quantity<U> demonstrateSubtraction(Quantity<U> q1, Quantity<U> q2) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.subtract(q2);
    }

    public static <U extends IMeasurable> Quantity<U> demonstrateSubtraction(Quantity<U> q1, Quantity<U> q2, U targetUnit) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.subtract(q2, targetUnit);
    }

    public static <U extends IMeasurable> double demonstrateDivision(Quantity<U> q1, Quantity<U> q2) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.divide(q2);
    }

    // =========================================================================
    // MAIN METHOD (Spring Boot Controller Demonstrations with Logger)
    // =========================================================================

    public static void main(String[] args) {
        logger.info("==================================================");
        logger.info("   QUANTITY MEASUREMENT SYSTEM - SPRING BOOT JPA ");
        logger.info("==================================================");

        ApplicationContext context = SpringApplication.run(QuantityMeasurementAppApplication.class, args);
        instance = new QuantityMeasurementApp(context);
        QuantityMeasurementController controller = instance.getController();

        logger.info("Example 1: Saving a Quantity Comparison to Database");
        try {
            QuantityDTO first = new QuantityDTO(1.0, "FEET");
            first.setMeasurementType("LENGTH");
            QuantityDTO second = new QuantityDTO(12.0, "INCHES");
            second.setMeasurementType("LENGTH");
            QuantityMeasurementDTO result = controller.compare(new QuantityInputDTO(first, second, null)).getBody();
            logger.info("Input: equals(1.0 FEET, 12.0 INCHES) -> Output: {}", result.getResultString());
        } catch (Exception e) {
            logger.error("Error comparing quantities", e);
        }

        logger.info("Example 2: Temperature Addition Attempt");
        try {
            QuantityDTO t1 = new QuantityDTO(100.0, "CELSIUS");
            t1.setMeasurementType("TEMPERATURE");
            QuantityDTO t2 = new QuantityDTO(50.0, "CELSIUS");
            t2.setMeasurementType("TEMPERATURE");
            controller.add(new QuantityInputDTO(t1, t2, "CELSIUS"));
        } catch (Exception e) {
            logger.info("Output: Throws Exception: \"{}\"", e.getMessage());
        }

        logger.info("Example 3: Cross-Category Operation Prevention");
        try {
            QuantityDTO len = new QuantityDTO(1.0, "FEET");
            len.setMeasurementType("LENGTH");
            QuantityDTO wt = new QuantityDTO(1.0, "KILOGRAM");
            wt.setMeasurementType("WEIGHT");
            controller.add(new QuantityInputDTO(len, wt, "FEET"));
        } catch (Exception e) {
            logger.info("Output: Throws Exception: \"{}\"", e.getMessage());
        }

        if (instance.getRepository() != null) {
            List<QuantityMeasurementEntity> list = instance.getRepository().findAll();
            logger.info("Retrieving Measurements from DB (Total: {}):", list.size());
            for (QuantityMeasurementEntity entity : list) {
                logger.info("Saved Measurement Record: {}", entity);
            }
        }

        // Clean up database records at termination
        instance.deleteAllMeasurements();
        logger.info("==================================================");
    }
}
