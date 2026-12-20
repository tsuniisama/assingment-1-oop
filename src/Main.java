import java.util.Scanner;

// Main только читает команды, создаёт объекты, вызывает их методы и печатает результат.
// Все правила (размеры, выбор шкафчика, один шкафчик на студента) находятся в других классах.
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);   // читаем с клавиатуры (консоли)

        // ---- Task 1: создаём шкафчики ----
        LockerRoom room = null;
        while (room == null) {                      // повторяем, пока не введут правильное число
            try {
                int n = toNumber(scanner.nextLine().trim());   // строка 1: сколько шкафчиков
                room = new LockerRoom(n);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        String[] sizes = scanner.nextLine().trim().split("\\s+");   // строка 2: размеры через пробел
        for (String s : sizes) {
            try {
                room.addLocker(toNumber(s));        // добавляем шкафчик
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());     // неверный размер — пишем и идём дальше
            }
        }
        System.out.print(room.getStatus());         // печатаем все шкафчики

        // ---- Task 2 и 3: читаем команды, пока есть строки ----
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;                           // пустую строку пропускаем
            }
            String[] words = line.split("\\s+");    // "put Aliya 15" -> {"put", "Aliya", "15"}

            try {
                if (words[0].equals("put") && words.length == 3) {
                    Student student = new Student(words[1], toNumber(words[2]));  // создаём студента
                    Locker locker = room.put(student);                            // даём шкафчик
                    System.out.println(student.getName() + " -> locker " + locker.getNumber()
                            + " (" + locker.getSize() + " l)");

                } else if (words[0].equals("take") && words.length == 2) {
                    Locker locker = room.take(words[1]);
                    System.out.println(words[1] + " took the bag from locker " + locker.getNumber());

                } else if (words[0].equals("where") && words.length == 2) {
                    Locker locker = room.where(words[1]);
                    System.out.println(words[1] + ": locker " + locker.getNumber());

                } else if (words[0].equals("status")) {
                    System.out.print(room.getStatus());

                } else if (words[0].equals("report")) {
                    System.out.print(room.getReport());

                } else if (words[0].equals("exit")) {
                    break;                          // выход из программы

                } else {
                    System.out.println("Error: wrong command " + line);   // неизвестная или неполная команда
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                // любая ошибка из классов печатается, а программа продолжает работать
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Превращает текст в число. На "abc" не падает, а выдаёт понятную ошибку
    private static int toNumber(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(text + " is not a number");
        }
    }
}
