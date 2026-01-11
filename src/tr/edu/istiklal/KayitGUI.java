package tr.edu.istiklal;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class KayitGUI extends JFrame {
    private JTextField fld_name, fld_tc;
    private JPasswordField fld_pass;
    private JButton btn_register, btn_back;
    private Hasta hasta = new Hasta();

    public KayitGUI() {
        Helper.setLayout();
        setTitle("Hasta Kayıt");
        setSize(300, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        JLabel lbl_name = new JLabel("Ad Soyad:");
        lbl_name.setBounds(50, 20, 100, 20);
        add(lbl_name);

        fld_name = new JTextField();
        fld_name.setBounds(50, 45, 180, 25);
        add(fld_name);

        JLabel lbl_tc = new JLabel("T.C. No:");
        lbl_tc.setBounds(50, 80, 100, 20);
        add(lbl_tc);

        fld_tc = new JTextField();
        fld_tc.setBounds(50, 105, 180, 25);
        add(fld_tc);

        JLabel lbl_pass = new JLabel("Şifre:");
        lbl_pass.setBounds(50, 140, 100, 20);
        add(lbl_pass);

        fld_pass = new JPasswordField();
        fld_pass.setBounds(50, 165, 180, 25);
        add(fld_pass);

        btn_register = new JButton("Kayıt Ol");
        btn_register.setBounds(50, 210, 180, 30);
        add(btn_register);

        btn_back = new JButton("Geri Dön");
        btn_back.setBounds(50, 250, 180, 30);
        add(btn_back);

        btn_register.addActionListener(e -> {
            if (fld_tc.getText().length() == 0 || fld_pass.getPassword().length == 0 || fld_name.getText().length() == 0) {
                Helper.showMsg("fill");
            } else {
                try {
                    if (hasta.register(fld_tc.getText(), new String(fld_pass.getPassword()), fld_name.getText())) {
                        Helper.showMsg("success");
                        dispose();
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });

        btn_back.addActionListener(e -> dispose());

        setLocationRelativeTo(null);
    }
}