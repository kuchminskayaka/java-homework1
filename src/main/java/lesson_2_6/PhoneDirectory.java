package lesson_2_6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneDirectory {
    private Map<String, List<String>> directory = new HashMap<>();

    public void add(String surname, String phoneNumber) {
        directory.putIfAbsent(surname, new ArrayList<>());
        directory.get(surname).add(phoneNumber);
    }

    public List<String> get(String surname) {
        return directory.getOrDefault(surname, new ArrayList<>());
    }

    public static void main(String[] args) {
        PhoneDirectory phoneDirectory = new PhoneDirectory();

        phoneDirectory.add("Иванов", "+7-900-111-22-33");
        phoneDirectory.add("Петров", "+7-900-444-55-66");
        phoneDirectory.add("Иванов", "+7-900-777-88-99");
        phoneDirectory.add("Сидоров", "+7-900-000-11-22");

        System.out.println("--- Телефоны Иванова ---");
        List<String> ivanovPhones = phoneDirectory.get("Иванов");
        if (ivanovPhones.isEmpty()) {
            System.out.println("Не найдено.");
        } else {
            ivanovPhones.forEach(System.out::println);
        }

        System.out.println("\n--- Телефоны Смирнова ---");
        List<String> smirnovPhones = phoneDirectory.get("Смирнов");
        if (smirnovPhones.isEmpty()) {
            System.out.println("Не найдено.");
        }
    }
}