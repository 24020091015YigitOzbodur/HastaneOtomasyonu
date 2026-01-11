package tr.edu.istiklal;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class GirisGUI extends JFrame {
    private JTextField fld_tc;
    private JPasswordField fld_sifre;
    private JButton btn_giris, btn_kayit;
    private VeritabaniBaglantisi conn = new VeritabaniBaglantisi();

    public GirisGUI() {
        Helper.setLayout();
        setTitle("Hastane Otomasyon Sistemi");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        JLabel lbl_baslik = new JLabel("Hastane Otomasyon Sistemi");
        lbl_baslik.setFont(new Font("Tahoma", Font.BOLD, 16));
        lbl_baslik.setBounds(80, 20, 250, 30);
        add(lbl_baslik);

        JLabel lbl_tc = new JLabel("T.C. No:");
        lbl_tc.setBounds(50, 80, 100, 30);
        add(lbl_tc);

        fld_tc = new JTextField();
        fld_tc.setBounds(150, 80, 150, 30);
        add(fld_tc);

        JLabel lbl_sifre = new JLabel("Şifre:");
        lbl_sifre.setBounds(50, 120, 100, 30);
        add(lbl_sifre);

        fld_sifre = new JPasswordField();
        fld_sifre.setBounds(150, 120, 150, 30);
        add(fld_sifre);

        btn_giris = new JButton("Giriş Yap");
        btn_giris.setBounds(50, 180, 140, 40);
        add(btn_giris);

        btn_kayit = new JButton("Kayıt Ol");
        btn_kayit.setBounds(200, 180, 140, 40);
        add(btn_kayit);

        btn_giris.addActionListener(e -> {
            if (fld_tc.getText().length() == 0 || fld_sifre.getPassword().length == 0) {
                Helper.showMsg("fill");
            } else {
                try {
                    Connection c = conn.connDb();
                    Statement st = c.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM user");
                    boolean loginSuccess = false;
                    while (rs.next()) {
                        if (fld_tc.getText().equals(rs.getString("tcno")) && new String(fld_sifre.getPassword()).equals(rs.getString("password"))) {
                            Kullanici user = new Kullanici(rs.getInt("id"), rs.getString("tcno"), rs.getString("password"), rs.getString("name"), rs.getString("type"));
                            if (user.getTip().equals("bashekim")) {
                                new BashekimGUI(user).setVisible(true);
                            } else if (user.getTip().equals("doktor")) {
                                new DoktorGUI(user).setVisible(true);
                            } else if (user.getTip().equals("hasta")) {
                                new HastaGUI(user).setVisible(true);
                            }
                            loginSuccess = true;
                            dispose();
                            break;
                        }
                    }
                    if (!loginSuccess) Helper.showMsg("Hatalı T.C. veya şifre!");
                } catch (SQLException ex) { ex.printStackTrace(); }
            }
        });

        btn_kayit.addActionListener(e -> new KayitGUI().setVisible(true));

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new GirisGUI();
    }
}