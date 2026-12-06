package shop.demo;

import shop.model.Voucher;

public class VoucherDemo {
    public static void main(String[] args) {
        Voucher sah = new Voucher.Builder("KOPI20", 20)
                .minimumPurchase(100000)
                .description("Diskon 20% khusus pembelian kopi")
                .build();
        System.out.println("Berhasil: " + sah.getCode() + " (" + sah.getPercent() + "%)");

        try {
            Voucher tidakSah = new Voucher.Builder("HEMAT75", 75)
                    .build();
            System.out.println("Berhasil: " + tidakSah.getCode());
        } catch (IllegalStateException e) {
            System.out.println("Voucher ditolak -> " + e.getMessage());
        }
    }
}