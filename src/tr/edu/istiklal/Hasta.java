package tr.edu.istiklal;

import java.sql.*;

public class Hasta extends Kullanici {
    private VeritabaniBaglantisi conn = new VeritabaniBaglantisi();
    private PreparedStatement preparedStatement = null;
    private ResultSet rs = null;

    public Hasta() {}

    public Hasta(int id, String tcno, String sifre, String adSoyad, String tip) {
        super(id, tcno, sifre, adSoyad, tip);
    }

    public boolean register(String tcno, String password, String name) throws SQLException {
        String query = "INSERT INTO user (tcno, password, name, type) VALUES (?,?,?,?)";
        Connection con = conn.connDb();
        preparedStatement = con.prepareStatement(query);
        preparedStatement.setString(1, tcno);
        preparedStatement.setString(2, password);
        preparedStatement.setString(3, name);
        preparedStatement.setString(4, "hasta");
        return preparedStatement.executeUpdate() != 0;
    }

    public boolean addAppointment(int doctor_id, int patient_id, String doctor_name, String patient_name, String app_date) throws SQLException {
        String query = "INSERT INTO appointment (doctor_id, doctor_name, patient_id, patient_name, app_date) VALUES (?,?,?,?,?)";
        Connection con = conn.connDb();
        preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1, doctor_id);
        preparedStatement.setString(2, doctor_name);
        preparedStatement.setInt(3, patient_id);
        preparedStatement.setString(4, patient_name);
        preparedStatement.setString(5, app_date);
        return preparedStatement.executeUpdate() != 0;
    }

    public boolean updateWhourStatus(int doctor_id, String wdate) throws SQLException {
        String query = "UPDATE whour SET status = 'p' WHERE doctor_id = ? AND wdate = ?";
        Connection con = conn.connDb();
        preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1, doctor_id);
        preparedStatement.setString(2, wdate);
        return preparedStatement.executeUpdate() != 0;
    }
}