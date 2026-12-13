package com.jecrc.eventmanagement.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("registration")
public class RegistrationConfig {

    private boolean enabled;
    private int maxParticipants;
    private double fee;
    private int discount;
    private String lastDate;

    public boolean isEnabled() {
        return enabled;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public double getFee() {
        return fee;
    }

    public int getDiscount() {
        return discount;
    }

    public String getLastDate() {
        return lastDate;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setMaxParticipants(int maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    public void setLastDate(String lastDate) {
        this.lastDate = lastDate;
    }
}