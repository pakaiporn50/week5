import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


public class week506 {


    public static void main(String[] args) {


        // สร้าง Frame
        JFrame frame = new JFrame("Progam with JTextArea");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // สร้าง TextArea
        JTextArea textArea = new JTextArea(8, 30);
        textArea.setLineWrap(true);       // ตัดบรรทัดอัตโนมัติ
        textArea.setWrapStyleWord(true);  // ตัดตามคำ


        // ใส่ ScrollBar ให้ TextArea
        JScrollPane scrollPane = new JScrollPane(textArea);


        // ===== สร้าง Menu Bar =====
        JMenuBar menuBar = new JMenuBar();
        // ตั้งค่า MenuBar ให้ Frame
        frame.setJMenuBar(menuBar);
        //สร้างเมนูหลัก
        JMenu menu = new JMenu("Menu");


        //สร้างเมนูย่อย
        JMenuItem itemsave = new JMenuItem("Save");
        JMenuItem itemexit = new JMenuItem("Exit");

        //เพิ่มเข้าเมนูหลัก
        menu.add(itemsave);
        menu.add(itemexit);
        //เพิ่มเมนูลงbar
        menuBar.add(menu);


        // สร้างปุ่ม
        JButton button = new JButton("Show message");

        // เมื่อกดปุ่ม
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = textArea.getText();
                JOptionPane.showMessageDialog(frame, text,
                        "Your message: ", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        itemsave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = textArea.getText();


                File dir = new File("D:\\68160018");
                if (!dir.exists()) {
                    dir.mkdirs(); // สร้างโฟลเดอร์
                }


                File file = new File(dir, "Message2.txt");


                try {
                    FileWriter fw = new FileWriter(file);
                    fw.write(text);
                    fw.close();


                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });
        itemexit.addActionListener(e -> {
            System.exit(0);
        });


        // จัด Layout
        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(button, BorderLayout.SOUTH);


        // แสดงหน้าจอ
        frame.setVisible(true);
    }
}
