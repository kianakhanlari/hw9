package org.example.service;

import org.example.exception.ValidationException;
import org.example.model.Contact;
import org.example.model.ContactDto;
import org.example.repository.ContactRepository;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;

    public ContactServiceImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }


    public void addContact(ContactDto contactDto) {
        Contact contact = new Contact();
        contact.setName(contactDto.name);
        contact.setPhoneNumbers(contactDto.phoneNumbers);

        if (contact.getName() == null || contact.getName().trim().isEmpty()) {
            throw new ValidationException("نام مخاطب نمی‌تواند خالی باشد");
        }
        if (contact.getPhoneNumbers() == null || contact.getPhoneNumbers().trim().isEmpty()) {
            throw new ValidationException("حداقل یک شماره الزامی است");
        }

        contactRepository.saveContact(contact);
    }


    public void editContact(ContactDto contactDto) {
        Contact contact = new Contact();
        contact.setName(contactDto.name);
        contact.setPhoneNumbers(contactDto.phoneNumbers);

        if (contact.getName() == null || contact.getName().trim().isEmpty()) {
            throw new ValidationException("نام مخاطب نمی‌تواند خالی باشد");
        }

        contactRepository.updateNameByPhone(contact); }


    public void removeContact(int num) {
        if (num <= 0) {
            throw new ValidationException("شماره تماس نامعتبر است");
        }
        contactRepository.deleteContact(num);
    }


    public void undoDelete(int number) {
        if (number <= 0) {
            throw new ValidationException("شماره تماس نامعتبر است");
        }
        contactRepository.undoDelete(number);
    }


    public List<ContactDto> showContacts() {
        List<ContactDto> contactDtos = new ArrayList<>();
        List<Contact> contacts = contactRepository.findAllContacts();
        for (Contact c : contacts) {
            ContactDto dto = new ContactDto();
            dto.name = c.getName();
            dto.phoneNumbers = c.getPhoneNumbers();
            contactDtos.add(dto);
        }
        return contactDtos;
    }


    public String searchContactByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("نام وارد نشده است");
        }
        return contactRepository.findContactByName(name);
    }


    public String searchContactByPhoneNumber(int number) {
        if (number <= 0) {
            throw new ValidationException("شماره وارد نشده یا نامعتبر است");
        }
        return contactRepository.findNameByPhoneNumber(number);
    }
}
