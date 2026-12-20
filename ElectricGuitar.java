package ZabGU;

// Наследник 2: электрогитара
/// extends Guitar - класс наследует все protected-поля родителя: name, brand, strings, tuned
public class ElectricGuitar extends Guitar {
    private int pickups;         // количество звукоснимателей
    private int volume;          // громкость 0-10
    private boolean pluggedIn;   // подключена ли к усилителю
    private String effect;       // эффект: "чистый", "овердрайв" и т.д.

    /// Конструктор электронной гитары
    public ElectricGuitar(String name, String brand, int pickups) {
        /// super в Java - это ссылка на родительский класс (суперкласс) текущего объекта
        super(name, brand, 6);
        this.pickups = pickups;
        this.volume = 5;
        this.pluggedIn = false;
        this.effect = "чистый";
    }

    // Реализация абстрактных методов Guitar
    /// Реализация play, гитара играет
    @Override
    public void play() {
        if (pluggedIn) {
            System.out.println(name + ": громкость " + volume + ", звук: " + effect);
        } else {
            System.out.println(name + ": тихий звук без усилителя");
        }
    }

    /// Реализация tune, настраиваем, ставим флаг tuned = true
    @Override
    public void tune() {
        tuned = true;
        System.out.println(name + ": настроено струн - " + strings);
    }

    /// Реализация strum, резкий бой по струнам
    @Override
    public void strum() {
        System.out.println(name + ": резкий бой по струнам");
    }

    /// Реализация changeStrings, смена струн с проверкой диапазона
    @Override
    public void changeStrings(int count) {
        if (count < 4 || count > 12) {
            throw new IllegalArgumentException("Струн должно быть 4..12: " + count);
        }
        strings = count;
        tuned = false;
        System.out.println(name + ": теперь струн - " + strings + ", нужна настройка");
    }
    /// Вывод общей информации и характеристика электрогитары
    @Override
    public void info() {
        System.out.println("Гитара " + name + " (" + brand + "), струн: " + strings
                + ", настроена: " + (tuned ? "да" : "нет")); /// Тернарный оператор - запись: (условие ? Значение_если_true : значение_если_false)
        System.out.println("   звукоснимателей: " + pickups + ", громкость: " + volume
                + ", эффект: " + effect + ", подключена: " + (pluggedIn ? "да" : "нет"));
    }

    // методы только этого класса
    /// Подключить гитару
    public void plugIn() {
        if (pluggedIn) {
            // Исключение, которое выбрасывается, когда метод вызывают в неподходящее время или когда объект не может выполнить операцию
            throw new IllegalStateException("Гитара уже подключена");
        }
        pluggedIn = true;
        System.out.println(name + ": подключена к усилителю");
    }

    ///  Выключить гитару
    public void unplug() {
        if (!pluggedIn) {
            throw new IllegalStateException("Гитара не подключена");
        }
        pluggedIn = false;
        System.out.println(name + ": отключена от усилителя");
    }

    /// Сеттер громкости, выкрутить громкость гитары на определённый уровень, на вход volume
    public void setVolume(int volume) {
        if (volume < 0 || volume > 10) {
            throw new IllegalArgumentException("Громкость должна быть 0..10: " + volume);
        }
        this.volume = volume;
        System.out.println(name + ": громкость " + this.volume);
    }

    ///  Сеттер эффекта, поставить любой эффект
    public void setEffect(String effect) {
        this.effect = effect;
        System.out.println(name + ": эффект " + effect);
    }
}
