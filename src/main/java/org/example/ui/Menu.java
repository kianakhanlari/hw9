package org.example.ui;

import org.example.exception.DuplicateContactException;
import org.example.exception.RepositoryException;
import org.example.exception.ValidationException;
import org.example.model.ContactDto;
import org.example.repository.ContactRepository;
import org.example.repository.ContactRepositoryImpl;
import org.example.repository.InMemoryContactRepository;
import org.example.service.ContactService;
import org.example.service.ContactServiceImpl;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;
import java.util.List;
import java.util.Scanner;
public class Menu {

    private final ContactService contactService;

    public Menu(boolean useMemory, Connection connection) {
        ContactRepository repo =
                useMemory ? new InMemoryContactRepository()
                        : new ContactRepositoryImpl(connection);

        this.contactService = new ContactServiceImpl(repo);
    }


    public Menu(ContactService contactService) {
        this.contactService = contactService;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("\n--- مدیریت مخاطبان ---");
                System.out.println("1. افزودن مخاطب");
                System.out.println("2. ویرایش مخاطب");
                System.out.println("3. حذف مخاطب");
                System.out.println("4. بازیابی (Undo)");
                System.out.println("5. لیست مخاطب ها");
                System.out.println("6. جستجو شماره‌ها بر اساس نام");
                System.out.println("7. جستجو نام بر اساس شماره");
                System.out.println("0. خروج");
                System.out.print("گزینه را وارد کنید: ");

                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {

                    case 1 -> {
                        ContactDto dto = new ContactDto();
                        System.out.print("نام مخاطب: ");
                        dto.name = sc.nextLine();

                        System.out.print("شماره‌ها (با کاما): ");
                        dto.phoneNumbers = sc.nextLine();

                        contactService.addContact(dto);
                        System.out.println("✔ مخاطب اضافه شد");
                    }

                    case 2 -> {
                        ContactDto dto = new ContactDto();
                        System.out.print("شماره مخاطب: ");
                        dto.phoneNumbers = sc.nextLine();

                        System.out.print("نام جدید: ");
                        dto.name = sc.nextLine();

                        contactService.editContact(dto);
                        System.out.println("✔ مخاطب ویرایش شد");
                    }

                    case 3 -> {
                        System.out.print("شماره مخاطب: ");
                        int num = sc.nextInt();
                        sc.nextLine();

                        contactService.removeContact(num);
                        System.out.println("✔ مخاطب حذف شد");
                    }

                    case 4 -> {
                        System.out.print("شماره برای undo: ");
                        int num = sc.nextInt();
                        sc.nextLine();

                        contactService.undoDelete(num);
                        System.out.println("✔ بازیابی انجام شد");
                    }

                    case 5 -> {
                        List<ContactDto> contacts = contactService.showContacts();
                        if (contacts.isEmpty()) {
                            System.out.println("مخاطبی وجود ندارد");
                        } else {
                            contacts.forEach(c -> {
                                System.out.println("نام: " + c.name);
                                System.out.println("شماره‌ها: " + c.phoneNumbers);
                                System.out.println("---------");
                            });
                        }
                    }

                    case 6 -> {
                        System.out.print("نام مخاطب: ");
                        String name = sc.nextLine();
                        System.out.println("شماره‌ها: "
                                + contactService.searchContactByName(name));
                    }

                    case 7 -> {
                        System.out.print("شماره مخاطب: ");
                        int num = sc.nextInt();
                        sc.nextLine();
                        System.out.println("نام: "
                                + contactService.searchContactByPhoneNumber(num));
                    }

                    case 0 -> {
                        System.out.println("خروج...");
                        return;
                    }

                    default -> System.out.println("گزینه نامعتبر");
                }

            } catch (ValidationException e) {
                System.out.println(" خطای ورودی: " + e.getMessage());

            } catch (DuplicateContactException e) {
                System.out.println(" خطا: " + e.getMessage());

            } catch (RepositoryException e) {
                System.out.println(" خطای سیستمی، لطفاً بعداً تلاش کنید");

            } catch (InputMismatchException e) {
                System.out.println(" نوع ورودی اشتباه است");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println(" خطای غیرمنتظره");
            }
        }
    }
}
