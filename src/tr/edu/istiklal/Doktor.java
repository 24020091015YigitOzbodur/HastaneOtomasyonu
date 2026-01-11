package tr.edu.istiklal;

import java.sql.*;
import java.util.ArrayList;

public class Doktor extends Kullanici {
    private VeritabaniBaglantisi conn = new VeritabaniBaglantisi();
    private PreparedStatement preparedStatement = null;

    public Doktor() {}

    public Doktor(int id, String tcno, String sifre, String adSoyad, String tip) {
        super(id, tcno, sifre, adSoyad, tip);
    }

    public boolean addWhour(int doctor_id, String doctor_name, String wdate) throws SQLException {
        int count = 0;
        Connection con = conn.connDb();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM whour WHERE doctor_id = " + doctor_id + " AND wdate = '" + wdate + "'");
        while (rs.next()) { count++; }

        if (count == 0) {
            String query = "INSERT INTO whour (doctor_id, doctor_name, wdate) VALUES (?,?,?)";
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setInt(1, doctor_id);
            preparedStatement.setString(2, doctor_name);
            preparedStatement.setString(3, wdate);
            return preparedStatement.executeUpdate() != 0;
        }
        return false;
    }

    public boolean deleteWhour(int id) throws SQLException {
        String query = "DELETE FROM whour WHERE id = ?";
        Connection con = conn.connDb();
        preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1, id);
        return preparedStatement.executeUpdate() != 0;
    }
}