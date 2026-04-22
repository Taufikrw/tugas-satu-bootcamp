package org.bootcamp.util;

import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyHelper {
    public static String formatToRupiah(Double num) {
        Locale localId = new Locale("id", "ID");
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(localId);
        return rupiah.format(num);
    }
}
