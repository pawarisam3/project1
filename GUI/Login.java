package GUI;

import javax.swing.*;
import java.awt.*;

//เอาไว้เรียกใช้ JPanal  JFrame พวก JButton
public class Login extends JFrame {
    // สร้างตัวแปร กล่องข้อความ ปุ่ม ใช้ private เพราะใช้แค่คลาสนี้
    private JTextField username; // กล่องใช้ข้อความ ใน username
    private JPasswordField passwordf; // กล่องใช้รหัสผ่าน
    private JButton Login; // ปุ่ม login
    private JLabel welcome; // เป็นข้อความไว้บอกผู้ใช้ว่า ยินดีต้อนรับ

    public Login() {
        super("Login"); // เป็นชื่อของหน้าต่าง
        setSize(700, 200); // setขนาดของหน้าต่าง
        setResizable(false); // ทำให้เปลี่ยนขนาดของหน้าต่างไม่ได้
        setDefaultCloseOperation(EXIT_ON_CLOSE);// กดกากบาท เพื่อปิด
        setLocationRelativeTo(null);// ทำให้อยู่ตรงกลางของหน้าจอ

        JPanel LoginLayout = new JPanel(new BorderLayout()); // JPanal กระดาษไว้วาดสิ่งที่อยู่ข้างใน Border
                                                             // จัดสัดส่วนของ

        welcome = new JLabel("Welcome to Train Booking System"); // ไว้แสดงข้อความ
        welcome.setFont(new Font("SansSerif", Font.BOLD, 30)); // สร้าง Font
        welcome.setHorizontalAlignment(JLabel.CENTER);// set ตำแหน่งอยู่ตรงกลาง
        LoginLayout.add(welcome, BorderLayout.NORTH); // welcome to train... ไว้ข้างบน

        JPanel paper = new JPanel(new GridLayout(3, 2));
        paper.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // เว้นขอบ

        paper.add(new JLabel("Username: ")); // ส่งตัว ไปแปะใน paper
        username = new JTextField(); // สร้างไว้ใส่ข้อความ
        paper.add(username);

        paper.add(new JLabel("Password: ")); // ส่งตัวไปแปะใน paper
        passwordf = new JPasswordField(20); // สร้างไว้ใส่ รหัส
        paper.add(passwordf);

        paper.add(new JLabel()); // สร้างที่เปล่า

        Login = new JButton("Login"); // สร้างปุ่ม กด Login
        paper.add(Login);

        LoginLayout.add(paper, BorderLayout.CENTER); // เอา paper ไปใส่ในการ loginLayout

        add(LoginLayout);

    }

    public static void main(String[] args) {
        new Login().setVisible(true);
    }
}