package com.carbon.app.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class EmissionLog {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(name = "user_id")   // 🔥 MAPS TO DB COLUMN
private Long userId;

private double electricity;
private double fuel;
private double waste;

@Column(name = "monthly_co2kg")   // 🔥 MATCH DB
private double monthlyCo2Kg;

private LocalDateTime createdAt = LocalDateTime.now();

public Long getId() { return id; }

public Long getUserId() { return userId; }   // ✅ FIXED
public void setUserId(Long userId) { this.userId = userId; }

public double getElectricity() { return electricity; }
public void setElectricity(double electricity) { this.electricity = electricity; }

public double getFuel() { return fuel; }
public void setFuel(double fuel) { this.fuel = fuel; }

public double getWaste() { return waste; }
public void setWaste(double waste) { this.waste = waste; }

public double getMonthlyCo2Kg() { return monthlyCo2Kg; }
public void setMonthlyCo2Kg(double monthlyCo2Kg) { this.monthlyCo2Kg = monthlyCo2Kg; }

public LocalDateTime getCreatedAt() { return createdAt; }


}
