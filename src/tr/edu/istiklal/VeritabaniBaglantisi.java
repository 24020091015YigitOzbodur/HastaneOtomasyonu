package tr.edu.istiklal;

import java.sql.*;

public class VeritabaniBaglantisi {
    Connection c = null;

    public VeritabaniBaglantisi() {}

    public Connection connDb() {
        try {
            this.c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hastane", "root", "");
            return c;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return c;
    }

}