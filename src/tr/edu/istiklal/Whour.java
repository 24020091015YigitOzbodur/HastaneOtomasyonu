package tr.edu.istiklal;

import java.sql.*;
import java.util.ArrayList;

public class Whour {
    private int id, doctor_id;
    private String doctor_name, wdate, status;

    private VeritabaniBaglantisi conn = new VeritabaniBaglantisi();
    private Statement st = null;
    private ResultSet rs = null;
    private PreparedStatement preparedStatement = null;

    public Whour() {}

    public Whour(int id, int doctor_id, String doctor_name, String wdate, String status) {
        this.id = id;
        this.doctor_id = doctor_id;
        this.doctor_name = doctor_name;
        this.wdate = wdate;
        this.status = status;
    }

    public ArrayList<Whour> getWhourList(int doctor_id) throws SQLException {
        ArrayList<Whour> list = new ArrayList<>();
        Connection con = conn.connDb();
        st = con.createStatement();
        rs = st.executeQuery("SELECT * FROM whour WHERE doctor_id = " + doctor_id);
        while (rs.next()) {
            list.add(new Whour(rs.getInt("id"), rs.getInt("doctor_id"), rs.getString("doctor_name"), rs.getString("wdate"), rs.getString("status")));
        }
        return list;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getDoctor_id() { return doctor_id; }
    public void setDoctor_id(int doctor_id) { this.doctor_id = doctor_id; }
    public String getDoctor_name() { return doctor_name; }
    public void setDoctor_name(String doctor_name) { this.doctor_name = doctor_name; }
    public String getWdate() { return wdate; }
    public void setWdate(String wdate) { this.wdate = wdate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}