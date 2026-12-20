// Класс LockerRoom — вся раздевалка, то есть все шкафчики спортзала
public class LockerRoom {

    private Locker[] lockers;   // массив шкафчиков (ArrayList запрещён условием)
    private int count;          // сколько шкафчиков уже добавлено в массив

    // Конструктор: создаём пустой массив нужной длины
    public LockerRoom(int capacity) {
        if (capacity < 1) {                                     // хотя бы один шкафчик
            throw new IllegalArgumentException("the number of lockers must be 1 or more");
        }
        lockers = new Locker[capacity];   // пока все ячейки массива пустые (null)
        count = 0;                        // шкафчиков ещё нет
    }

    // Добавить шкафчик. Номер выдаётся по порядку: 1, 2, 3, ... (правило 1)
    public void addLocker(int size) {
        if (count == lockers.length) {                          // массив заполнен
            throw new IllegalStateException("there is no place for more lockers");
        }
        lockers[count] = new Locker(count + 1, size);   // номер = count + 1, размер проверит Locker
        count++;                                        // шкафчиков стало на один больше
    }

    // Найти шкафчик студента по имени. Если у него нет шкафчика — вернуть null
    public Locker find(String name) {
        for (int i = 0; i < count; i++) {                       // идём только по добавленным шкафчикам
            Student owner = lockers[i].getOwner();              // кто лежит в этом шкафчике
            if (owner != null && owner.getName().equals(name)) {  // шкафчик занят именно этим студентом
                return lockers[i];
            }
        }
        return null;                                            // никого с таким именем нет
    }

    // Дать студенту шкафчик (правила 2 и 3). Возвращает выданный шкафчик
    public Locker put(Student student) {
        if (find(student.getName()) != null) {                  // правило 3: только один шкафчик
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        Locker best = null;                                     // лучший найденный шкафчик
        for (int i = 0; i < count; i++) {                       // правило 2: ищем самый маленький подходящий
            // строгое "<": при равных размерах остаётся первый, то есть с меньшим номером
            if (lockers[i].fits(student) && (best == null || lockers[i].getSize() < best.getSize())) {
                best = lockers[i];
            }
        }
        if (best == null) {                                     // ни один шкафчик не подошёл
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);                                      // кладём сумку
        return best;
    }

    // Студент забирает сумку. Возвращает шкафчик, который освободился
    public Locker take(String name) {
        Locker locker = where(name);   // where сам выдаст ошибку, если шкафчика нет
        locker.take();                 // освобождаем шкафчик
        return locker;
    }

    // Где сумка студента (команда where). Если шкафчика нет — ошибка
    public Locker where(String name) {
        Locker locker = find(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        return locker;
    }

    // Все шкафчики построчно (команда status)
    public String getStatus() {
        String text = "";
        for (int i = 0; i < count; i++) {
            text += lockers[i].toString() + "\n";               // каждую строку описывает сам Locker
        }
        return text;
    }

    // Отчёт (команда report): шкафчики с пустым местом и итоги
    public String getReport() {
        String text = "";
        int occupied = 0;      // сколько шкафчиков занято
        int freeVolume = 0;    // объём свободных шкафчиков
        int usedVolume = 0;    // объём занятых шкафчиков
        int bags = 0;          // сколько литров занимают сумки

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            text += locker.toReportString() + "\n";            // строка отчёта для шкафчика
            if (locker.isFree()) {
                freeVolume += locker.getSize();                // свободный — весь объём в свободные
            } else {
                occupied++;
                usedVolume += locker.getSize();                // занятый — его объём в занятые
                bags += locker.getOwner().getBagSize();        // и добавляем размер сумки
            }
        }
        int empty = usedVolume - bags;                         // пустота внутри занятых шкафчиков

        text += "Occupied lockers: " + occupied + " of " + count + "\n";
        text += "Free volume: " + freeVolume + " l\n";
        text += "Occupied volume: " + usedVolume + " l (bags " + bags + " l, empty " + empty + " l)\n";
        return text;
    }
}

