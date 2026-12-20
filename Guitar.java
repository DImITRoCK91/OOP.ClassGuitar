package ZabGU;

// Главный (базовый) абстрактный класс
public abstract class Guitar {
    /// protected в Java — это модификатор доступа, который разрешает обращаться к полю, методу или конструктору внутри того же пакета и в классах-наследниках
    protected String name; // название модели гитары (например Stratocaster)
    protected String brand; // фирма-производитель
    protected int strings; // кол-во струн
    protected boolean tuned; // настроена ли гитара

    /// Конструктор базового класса
    public Guitar(String name, String brand, int strings) {
        this.name = name;
        this.brand = brand;
        this.strings = strings;
        this.tuned = false;
    }

    // Абстрактные методы: тела нет, каждый наследник обязан реализовать их сам
    ///  Издавать звук, либо играть
    public abstract void play();
    /// Настроить гитару
    public abstract void tune();
    ///  Брякать, либо ударять по стурнам
    public abstract void strum();
    /// Замена стру, count - новое кол-во струн
    public abstract void changeStrings(int count);
    ///  Вывести информацию о гитаре
    public abstract void info();
}
