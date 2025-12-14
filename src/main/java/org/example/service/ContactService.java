package org.example.service;

import org.example.model.ContactDto;

import java.sql.SQLException;
import java.util.List;

public interface ContactService {
    // اضافه کردن مخاطب
    void addContact(ContactDto contactDto) throws SQLException;

    //ویرایش مخاطب
    void editContact(ContactDto contactDto) throws SQLException;

    //حذف مخاطب
   void removeContact(int num) throws SQLException;
   //بازیابی مقداری که حذف شده
     void undoDelete( int number) throws SQLException;
   //نشون دادن لیست مخاطب ها
    List<ContactDto> showContacts() throws SQLException;
    //پیدا کردن شماره های مخاطب با اسمشون
    String searchContactByName(String name) throws SQLException;
    //پیدا کردن نام مخاطب براساس شمارش
     String searchContactByPhoneNumber(int number) throws SQLException;
}
