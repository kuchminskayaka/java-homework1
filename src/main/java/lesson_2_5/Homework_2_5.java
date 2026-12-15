package lesson_2_5;

public class Homework_2_5 {

    // 1. Собственное исключение для неверного размера массива
    public static class MyArraySizeException extends Exception {
        public MyArraySizeException(String message) {
            super(message);
        }
    }

    // 2. Собственное исключение для неверных данных
    public static class MyArrayDataException extends Exception {
        public MyArrayDataException(int row, int col, String value) {
            super("Неверные данные в ячейке [" + row + "][" + col + "]: \"" + value + "\". Ожидалось число.");
        }
    }

    // 3. Основной метод, который принимает массив 4х4
    public static int sumArray(String[][] array) throws MyArraySizeException, MyArrayDataException {
        // Проверка размера массива (4 строки)
        if (array == null || array.length != 4) {
            throw new MyArraySizeException("Массив должен быть размером 4х4. Передан массив с количеством строк: "
                    + (array == null ? "null" : array.length));
        }

        // Проверка размера каждой строки (4 столбца)
        for (int i = 0; i < array.length; i++) {
            if (array[i] == null || array[i].length != 4) {
                throw new MyArraySizeException("Массив должен быть размером 4х4. Строка " + i
                        + " имеет длину: " + (array[i] == null ? "null" : array[i].length));
            }
        }

        // Суммирование элементов
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                try {
                    // Пытаемся преобразовать строку в число
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    // Если не получилось - бросаем наше исключение с координатами
                    throw new MyArrayDataException(i, j, array[i][j]);
                }
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        // --- ТЕСТ 1: Корректный массив 4х4 ---
        String[][] goodArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        // --- ТЕСТ 2: Массив с неверными данными (буква X вместо числа) ---
        String[][] badDataArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "X", "11", "12"},
                {"13", "14", "15", "16"}
        };

        // --- ТЕСТ 3: Массив неверного размера (3 строки вместо 4) ---
        String[][] badSizeArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"}
        };

        System.out.println("--- Проверка массивов ---");

        // Тестируем корректный массив
        try {
            int result = sumArray(goodArray);
            System.out.println("Сумма элементов корректного массива: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Тестируем массив с неверными данными
        try {
            sumArray(badDataArray);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Тестируем массив неверного размера
        try {
            sumArray(badSizeArray);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // --- Задание 2: Генерация и поимка ArrayIndexOutOfBoundsException ---
        System.out.println("\n--- Проверка ArrayIndexOutOfBoundsException ---");

        try {
            int[] smallArray = new int[3];
            // Намеренно обращаемся к 5-му элементу (индекс 4), которого нет
            int value = smallArray[4];
            System.out.println("Значение: " + value); // Эта строка не выполнится
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймано исключение: Выход за границы массива!");
            System.out.println("Детали: " + e.getMessage());
        }
    }
}