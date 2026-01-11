package tr.edu.istiklal;

import java.sql.*;
import java.util.ArrayList;

public class Appointment {
    private int id, doctor_id, patient_id;
    private String doctor_name, patient_name, app_date;

    private VeritabaniBaglantisi conn = new VeritabaniBaglantisi();

    public Appointment() {}

    public Appointment(int id, int doctor_id, int patient_id, String doctor_name, String patient_name, String app_date) {
        this.id = id;
        this.doctor_id = doctor_id;
        this.patient_id = patient_id;
        this.doctor_name = doctor_name;
        this.patient_name = patient_name;
        this.app_date = app_date;
    }

    public ArrayList<Appointment> getPatientList(int patient_id) throws SQLException {
        ArrayList<Appointment> list = new ArrayList<>();
        Connection con = conn.connDb();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM appointment WHERE patient_id = " + patient_id);
        while (rs.next()) {
            list.add(new Appointment(rs.getInt("id"), rs.getInt("doctor_id"), rs.getInt("patient_id"), rs.getString("doctor_name"), rs.getString("patient_name"), rs.getString("app_date")));
        }
        return list;
    }

    public int getId() { return id; }
    public int getDoctor_id() { return doctor_id; }
    public int getPatient_id() { return patient_id; }
    public String getDoctor_name() { return doctor_name; }
    public String getPatient_name() { return patient_name; }
    public String getApp_date() { return app_date; }
}