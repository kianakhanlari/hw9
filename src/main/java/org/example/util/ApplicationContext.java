package org.example.util;

import org.example.repository.ContactRepository;
import org.example.repository.ContactRepositoryImpl;
import org.example.service.ContactService;
import org.example.service.ContactServiceImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ApplicationContext {
    private static ApplicationContext CTX;

    private Connection connection;
    private  ContactService contactService;
    private ContactRepository contactRepository;



    private ApplicationContext() {}
    public static ApplicationContext getInstance() {
        if (CTX == null) {
            CTX = new ApplicationContext();
        }
        return CTX;
    }

    public Connection getConnection() throws SQLException {
        if (connection == null) {
            connection = DriverManager.getConnection(
                    ApplicationProperty.DATABASE_URL,
                    ApplicationProperty.DATABASE_USERNAME,
                    ApplicationProperty.DATABASE_PASSWORD
            );
        }
        return connection;
    }
    public ContactRepository getContactRepository() throws SQLException {
        if(contactRepository==null)
            contactRepository=new ContactRepositoryImpl(getConnection());
        return contactRepository;
    }


    public ContactService getContactService() throws SQLException {
        if (contactService == null)
            contactService = new ContactServiceImpl(getContactRepository());
        return  contactService ;
    }
}
