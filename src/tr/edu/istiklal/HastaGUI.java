package tr.edu.istiklal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class HastaGUI extends JFrame {
    private JTabbedPane tab_hasta;
    private JPanel pnl_appointment, pnl_my_app;
    private JTable table_klinik, table_whour, table_my_app;
    private DefaultTableModel model_klinik, model_whour, model_my_app;
    private Object[] col_klinik, row_klinik, col_whour, row_whour, col_my_app, row_my_app;
    private Hasta hasta;
    private Klinik klinik = new Klinik();
    private Whour whour = new Whour();
    private Appointment appointment = new Appointment();

    public HastaGUI(Kullanici user) {
        this.hasta = new Hasta(user.getId(), user.getTcno(), user.getSifre(), user.getAdSoyad(), user.getTip());
        Helper.setLayout();
        setTitle("Hasta Paneli");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lbl_welcome = new JLabel("Hoşgeldiniz, " + hasta.getAdSoyad());
        lbl_welcome.setBounds(20, 10, 400, 25);
        lbl_welcome.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lbl_welcome);

        tab_hasta = new JTabbedPane();
        tab_hasta.setBounds(20, 50, 700, 480);

        pnl_appointment = new JPanel();
        pnl_appointment.setLayout(null);

        model_klinik = new DefaultTableModel();
        col_klinik = new Object[]{"ID", "Klinik Adı"};
        model_klinik.setColumnIdentifiers(col_klinik);
        row_klinik = new Object[2];
        table_klinik = new JTable(model_klinik);
        JScrollPane scrl_klinik = new JScrollPane(table_klinik);
        scrl_klinik.setBounds(10, 10, 300, 400);
        pnl_appointment.add(scrl_klinik);

        model_whour = new DefaultTableModel();
        col_whour = new Object[]{"ID", "Doktor", "Tarih"};
        model_whour.setColumnIdentifiers(col_whour);
        row_whour = new Object[3];
        table_whour = new JTable(model_whour);
        JScrollPane scrl_whour = new JScrollPane(table_whour);
        scrl_whour.setBounds(320, 10, 360, 350);
        pnl_appointment.add(scrl_whour);

        JButton btn_selKlinik = new JButton("Klinik Seç");
        btn_selKlinik.setBounds(320, 370, 150, 30);
        pnl_appointment.add(btn_selKlinik);

        JButton btn_addApp = new JButton("Randevu Al");
        btn_addApp.setBounds(530, 370, 150, 30);
        pnl_appointment.add(btn_addApp);

        pnl_my_app = new JPanel();
        pnl_my_app.setLayout(null);

        model_my_app = new DefaultTableModel();
        col_my_app = new Object[]{"ID", "Doktor", "Tarih"};
        model_my_app.setColumnIdentifiers(col_my_app);
        row_my_app = new Object[3];
        table_my_app = new JTable(model_my_app);
        JScrollPane scrl_my_app = new JScrollPane(table_my_app);
        scrl_my_app.setBounds(10, 10, 670, 400);
        pnl_my_app.add(scrl_my_app);

        tab_hasta.addTab("Randevu Al", pnl_appointment);
        tab_hasta.addTab("Randevularım", pnl_my_app);
        add(tab_hasta);

        updateKlinikModel();
        updateMyAppModel();

        btn_selKlinik.addActionListener(e -> {
            int selRow = table_klinik.getSelectedRow();
            if (selRow != -1) {
                model_whour.setRowCount(0);
                try {
                    VeritabaniBaglantisi conn = new VeritabaniBaglantisi();
                    java.sql.Connection con = conn.connDb();
                    java.sql.Statement st = con.createStatement();
                    java.sql.ResultSet rs = st.executeQuery("SELECT * FROM whour WHERE status = 'a'");
                    while (rs.next()) {
                        row_whour[0] = rs.getInt("id");
                        row_whour[1] = rs.getString("doctor_name");
                        row_whour[2] = rs.getString("wdate");
                        model_whour.addRow(row_whour);
                    }
                } catch (SQLException ex) { ex.printStackTrace(); }
            }
        });

        btn_addApp.addActionListener(e -> {
            int selRow = table_whour.getSelectedRow();
            if (selRow != -1) {
                int whourId = (int) table_whour.getValueAt(selRow, 0);
                String docName = (String) table_whour.getValueAt(selRow, 1);
                String date = (String) table_whour.getValueAt(selRow, 2);
                try {
                    VeritabaniBaglantisi conn = new VeritabaniBaglantisi();
                    java.sql.Connection con = conn.connDb();
                    java.sql.Statement st = con.createStatement();
                    java.sql.ResultSet rs = st.executeQuery("SELECT doctor_id FROM whour WHERE id = " + whourId);
                    int docId = 0;
                    if (rs.next()) docId = rs.getInt("doctor_id");

                    if (hasta.addAppointment(docId, hasta.getId(), docName, hasta.getAdSoyad(), date)) {
                        hasta.updateWhourStatus(docId, date);
                        Helper.showMsg("success");
                        updateMyAppModel();
                        model_whour.setRowCount(0);
                    }
                } catch (SQLException ex) { ex.printStackTrace(); }
            }
        });

        setLocationRelativeTo(null);
    }

    public void updateKlinikModel() {
        model_klinik.setRowCount(0);
        try {
            for (Klinik k : klinik.getList()) {
                row_klinik[0] = k.getId();
                row_klinik[1] = k.getName();
                model_klinik.addRow(row_klinik);
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void updateMyAppModel() {
        model_my_app.setRowCount(0);
        try {
            for (Appointment a : appointment.getPatientList(hasta.getId())) {
                row_my_app[0] = a.getId();
                row_my_app[1] = a.getDoctor_name();
                row_my_app[2] = a.getApp_date();
                model_my_app.addRow(row_my_app);
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}