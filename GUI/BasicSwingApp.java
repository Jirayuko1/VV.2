package GUI;

import javax.swing.*;

public class BasicSwingApp {
    public static void main(String[] args) {

        JFrame frame = new JFrame("My First GUI");
        frame.setSize(300, 200);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Hello, GUI", SwingConstants.CENTER);
        JLabel label1 = new JLabel("Hello, GUI1", SwingConstants.CENTER);
        
        frame.add(label,java.awt.BorderLayout.SOUTH);
        frame.add(label1,java.awt.BorderLayout.WEST);
        frame.setVisible(true);
    }
}