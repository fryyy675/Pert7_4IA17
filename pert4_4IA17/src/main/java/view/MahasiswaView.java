package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class MahasiswaView extends JFrame {

    public JTextField txtNpm = new JTextField(20);
    public JTextField txtNama = new JTextField(20);
    public JTextField txtKelas = new JTextField(20);

    public JButton btnSimpan = new JButton("Simpan");
    public JButton btnUbah = new JButton("Ubah");
    public JButton btnHapus = new JButton("Hapus");

    public DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"NPM", "Nama", "Kelas"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    public JTable tblMahasiswa = new JTable(tableModel);

    public MahasiswaView() {
        setTitle("Data Mahasiswa (Hibernate + MySQL)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(550, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        form.add(new JLabel("NPM"));
        form.add(txtNpm);
        form.add(new JLabel("Nama"));
        form.add(txtNama);
        form.add(new JLabel("Kelas"));
        form.add(txtKelas);

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.CENTER));
        tombol.add(btnSimpan);
        tombol.add(btnUbah);
        tombol.add(btnHapus);

        JPanel atas = new JPanel(new BorderLayout());
        atas.add(form, BorderLayout.CENTER);
        atas.add(tombol, BorderLayout.SOUTH);

        tblMahasiswa.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tblMahasiswa), BorderLayout.CENTER);
    }
}
