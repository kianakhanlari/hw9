package org.example.repository;

import org.example.model.Contact;
import org.example.model.ContactDto;

import java.sql.SQLException;
import java.util.List;

public interface ContactRepository {
    void saveContact(Contact contact) ;

    void updateNameByPhone(Contact contact) ;

    Contact deleteContact(int number) ;

    void undoDelete(int number) ;

    List<Contact> findAllContacts() ;

    String findContactByName(String name) ;

    String findNameByPhoneNumber(int num);

}
