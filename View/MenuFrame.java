
package View;

import View.Mahasiswa.ViewMahasiswa;
import View.Dosen.ViewDosen;
import javax.swing.*;
import java.awt.*;


public class MenuFrame extends JFrame {
    JButton btnMahasiswa;
    JButton btnDosen;
    JButton btnLogout;
    
    public MenuFrame(String username){
        setTitle("MENU");
        setSize(400,300);
        setLocationRelativeTo(null);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        setLayout(new GridLayout(5, 1, 10, 10));
        
        JLabel title = new JLable ("Selamat Datang! " + username, SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", getFont().BOLD, 20));
        
        add(title);
        btnMahasiswa = new JButton("Data Mahasiswa");
        btnDosen = new JButton("Data Dosen");
        btnLogout = new JButton("Log Out");
        
        add(btnMahasiswa);
        add(btnDosen);
        add(btnLogout);
        
        btnMahasiswa addActionListener(e -> {
        new ViewMahasiswa();
        dispose();
        });
        
        btnDosen addActionListener(e -> {
        new ViewDosen();
        dispose();
        });
        
        btnLogout addActionListener(e -> {
        int confirm = JOptionPane.showConfirmDialog(null, "Yakin mau log out?", "Log Out", JOptionPane.YES_NO_OPTION);
        
        if(confirm==JOptionPane.YES_OPTION){
            new LoginFrame();
            dispose();
        }
        });
        setVisible(true);
    }
    
}
