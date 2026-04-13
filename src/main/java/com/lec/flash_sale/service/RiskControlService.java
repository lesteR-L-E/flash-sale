package com.lec.flash_sale.service;

public interface RiskControlService {
    public void markHighRisk(Long userId);

    public boolean isHighRisk(Long userId);
}
