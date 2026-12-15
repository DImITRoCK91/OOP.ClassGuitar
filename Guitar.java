// Главный (базовый) класс
package ZabGU;

public class Guitar {
    protected String name;
    protected String brand;
    protected int strings;
    protected boolean tuned;

    public Guitar(String name, String brand, int strings) {
        this.name = name;
        this.brand = brand;
        this.strings = strings;
        this.tuned = false;
    }

    public void play() {
        System.out.println(name + ": играет гитара");
    }

    public void tune() {
        tuned = true;
        System.out.println(name + ": настроено струн - " + strings);
    }

    public void strum() {
        System.out.println(name + ": бой по струнам");
    }

    public void changeStrings(int count) {
        if (count < 4 || count > 12) {
            throw new IllegalArgumentException("Струн должно быть 4..12: " + count);
        }
        strings = count;
        tuned = false;
        System.out.println(name + ": теперь струн - " + strings + ", нужна настройка");
    }

    public void info() {
        System.out.println("Гитара " + name + " (" + brand + "), струн: " + strings
                + ", настроена: " + (tuned ? "да" : "нет"));
    }
}
