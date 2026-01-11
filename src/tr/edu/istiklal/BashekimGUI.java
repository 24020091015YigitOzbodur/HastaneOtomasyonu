package tr.edu.istiklal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class BashekimGUI extends JFrame {
    private JTabbedPane tab_bashekim;
    private JPanel pnl_doktor, pnl_klinik;
    private JTable table_doktor, table_klinik;
    private DefaultTableModel model_doktor, model_klinik;
    private Object[] col_doktor, row_doktor, col_klinik, row_klinik;
    private JTextField fld_dName, fld_dTC, fld_dPass, fld_klinikName;
    private JButton btn_addDoktor, btn_delDoktor, btn_addKlinik, btn_delKlinik;
    private Bashekim bashekim;
    private Klinik klinik = new Klinik();

    public BashekimGUI(Kullanici user) {
        this.bashekim = new Bashekim(user.getId(), user.getTcno(), user.getSifre(), user.getAdSoyad(), user.getTip());
        Helper.setLayout();
        setTitle("Başhekim Paneli");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lbl_welcome = new JLabel("Hoşgeldiniz, Sayın " + bashekim.getAdSoyad());
        lbl_welcome.setBounds(20, 10, 400, 25);
        lbl_welcome.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lbl_welcome);

        tab_bashekim = new JTabbedPane();
        tab_bashekim.setBounds(20, 50, 700, 480);

        pnl_doktor = new JPanel();
        pnl_doktor.setLayout(null);

        model_doktor = new DefaultTableModel();
        col_doktor = new Object[]{"ID", "Ad Soyad", "TC No", "Şifre"};
        model_doktor.setColumnIdentifiers(col_doktor);
        row_doktor = new Object[4];
        table_doktor = new JTable(model_doktor);
        JScrollPane scrl_doktor = new JScrollPane(table_doktor);
        scrl_doktor.setBounds(10, 10, 450, 400);
        pnl_doktor.add(scrl_doktor);

        fld_dName = new JTextField(); fld_dName.setBounds(470, 30, 200, 25); pnl_doktor.add(fld_dName);
        fld_dTC = new JTextField(); fld_dTC.setBounds(470, 80, 200, 25); pnl_doktor.add(fld_dTC);
        fld_dPass = new JTextField(); fld_dPass.setBounds(470, 130, 200, 25); pnl_doktor.add(fld_dPass);

        btn_addDoktor = new JButton("Doktor Ekle"); btn_addDoktor.setBounds(470, 170, 200, 30); pnl_doktor.add(btn_addDoktor);
        btn_delDoktor = new JButton("Doktor Sil"); btn_delDoktor.setBounds(470, 210, 200, 30); pnl_doktor.add(btn_delDoktor);

        pnl_klinik = new JPanel();
        pnl_klinik.setLayout(null);

        model_klinik = new DefaultTableModel();
        col_klinik = new Object[]{"ID", "Poliklinik Adı"};
        model_klinik.setColumnIdentifiers(col_klinik);
        row_klinik = new Object[2];
        table_klinik = new JTable(model_klinik);
        JScrollPane scrl_klinik = new JScrollPane(table_klinik);
        scrl_klinik.setBounds(10, 10, 450, 400);
        pnl_klinik.add(scrl_klinik);

        fld_klinikName = new JTextField(); fld_klinikName.setBounds(470, 30, 200, 25); pnl_klinik.add(fld_klinikName);
        btn_addKlinik = new JButton("Klinik Ekle"); btn_addKlinik.setBounds(470, 70, 200, 30); pnl_klinik.add(btn_addKlinik);
        btn_delKlinik = new JButton("Klinik Sil"); btn_delKlinik.setBounds(470, 110, 200, 30); pnl_klinik.add(btn_delKlinik);

        tab_bashekim.addTab("Doktor Yönetimi", pnl_doktor);
        tab_bashekim.addTab("Poliklinik Yönetimi", pnl_klinik);
        add(tab_bashekim);

        updateDoktorModel();
        updateKlinikModel();

        btn_addDoktor.addActionListener(e -> {
            try {
                if (bashekim.addDoktor(fld_dTC.getText(), fld_dPass.getText(), fld_dName.getText())) {
                    Helper.showMsg("success");
                    updateDoktorModel();
                }
            } catch (SQLException ex) { ex.printStackTrace(); }
        });

        // Buton Dinleyicileri (Klinik)
        btn_addKlinik.addActionListener(e -> {
            if (fld_klinikName.getText().length() == 0) { Helper.showMsg("fill"); }
            else {
                try {
                    if (klinik.addKlinik(fld_klinikName.getText())) {
                        Helper.showMsg("success");
                        updateKlinikModel();
                        fld_klinikName.setText("");
                    }
                } catch (SQLException ex) { ex.printStackTrace(); }
            }
        });

        btn_delKlinik.addActionListener(e -> {
            if (table_klinik.getSelectedRow() != -1) {
                int selId = (int) table_klinik.getValueAt(table_klinik.getSelectedRow(), 0);
                try {
                    if (klinik.deleteKlinik(selId)) {
                        Helper.showMsg("success");
                        updateKlinikModel();
                    }
                } catch (SQLException ex) { ex.printStackTrace(); }
            }
        });

        setLocationRelativeTo(null);
    }

    public void updateDoktorModel() {
        model_doktor.setRowCount(0);
        try {
            for (Kullanici k : bashekim.getDoktorList()) {
                row_doktor[0] = k.getId(); row_doktor[1] = k.getAdSoyad();
                row_doktor[2] = k.getTcno(); row_doktor[3] = k.getSifre();
                model_doktor.addRow(row_doktor);
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void updateKlinikModel() {
        model_klinik.setRowCount(0);
        try {
            for (Klinik k : klinik.getList()) {
                row_klinik[0] = k.getId(); row_klinik[1] = k.getName();
                model_klinik.addRow(row_klinik);
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}