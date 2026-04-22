package org.bootcamp.services;

public interface PaymentService {
    public String getProviderName();
    public void pay(Double amount);
}
