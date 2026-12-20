// Класс Student — один студент, который пришёл со своей сумкой
public class Student {

    // Поля private: изменить их снаружи напрямую нельзя (инкапсуляция)
    private String name;    // имя студента
    private int bagSize;    // размер сумки в литрах

    // Конструктор: вызывается при создании объекта, например new Student("Aliya", 15)
    public Student(String name, int bagSize) {
        if (name == null || name.isBlank()) {                      // проверяем, что имя не пустое и не null
            throw new IllegalArgumentException("Student name must not be empty"); // иначе выбрасываем ошибку
        }
        this.name = name.trim();                                   // убираем лишние пробелы по краям и сохраняем имя
        setBagSize(bagSize);                                       // размер ставим через сеттер, чтобы сработала проверка
    }

    // Сеттер: меняет размер сумки, но только если он правильный
    public void setBagSize(int size) {
        if (size < 1 || size > 100) {                       // по условию сумка от 1 до 100 литров
            throw new IllegalArgumentException("a bag must have 1-100 l");  // неверное значение -> ошибка
        }
        this.bagSize = size;       // значение правильное — сохраняем
    }

    // Геттер: возвращает имя
    public String getName() {
        return name;
    }

    // Геттер: возвращает размер сумки
    public int getBagSize() {
        return bagSize;
    }
}
