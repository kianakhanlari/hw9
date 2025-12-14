package org.example;

import org.example.ui.Menu;
import org.example.util.ApplicationContext;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        ApplicationContext context = ApplicationContext.getInstance();

        Menu menue = new Menu(
                context.getContactService()

        );

        menue.start();

    }
}