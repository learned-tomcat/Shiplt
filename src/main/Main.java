package main;

import models.*;
import boxes.ParcelBox;
import tracking.Trackable;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableParcels = new ArrayList<>();

    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(50);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(50);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(50);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> addParcel();
                case 2 -> sendParcels();
                case 3 -> calculateCosts();
                case 4 -> reportTracking();
                case 5 -> showBoxes();
                case 0 -> running = false;
                default -> System.out.println("Неизвестная команда!");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\nВыберите действие:");
        System.out.println("1: Добавить посылку");
        System.out.println("2: Отправить все посылки");
        System.out.println("3: Посчитать стоимость доставки");
        System.out.println("4: Показать трекинг");
        System.out.println("5: Показать содержимое коробок");
        System.out.println("0: Завершить");
    }

    private static void addParcel() {
        System.out.println("Выберите тип посылки (1 - стандартная, 2 - хрупкая, 3 - скоропортящаяся):");
        int type = Integer.parseInt(scanner.nextLine());
        System.out.print("Описание: ");
        String description = scanner.nextLine();
        System.out.print("Вес: ");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.print("Адрес доставки: ");
        String address = scanner.nextLine();
        System.out.print("День отправки: ");
        int sendDay = Integer.parseInt(scanner.nextLine());

        switch (type) {
            case 1 -> {
                StandardParcel parcel = new StandardParcel(description, weight, address, sendDay);
                allParcels.add(parcel);
                standardBox.addParcel(parcel);
            }
            case 2 -> {
                FragileParcel parcel = new FragileParcel(description, weight, address, sendDay);
                allParcels.add(parcel);
                fragileBox.addParcel(parcel);
                trackableParcels.add(parcel);
            }
            case 3 -> {
                System.out.print("Срок хранения в днях: ");
                int ttl = Integer.parseInt(scanner.nextLine());
                PerishableParcel parcel = new PerishableParcel(description, weight, address, sendDay, ttl);
                allParcels.add(parcel);
                perishableBox.addParcel(parcel);
            }
            default -> System.out.println("Неверный тип посылки");
        }
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        int total = 0;
        for (Parcel parcel : allParcels) {
            total += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки: " + total);
    }

    private static void reportTracking() {
        System.out.print("Введите новое местоположение для всех отслеживаемых посылок: ");
        String location = scanner.nextLine();
        for (Trackable parcel : trackableParcels) {
            parcel.reportStatus(location);
        }
    }

    private static void showBoxes() {
        System.out.println("\nСодержимое коробки стандартных посылок:");
        for (StandardParcel p : standardBox.getAllParcels()) System.out.println("- " + p.getDescription());

        System.out.println("\nСодержимое коробки хрупких посылок:");
        for (FragileParcel p : fragileBox.getAllParcels()) System.out.println("- " + p.getDescription());

        System.out.println("\nСодержимое коробки скоропортящихся посылок:");
        for (PerishableParcel p : perishableBox.getAllParcels()) System.out.println("- " + p.getDescription());
    }
}

