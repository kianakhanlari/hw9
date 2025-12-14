package org.example.repository;

import org.example.model.Contact;
import org.example.model.ContactDto;

import java.sql.SQLException;
import java.util.*;


public class InMemoryContactRepository implements ContactRepository {
    static Map<List<Integer>, String> map = new HashMap<>();

    public void saveContact(Contact contact) {
        String numbers = contact.getPhoneNumbers();
        String[] parts = numbers.split(",");

        List<Integer> phoneList = new ArrayList<>();
        for (String part : parts) {
            phoneList.add(Integer.parseInt(part.trim()));
        }
        if (!map.containsKey(contact.getPhoneNumbers())) {
            map.put(phoneList, contact.getName());
        }
        System.out.println(map);
    }


    public void updateNameByPhone(Contact contact)  {
        String phone = contact.getPhoneNumbers();
        Integer number = Integer.parseInt(phone);
        for (Map.Entry<List<Integer>, String> entry : map.entrySet()) {
            List<Integer> key = entry.getKey();
            if (key.contains(number)) {
                map.put(key, contact.getName());
            }
        }
        System.out.println(map);

    }

    @Override
    public Contact deleteContact(int number) {
        Iterator<List<Integer>> iterator = map.keySet().iterator();
        while (iterator.hasNext()) {
            List<Integer> key = iterator.next();
            if (key.contains(number)) {

                iterator.remove();
            }
        }
        System.out.println(map);
        return null;
    }


    @Override
    public void undoDelete(int number)  {

    }

    @Override
    public List<Contact> findAllContacts()  {
        List<Contact> contacts = new ArrayList<>();

        for (Map.Entry<List<Integer>, String> entry : map.entrySet()) {
            List<Integer> key = entry.getKey();

            Contact contact = new Contact();  // ← اینجا جدید ساخته شود
            contact.setName(entry.getValue());
            contact.setPhoneNumbers(key.toString());

            contacts.add(contact);
        }

        return contacts;
    }


    @Override
    public String findContactByName(String name)  {
        for (Map.Entry<List<Integer>, String> entry : map.entrySet()) {
            String s = entry.getValue();
            if (s != null && s.trim().equalsIgnoreCase(name.trim())) {

                List<Integer> key = entry.getKey();
                String s1=key.toString();

                return s1;
            }
        }
        return null;

    }

    @Override
    public String findNameByPhoneNumber(int num)  {
        for (Map.Entry<List<Integer>, String> entry : map.entrySet()) {
            List<Integer> numbersList = entry.getKey();

            if (numbersList.contains(num)) {
                return entry.getValue();
            }
        }
        return null;
    }
}

