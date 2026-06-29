package com.app.quantitymeasurement;

import com.app.quantitymeasurement.repository.IQuantityMeasurementRepository;
import com.app.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import com.app.quantitymeasurement.repository.QuantityMeasurementDatabaseRepository;
import com.app.quantitymeasurement.services.IQuantityMeasurementService;
import com.app.quantitymeasurement.services.QuantityMeasurementServiceImpl;
import com.app.quantitymeasurement.controller.QuantityMeasurementController;
import com.app.quantitymeasurement.util.ApplicationConfig;
import com.app.quantitymeasurement.util.ConnectionPool;

public class QuantityMeasurementFactory {

    private static ConnectionPool sharedPool;

    public static synchronized IQuantityMeasurementRepository createRepository() {
        ApplicationConfig config = ApplicationConfig.getInstance();
        String repoType = config.getProperty("app.repository.type", "cache");
        
        if ("database".equalsIgnoreCase(repoType)) {
            if (sharedPool == null) {
                sharedPool = new ConnectionPool(config);
            }
            return new QuantityMeasurementDatabaseRepository(sharedPool);
        }
        return QuantityMeasurementCacheRepository.getInstance();
    }

    public static IQuantityMeasurementService createService(IQuantityMeasurementRepository repository) {
        return new QuantityMeasurementServiceImpl(repository);
    }

    public static QuantityMeasurementController createController(IQuantityMeasurementService service) {
        return new QuantityMeasurementController(service);
    }
}
