package ZabGU;

// Наследник 1: акустическая гитара
public class AcousticGuitar extends Guitar {
    private String bodyType;   // тип корпуса
    private String wood;       // порода дерева
    private int capoFret;      // лад каподастра, 0 - нет каподастра

    public AcousticGuitar(String name, String brand, String bodyType, String wood) {
        super(name, brand, 6);
        this.bodyType = bodyType;
        this.wood = wood;
        this.capoFret = 0;
    }
/// TODO: Добавить короткое описание методов
    // Реализация абстрактных методов Guitar
    @Override
    public void play() {
        System.out.println(name + ": мягкий акустический звук");
    }

    @Override
    public void tune() {
        tuned = true;
        System.out.println(name + ": настроено струн - " + strings);
    }

    @Override
    public void strum() {
        System.out.println(name + ": звонкий перебор струн");
    }

    @Override
    public void changeStrings(int count) {
        if (count < 4 || count > 12) {
            throw new IllegalArgumentException("Струн должно быть 4..12: " + count);
        }
        strings = count;
        tuned = false;
        System.out.println(name + ": теперь струн - " + strings + ", нужна настройка");
    }

    @Override
    public void info() {
        System.out.println("Гитара " + name + " (" + brand + "), струн: " + strings
                + ", настроена: " + (tuned ? "да" : "нет"));
        System.out.println("   корпус: " + bodyType + ", дерево: " + wood
                + ", каподастр: " + (capoFret == 0 ? "нет" : capoFret + " лад"));
    }

    // методы только этого класса
    public void putCapo(int fret) {
        if (fret < 1 || fret > 12) {
            throw new IllegalArgumentException("Лад должен быть 1..12: " + fret);
        }
        capoFret = fret;
        System.out.println(name + ": каподастр на ладу " + capoFret);
    }

    public void removeCapo() {
        if (capoFret == 0) {
            throw new IllegalStateException("Каподастр не установлен");
        }
        capoFret = 0;
        System.out.println(name + ": каподастр снят");
    }
}
