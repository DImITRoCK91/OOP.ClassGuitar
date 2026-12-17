package ZabGU;

// Главный (базовый) абстрактный класс
public abstract class Guitar {
    /// protected в Java — это модификатор доступа, который разрешает обращаться к полю, методу или конструктору внутри того же пакета и в классах-наследниках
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

    // Абстрактные методы: тела нет, каждый наследник обязан реализовать их сам
    public abstract void play();

    public abstract void tune();

    public abstract void strum();

    public abstract void changeStrings(int count);

    public abstract void info();
}
