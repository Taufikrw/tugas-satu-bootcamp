package org.bootcamp;

import org.bootcamp.models.Karyawan;
import org.bootcamp.models.Manager;
import org.bootcamp.services.PaymentService;
import org.bootcamp.services.implement.AstraPay;
import org.bootcamp.services.implement.DokuPay;
import org.bootcamp.util.CurrencyHelper;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int i = 1;
        Karyawan[] karyawans = {
                new Karyawan("A1234", "Taufik Rahman", 1000000.00),
                new Karyawan("A1235", "Rahman Widodo", 1500000.00)
        };

        System.out.println("=== Daftar Data Karyawan ===");
        for (Karyawan karyawan: karyawans) {
            System.out.println("Karyawan ke-" + i);
            System.out.println("NPK : " + karyawan.getNpk());
            System.out.println("Nama : " + karyawan.getNama());
            System.out.println("Gapok : " + CurrencyHelper.formatToRupiah(karyawan.getGajiPokok()));
            i++;
        }

        Manager manager = new Manager("M1234", "Joko Widodo", 5000000.00, 2000000.00);
        System.out.println("=== Daftar Manager ===");
        System.out.println("NPK : " + manager.getNpk());
        System.out.println("Nama : " + manager.getNama());
        System.out.println("Gapok : " + CurrencyHelper.formatToRupiah(manager.getGajiPokok()));
        System.out.println("Tunjangan : " + CurrencyHelper.formatToRupiah(manager.getTunjangan()));
        System.out.println("Total Penghasilan : " + CurrencyHelper.formatToRupiah(manager.getTunjangan()));

        System.out.println("=== Transaksi ===");
        PaymentService astraPay = new AstraPay();
        System.out.println("Pembayaran Gapok " + manager.getNama() + " menggunakan " + astraPay.getProviderName());
        astraPay.pay(manager.getGajiPokok());

        PaymentService dokuPay = new DokuPay();
        System.out.println("Pembayaran Tunjangan " + manager.getNama() + " menggunakan " + dokuPay.getProviderName());
        dokuPay.pay(manager.getTunjangan());
    }
}