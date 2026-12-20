package ZabGU;

public class Main {
    public static void main(String[] args) {
        System.out.println("1 - Обычные объекты: ");
        // Guitar g = new Guitar("x", "y", 6);   // нельзя: Guitar абстрактный, ошибка компиляции
        AcousticGuitar acoustic = new AcousticGuitar("F310", "Yamaha", "дредноут", "ель");
        ElectricGuitar electric = new ElectricGuitar("Stratocaster", "Fender", 3);

        acoustic.tune();
        acoustic.putCapo(2);
        acoustic.info();
        electric.plugIn();
        electric.setVolume(8);
        electric.setEffect("овердрайв");
        electric.play();
        electric.info();

        System.out.println("\n2 - Ссылка на базовый класс: ");
        // в ссылку базового класса записываем объект наследника, созданный через new
        Guitar ref = new AcousticGuitar("AD810", "Cort", "гранд-аудиториум", "красное дерево");
        ref.play();    // можно: выполнится play() из AcousticGuitar
        ref.strum();   // можно: выполнится strum() из AcousticGuitar
        ref.tune();    // можно: tune() объявлен в Guitar, реализован в AcousticGuitar
        ref.info();    // можно: выполнится info() из AcousticGuitar
        // ref.putCapo(2);  // нельзя: ошибка компиляции, в Guitar нет putCapo

        System.out.println("\n3 - Массив ссылок на базовый класс: ");
        Guitar[] guitars = {
            new AcousticGuitar("Акустика", "Taylor", "джамбо", "клён"),
            new ElectricGuitar("Электро", "Gibson", 2),
            new ElectricGuitar("Другая электро", "Ibanez", 1)
        };
        for (Guitar g : guitars) {
            g.play();  // у каждого объекта выполняется своя версия
            g.strum();
        }

        System.out.println("\n4 - Методы наследника через ссылку: ");
        if (ref instanceof AcousticGuitar) {
            AcousticGuitar a = (AcousticGuitar) ref;   // приведение вниз
            a.putCapo(3);                              // теперь можно
            a.removeCapo();
        }

        try {
            ElectricGuitar wrong = (ElectricGuitar) ref;   // компилируется, но объект не электрогитара
            wrong.plugIn();
        } catch (ClassCastException e) {
            System.out.println("Ошибка: ref - это не ElectricGuitar (ClassCastException)");
        }

        System.out.println("\n5 - Исключения: ");
        try {
            electric.setVolume(15);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            acoustic.putCapo(20);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            electric.plugIn();   // уже подключена
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
