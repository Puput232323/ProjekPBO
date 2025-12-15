/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pboclinipaw;

/**
 *
 * @author HP
 */



import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class AplikasiKlinik extends JFrame {

    private JTextField tfNamaHewan, tfUsia, tfNamaPemilik, tfNoHp;
    private JComboBox<String> cbJenis, cbTingkat;
    private JTextArea taKeluhan, taHasil;
    private JButton btnHitung, btnSimpan, btnReset, btnHapus;
    private JTable table;
    private DefaultTableModel tableModel;

    public AplikasiKlinik() {
        super("PawsCare - Sistem Klinik Hewan (Java Swing)");
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        // ================= PANEL INPUT =================
        JPanel panelInput = new JPanel(new GridBagLayout());
        panelInput.setBackground(new Color(187, 222, 251));
        javax.swing.border.TitledBorder borderInput =
                BorderFactory.createTitledBorder("KLINIK PAW");
        borderInput.setTitleJustification(javax.swing.border.TitledBorder.CENTER);
        borderInput.setTitleFont(new Font("Arial", Font.BOLD, 16));
        borderInput.setTitleColor(new Color(13, 71, 161));
        panelInput.setBorder(borderInput);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.anchor = GridBagConstraints.WEST;

        int y = 0;

        c.gridx = 0; c.gridy = y;
        panelInput.add(new JLabel("Nama Hewan:"), c);
        tfNamaHewan = new JTextField(18);
        c.gridx = 1;
        panelInput.add(tfNamaHewan, c);

        y++;
        c.gridx = 0; c.gridy = y;
        panelInput.add(new JLabel("Jenis Hewan:"), c);
        cbJenis = new JComboBox<>(new String[]{"Kucing","Anjing","Burung","Ikan","Kelinci"});
        c.gridx = 1;
        panelInput.add(cbJenis, c);

        y++;
        c.gridx = 0; c.gridy = y;
        panelInput.add(new JLabel("Usia (tahun):"), c);
        tfUsia = new JTextField(5);
        c.gridx = 1;
        panelInput.add(tfUsia, c);

        y++;
        c.gridx = 0; c.gridy = y;
        panelInput.add(new JLabel("Tingkat Penyakit:"), c);
        cbTingkat = new JComboBox<>(new String[]{"Ringan","Sedang","Parah"});
        c.gridx = 1;
        panelInput.add(cbTingkat, c);

        y++;
        c.gridx = 0; c.gridy = y;
        panelInput.add(new JLabel("Keluhan:"), c);
        taKeluhan = new JTextArea(3, 18);
        taKeluhan.setLineWrap(true);
        JScrollPane spKeluhan = new JScrollPane(taKeluhan);
        c.gridx = 1;
        panelInput.add(spKeluhan, c);

        y++;
        c.gridx = 0; c.gridy = y;
        panelInput.add(new JLabel("Nama Pemilik:"), c);
        tfNamaPemilik = new JTextField(18);
        c.gridx = 1;
        panelInput.add(tfNamaPemilik, c);

        y++;
        c.gridx = 0; c.gridy = y;
        panelInput.add(new JLabel("Nomor HP:"), c);
        tfNoHp = new JTextField(12);
        c.gridx = 1;
        panelInput.add(tfNoHp, c);

        y++;
        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnHitung = new JButton("Hitung Biaya");
        btnSimpan = new JButton("Simpan");
        btnReset = new JButton("Reset");
        panelBtn.add(btnHitung);
        panelBtn.add(btnSimpan);
        panelBtn.add(btnReset);
        c.gridx = 1; c.gridy = y;
        panelInput.add(panelBtn, c);
        
        Color btnColor = new Color(100, 181, 246);

        btnHitung.setBackground(btnColor);
        btnSimpan.setBackground(btnColor);
        btnReset.setBackground(btnColor);
        

        btnHitung.setForeground(Color.WHITE);
        btnSimpan.setForeground(Color.WHITE);
        btnReset.setForeground(Color.WHITE);
        

        btnHitung.setFocusPainted(false);
        btnSimpan.setFocusPainted(false);
        btnReset.setFocusPainted(false);
        


        y++;
        c.gridx = 0; c.gridy = y;
        panelInput.add(new JLabel("Hasil Perhitungan:"), c);
        taHasil = new JTextArea(5, 18);
        taHasil.setEditable(false);
        JScrollPane spHasil = new JScrollPane(taHasil);
        c.gridx = 1;
        panelInput.add(spHasil, c);

        // ================= PANEL TABEL =================
        JPanel panelTable = new JPanel(new BorderLayout());
        panelTable.setBackground(new Color(225, 245, 254));
        javax.swing.border.TitledBorder borderTable =
                BorderFactory.createTitledBorder("Data Pasien Hewan");
        borderTable.setTitleJustification(javax.swing.border.TitledBorder.CENTER);
        borderTable.setTitleFont(new Font("Arial", Font.BOLD, 14));
        borderTable.setTitleColor(new Color(13, 71, 161));
        panelTable.setBorder(borderTable);

        String[] columns = {
                "No", "Nama Hewan", "Jenis", "Usia",
                "Tingkat Penyakit", "Keluhan", "Pemilik", "No HP", "Total"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.getTableHeader().setBackground(new Color(100, 181, 246));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        table.setRowHeight(24);

        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.getColumnModel().getColumn(0).setPreferredWidth(40);   // No
        table.getColumnModel().getColumn(1).setPreferredWidth(120);  // Nama Hewan
        table.getColumnModel().getColumn(2).setPreferredWidth(80);   // Jenis
        table.getColumnModel().getColumn(3).setPreferredWidth(80);   // Usia
        table.getColumnModel().getColumn(4).setPreferredWidth(120);  // Tingkat Penyakit
        table.getColumnModel().getColumn(5).setPreferredWidth(300);  // ⭐ Keluhan (LEBAR)
        table.getColumnModel().getColumn(6).setPreferredWidth(120);  // Pemilik
        table.getColumnModel().getColumn(7).setPreferredWidth(120);  // No HP
        table.getColumnModel().getColumn(8).setPreferredWidth(100);  // Total

        panelTable.add(new JScrollPane(table), BorderLayout.CENTER);

        

        JPanel panelTableBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnHapus = new JButton("Hapus Baris Terpilih");
        panelTableBtns.add(btnHapus);
        btnHapus.setBackground(new Color(100, 181, 246));
        btnHapus.setForeground(Color.WHITE);
        btnHapus.setFocusPainted(false);

        panelTable.add(panelTableBtns, BorderLayout.SOUTH);

        // ================= LAYOUT =================
        setLayout(new BorderLayout(10,10));
        getContentPane().setBackground(new Color(227, 242, 253)); // biru soft
        add(panelInput, BorderLayout.NORTH);
        add(panelTable, BorderLayout.CENTER);

        // ================= ACTION =================
        btnHitung.addActionListener(e -> aksiHitung());
        btnSimpan.addActionListener(e -> aksiSimpan());
        btnReset.addActionListener(e -> resetForm());
        btnHapus.addActionListener(e -> hapusBarisTerpilih());
    }

    private void aksiHitung() {
        String nama = tfNamaHewan.getText().trim();
        String jenis = cbJenis.getSelectedItem().toString();
        String usiaStr = tfUsia.getText().trim();
        String tingkat = cbTingkat.getSelectedItem().toString();
        String keluhan = taKeluhan.getText().trim();
        if (nama.isEmpty() || usiaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Isi Nama Hewan dan Usia terlebih dahulu.", "Input kosong", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int usia;
        try {
            usia = Integer.parseInt(usiaStr);
            if (usia < 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Usia harus angka positif.", "Format salah", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Hewan h = buatObjekHewan(jenis, nama, usia, keluhan);
        int total = h.hitungTotal(tingkat);
        StringBuilder sb = new StringBuilder();
        sb.append("Jenis: ").append(jenis).append("\n");
        sb.append("Nama: ").append(nama).append("\n");
        sb.append("Usia: ").append(usia).append(" tahun\n");
        sb.append("Tingkat Penyakit: ").append(tingkat).append("\n");
        sb.append("Keluhan: ").append(keluhan).append("\n");
        sb.append("-------------------------\n");
        sb.append("Total Biaya: Rp ").append(total).append("\n");
        taHasil.setText(sb.toString());
    }
    
    private void aksiSimpan() {
        int no = tableModel.getRowCount() + 1;

        Hewan h = buatObjekHewan(
                cbJenis.getSelectedItem().toString(),
                tfNamaHewan.getText(),
                Integer.parseInt(tfUsia.getText()),
                taKeluhan.getText()
        );

        int total = h.hitungTotal(cbTingkat.getSelectedItem().toString());

        tableModel.addRow(new Object[]{
                no,
                tfNamaHewan.getText(),
                cbJenis.getSelectedItem(),
                tfUsia.getText() + " tahun",
                cbTingkat.getSelectedItem(),
                taKeluhan.getText(),
                tfNamaPemilik.getText(),
                tfNoHp.getText(),
                total
        });

        taHasil.setText("Data berhasil disimpan\nTotal Biaya: Rp " + total);
        resetForm();
    }

    private void resetForm() {
        tfNamaHewan.setText("");
        tfUsia.setText("");
        tfNamaPemilik.setText("");
        tfNoHp.setText("");
        taKeluhan.setText("");
        taHasil.setText("");
    }

    private void hapusBarisTerpilih() {
        int r = table.getSelectedRow();
        if (r != -1) {
            tableModel.removeRow(r);
            refreshNomor();
        }
    }

    private void refreshNomor() {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            tableModel.setValueAt(i + 1, i, 0);
        }
    }

    private Hewan buatObjekHewan(String jenis, String nama, int usia, String keluhan) {
        switch (jenis.toLowerCase()) {
            case "anjing": return new Anjing(nama, usia, keluhan);
            case "burung": return new Burung(nama, usia, keluhan);
            case "ikan": return new Ikan(nama, usia, keluhan);
            case "kelinci": return new Kelinci(nama, usia, keluhan);
            default: return new Kucing(nama, usia, keluhan);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AplikasiKlinik().setVisible(true));
    }
}