// Класс Locker — один шкафчик в раздевалке
public class Locker {

    private int number;      // номер шкафчика: 1, 2, 3, ...
    private int size;        // размер шкафчика в литрах
    private Student owner;   // чья сумка лежит внутри; null — шкафчик пустой

    // Конструктор: создаёт шкафчик с номером и размером, сначала он свободен
    public Locker(int number, int size) {
        if (size < 1 || size > 100) {                                   // размер должен быть 1-100
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;    // хозяина нет — шкафчик свободен
    }

    // Свободен ли шкафчик? true, если внутри никого нет
    public boolean isFree() {
        return owner == null;
    }

    // Подходит ли шкафчик студенту: он свободен И сумка помещается
    public boolean fits(Student student) {
        return isFree() && student.getBagSize() <= size;   // <= : сумка ровно по размеру тоже влезает
    }

    // Положить сумку студента в шкафчик
    public void put(Student student) {
        if (!fits(student)) {                                // занят или сумка слишком большая
            throw new IllegalStateException("locker " + number + " is not suitable");
        }
        owner = student;      // запоминаем, чья сумка внутри
    }

    // Забрать сумку: шкафчик снова свободен, возвращаем студента
    public Student take() {
        Student student = owner;   // запоминаем, кто был внутри
        owner = null;              // освобождаем шкафчик
        return student;
    }

    // Сколько литров осталось пустыми внутри
    public int getEmptySpace() {
        if (isFree()) {
            return size;                         // пустой шкафчик — свободен весь объём
        }
        return size - owner.getBagSize();        // размер шкафчика минус размер сумки
    }

    // Геттеры — чтобы другие классы могли прочитать private поля
    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    // Строка для команды status, например "Locker 4 (30 l): Dias, bag 25 l"
    public String toString() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }

    // Строка для команды report: то же самое + сколько места пусто
    public String toReportString() {
        if (isFree()) {
            return toString();
        }
        return toString() + ", empty " + getEmptySpace() + " l";
    }
}

