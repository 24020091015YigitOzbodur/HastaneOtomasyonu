package tr.edu.istiklal;

import java.sql.*;
import java.util.ArrayList;

public class Klinik {
    private int id;
    private String name;

    private VeritabaniBaglantisi conn = new VeritabaniBaglantisi();
    private Statement st = null;
    private ResultSet rs = null;
    private PreparedStatement preparedStatement = null;

    public Klinik() {}

    public Klinik(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public ArrayList<Klinik> getList() throws SQLException {
        ArrayList<Klinik> list = new ArrayList<>();
        Connection con = conn.connDb();
        st = con.createStatement();
        rs = st.executeQuery("SELECT * FROM klinik");
        while (rs.next()) {
            list.add(new Klinik(rs.getInt("id"), rs.getString("name")));
        }
        return list;
    }

    public boolean addKlinik(String name) throws SQLException {
        String query = "INSERT INTO klinik (name) VALUES (?)";
        Connection con = conn.connDb();
        preparedStatement = con.prepareStatement(query);
        preparedStatement.setString(1, name);
        return preparedStatement.executeUpdate() != 0;
    }

    public boolean deleteKlinik(int id) throws SQLException {
        String query = "DELETE FROM klinik WHERE id = ?";
        Connection con = conn.connDb();
        preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1, id);
        return preparedStatement.executeUpdate() != 0;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}