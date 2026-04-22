package org.bootcamp.services.implement;

import org.bootcamp.services.PaymentService;
import org.bootcamp.util.CurrencyHelper;

public class AstraPay implements PaymentService {
    @Override
    public String getProviderName() {
        return "AstraPay";
    }

    @Override
    public void pay(Double amount) {
        System.out.println("Pembayaran " + CurrencyHelper.formatToRupiah(amount) + " pake " + getProviderName() + " berhasil");
    }
}
