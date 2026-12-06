package shop.service;

/** Membuat nomor invoice berurutan: INV-1001, INV-1002, ... */
public class OrderNumberGenerator {
    // 1. Field static tunggal
    private static final OrderNumberGenerator INSTANCE = new OrderNumberGenerator();

    private int counter = 1000;

    // 2. Constructor private
    private OrderNumberGenerator() { }

    // 3. Method akses global getInstance()
    public static OrderNumberGenerator getInstance() {
        return INSTANCE;
    }

    public String next() {
        counter++;
        return "INV-" + counter;
    }
}