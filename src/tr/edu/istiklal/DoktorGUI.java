package tr.edu.istiklal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class DoktorGUI extends JFrame {
    private JPanel wrapper;
    private Doktor doktor;
    private JTable table_whour;
    private DefaultTableModel model_whour;
    private Object[] col_whour;
    private Object[] row_whour;
    private JTextField fld_date;
    private JButton btn_addWhour, btn_delWhour;
    private Whour whour = new Whour();

    public DoktorGUI(Kullanici user) {
        this.doktor = new Doktor(user.getId(), user.getTcno(), user.getSifre(), user.getAdSoyad(), user.getTip());
        Helper.setLayout();
        setTitle("Doktor Paneli");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lbl_welcome = new JLabel("Hoşgeldiniz, Dr. " + doktor.getAdSoyad());
        lbl_welcome.setBounds(20, 20, 300, 25);
        lbl_welcome.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lbl_welcome);

        model_whour = new DefaultTableModel();
        col_whour = new Object[]{"ID", "Tarih/Saat"};
        model_whour.setColumnIdentifiers(col_whour);
        row_whour = new Object[2];
        table_whour = new JTable(model_whour);
        JScrollPane scrl_whour = new JScrollPane(table_whour);
        scrl_whour.setBounds(20, 60, 300, 350);
        add(scrl_whour);

        JLabel lbl_date = new JLabel("Tarih (Y-M-D H:M:S):");
        lbl_date.setBounds(340, 60, 150, 20);
        add(lbl_date);

        fld_date = new JTextField();
        fld_date.setBounds(340, 85, 200, 25);
        add(fld_date);

        btn_addWhour = new JButton("Ekle");
        btn_addWhour.setBounds(340, 120, 100, 30);
        add(btn_addWhour);

        btn_delWhour = new JButton("Sil");
        btn_delWhour.setBounds(340, 160, 100, 30);
        add(btn_delWhour);

        updateWhourModel();

        btn_addWhour.addActionListener(e -> {
            String date = fld_date.getText();
            if (date.length() == 0) {
                Helper.showMsg("fill");
            } else {
                try {
                    if (doktor.addWhour(doktor.getId(), doktor.getAdSoyad(), date)) {
                        Helper.showMsg("success");
                        updateWhourModel();
                        fld_date.setText("");
                    } else {
                        Helper.showMsg("Bu tarih zaten ekli veya bir hata oluştu!");
                    }
                } catch (SQLException ex) { ex.printStackTrace(); }
            }
        });

        btn_delWhour.addActionListener(e -> {
            int selRow = table_whour.getSelectedRow();
            if (selRow != -1) {
                int selId = (int) table_whour.getValueAt(selRow, 0);
                try {
                    if (doktor.deleteWhour(selId)) {
                        Helper.showMsg("success");
                        updateWhourModel();
                    }
                } catch (SQLException ex) { ex.printStackTrace(); }
            } else {
                Helper.showMsg("Lütfen bir satır seçin.");
            }
        });

        setLocationRelativeTo(null);
    }

    public void updateWhourModel() {
        model_whour.setRowCount(0);
        try {
            for (Whour w : whour.getWhourList(doktor.getId())) {
                row_whour[0] = w.getId();
                row_whour[1] = w.getWdate();
                model_whour.addRow(row_whour);
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}