package com.carbon.app.service;

import com.carbon.app.model.EmissionLog;
import com.carbon.app.model.User;
import com.carbon.app.repository.EmissionRepository;
import com.carbon.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    @Autowired
    private EmissionRepository emissionRepo;

    @Autowired
    private UserRepository userRepo;

    public double calculate(double electricity, double fuel, double waste) {

        double electricityEm = electricity * 0.82;
        double fuelEm = fuel * 2.31;
        double wasteEm = waste * 0.5;

        return electricityEm + fuelEm + wasteEm;
    }

    public double logEmission(Long userId, double electricity, double fuel, double waste) {

        double co2 = electricity * 0.82 + fuel * 2.31 + waste * 0.5;

        EmissionLog log = new EmissionLog();
        log.setUserId(userId);
        log.setElectricity(electricity);
        log.setFuel(fuel);
        log.setWaste(waste);
        log.setMonthlyCo2Kg(co2);

        emissionRepo.save(log);

        User user = userRepo.findById(userId).orElse(null);
        if (user != null) {
            user.setCoins(user.getCoins() + 5);
            userRepo.save(user);
        }

        return co2;
    }
}