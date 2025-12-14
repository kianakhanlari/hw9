package org.example.repository;

import org.example.exception.RepositoryException;
import org.example.model.Contact;
import org.example.model.ContactDto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ContactRepositoryImpl implements ContactRepository {
    private final Connection connection;

    public ContactRepositoryImpl(Connection connection) {
        this.connection = connection;
    }


    public void saveContact(Contact contact) {
        String sql = "INSERT INTO contacts (name, phonenumber) VALUES (?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, contact.getName());
            ps.setString(2, contact.getPhoneNumbers());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RepositoryException("خطا در ذخیره مخاطب", e);
        }
    }


    public void updateNameByPhone(Contact contact) {
        String sql = "UPDATE contacts SET name = ? WHERE phonenumber LIKE ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, contact.getName());
            ps.setString(2, "%" + contact.getPhoneNumbers() + "%");
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RepositoryException("خطا در ویرایش مخاطب", e);
        }
    }

    public Contact deleteContact(int number) {
        String selectSql = "SELECT * FROM contacts WHERE phonenumber LIKE ?";
        String deleteSql = "DELETE FROM contacts WHERE phonenumber LIKE ?";
        String undoSql   = "INSERT INTO undo (name, phonenumber) VALUES (?, ?)";

        try (
                PreparedStatement psSelect = connection.prepareStatement(selectSql);
                PreparedStatement psDelete = connection.prepareStatement(deleteSql);
                PreparedStatement psUndo   = connection.prepareStatement(undoSql)
        ) {
            psSelect.setString(1, "%" + number + "%");
            ResultSet rs = psSelect.executeQuery();

            if (!rs.next()) {
                return null;
            }

            Contact contact = new Contact();
            contact.setName(rs.getString("name"));
            contact.setPhoneNumbers(rs.getString("phonenumber"));

            psDelete.setString(1, "%" + number + "%");
            psDelete.executeUpdate();

            psUndo.setString(1, contact.getName());
            psUndo.setString(2, contact.getPhoneNumbers());
            psUndo.executeUpdate();

            return contact;

        } catch (SQLException e) {
            throw new RepositoryException("خطا در حذف مخاطب", e);
        }
    }




public void undoDelete(int number) {
    String selectSql = "SELECT * FROM undo WHERE phonenumber LIKE ?";
    String insertSql = "INSERT INTO contacts (name, phonenumber) VALUES (?, ?)";

    try (
            PreparedStatement psSelect = connection.prepareStatement(selectSql);
            PreparedStatement psInsert = connection.prepareStatement(insertSql)
    ) {
        psSelect.setString(1, "%" + number + "%");
        ResultSet rs = psSelect.executeQuery();

        if (!rs.next()) {
            throw new RepositoryException("رکوردی برای undo یافت نشد", null);
        }

        psInsert.setString(1, rs.getString("name"));
        psInsert.setString(2, rs.getString("phonenumber"));
        psInsert.executeUpdate();

    } catch (SQLException e) {
        throw new RepositoryException("خطا در undo حذف مخاطب", e);
    }
}


    public List<Contact> findAllContacts() {
        String sql = "SELECT * FROM contacts";
        List<Contact> contacts = new ArrayList<>();

        try (
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                Contact contact = new Contact();
                contact.setName(rs.getString("name"));
                contact.setPhoneNumbers(rs.getString("phonenumber"));
                contacts.add(contact);
            }
            return contacts;

        } catch (SQLException e) {
            throw new RepositoryException("خطا در دریافت لیست مخاطبین", e);
        }
    }

    public String findContactByName(String name) {
        String sql = "SELECT phonenumber FROM contacts WHERE name = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            return rs.next() ? rs.getString("phonenumber") : null;

        } catch (SQLException e) {
            throw new RepositoryException("خطا در جستجوی مخاطب", e);
        }
    }


    public String findNameByPhoneNumber(int num) {
        String sql = "SELECT name FROM contacts WHERE phonenumber LIKE ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + num + "%");
            ResultSet rs = ps.executeQuery();

            return rs.next() ? rs.getString("name") : null;

        } catch (SQLException e) {
            throw new RepositoryException("خطا در جستجوی نام مخاطب", e);
        }
    }

}
