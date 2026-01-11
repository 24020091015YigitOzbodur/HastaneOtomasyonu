package tr.edu.istiklal;

import java.sql.*;
import java.util.ArrayList;

public class Bashekim extends Kullanici {
    Statement st = null;
    ResultSet rs = null;
    Connection con = null;
    PreparedStatement preparedStatement = null;
    VeritabaniBaglantisi conn = new VeritabaniBaglantisi();

    public Bashekim(int id, String tcno, String sifre, String adSoyad, String tip) {
        super(id, tcno, sifre, adSoyad, tip);
    }

    public Bashekim() {}

    public ArrayList<Kullanici> getDoktorList() throws SQLException {
        ArrayList<Kullanici> list = new ArrayList<>();
        con = conn.connDb();
        st = con.createStatement();
        rs = st.executeQuery("SELECT * FROM user WHERE type = 'doktor'");
        while (rs.next()) {
            list.add(new Kullanici(rs.getInt("id"), rs.getString("tcno"), rs.getString("password"), rs.getString("name"), rs.getString("type")));
        }
        return list;
    }

    public boolean addDoktor(String tcno, String password, String name) throws SQLException {
        String query = "INSERT INTO user (tcno, password, name, type) VALUES (?,?,?,?)";
        con = conn.connDb();
        preparedStatement = con.prepareStatement(query);
        preparedStatement.setString(1, tcno);
        preparedStatement.setString(2, password);
        preparedStatement.setString(3, name);
        preparedStatement.setString(4, "doktor");
        return preparedStatement.executeUpdate() != 0;
    }

    public boolean deleteDoktor(int id) throws SQLException {
        String query = "DELETE FROM user WHERE id = ?";
        con = conn.connDb();
        preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1, id);
        return preparedStatement.executeUpdate() != 0;
    }
}