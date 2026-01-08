import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class week508 {
    public static void main(String[] args){
        JFrame frame = new JFrame("Pakaiporn Sakunrak 68160018 n61");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // สร้าง TextArea
        JTextArea textArea = new JTextArea(8, 30);
        textArea.setLineWrap(true);       // ตัดบรรทัดอัตโนมัติ
        textArea.setWrapStyleWord(true);  // ตัดตามคำ

        JScrollPane scrollPane = new JScrollPane(textArea);

        // ===== สร้าง Menu Bar =====
        JMenuBar menuBar = new JMenuBar();
        // ตั้งค่า MenuBar ให้ Frame
        frame.setJMenuBar(menuBar);
        //สร้างเมนูหลัก
        JMenu menu = new JMenu("File");
        //สร้างเมนูย่อย
        JMenuItem itemnew = new JMenuItem("New");
        JMenuItem itemopen = new JMenuItem("Open");
        JMenuItem itemsave = new JMenuItem("Save");
        JMenuItem itemsaveas = new JMenuItem("Save as");
        JMenuItem itemexit = new JMenuItem("Exit");
        //เพิ่มเข้าเมนูหลัก
        menu.add(itemnew);
        menu.add(itemopen);
        menu.add(itemsave);
        menu.add(itemsaveas);
        menu.add(itemexit);
        //เพิ่มเมนู
        menuBar.add(menu);

        //องค์ประกอบอื่นๆ
        itemnew.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = textArea.getText();
                textArea.setText("");
            }
        });
        itemopen.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();

            if (fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                try {
                    File file = fc.getSelectedFile();//คือคำสั่งดึง “ไฟล์ที่ผู้ใช้เลือก” ออกมา
                    Scanner sc = new Scanner(file);//หาไฟล์
                    textArea.setText("");//อยากเปิดไฟล์แล้วเอาเนื้อหามา ต่อ จากที่พิมพ์ไว้

                    while (sc.hasNextLine()) {//ในไฟล์ยังมีบรรทัดให้อ่านอีกไหม?
                        textArea.append(sc.nextLine() + "\n");//เอาบรรทัดที่อ่านได้
                    }

                    sc.close();//ปิด
                } catch (Exception ex) {//ดักข้อผิดพลาดนะจ้ะจำไว้
                    JOptionPane.showMessageDialog(null, "Open file error");//ถ้าเจอก็
                }
            }
        });
        itemsave.addActionListener(e -> {
            try {
                FileWriter fw = new FileWriter("D:\\68160018\\Message2.txt");
                fw.write(textArea.getText());
                fw.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Save error");
            }
        });
        itemsaveas.addActionListener(e -> {
            try {
                JFileChooser fc = new JFileChooser();
                fc.showSaveDialog(null);//แสดงหน้าต่าง Save As ให้ผู้ใช้ตั้งชื่อไฟล์ + เลือกโฟลเดอร์

                FileWriter fw = new FileWriter(fc.getSelectedFile());//เปิดไฟล์นั้นเพื่อ เขียนข้อมูลลงไฟล์
                fw.write(textArea.getText());//เอาข้อความทั้งหมดจาก JTextAreaไปบันทึกลงไฟล์
                fw.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Save error");
            }
        });
        itemexit.addActionListener(e -> {
            System.exit(0);
        });

        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.setVisible(true);
    }

}
