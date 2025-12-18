package GUI;

import javax.swing.*;
import java.awt.event.*;

public class SimpleButtonDialog {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Basic GUI");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JButton button = new JButton("Click Here!");
        button.setBounds(90, 60, 120, 40);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               
                //JOptionPane.showMessageDialog(frame, "Hi! You clicked the button!");
                
//                JOptionPane.showMessageDialog(frame, "Hi! You clicked the button!","Warning", 
//                JOptionPane.WARNING_MESSAGE ); 
                
//                JOptionPane.showMessageDialog(frame, "Hi! You clicked the button!","Warning", 
//                JOptionPane.ERROR_MESSAGE ); 

                    Object[] options = {"Yes, please", "No, thanks", "No eggs, no ham!"};

                int n = JOptionPane.showOptionDialog(
                        frame, "Would you like some green eggs to go with that ham?","A Silly Question",
                        JOptionPane.YES_NO_CANCEL_OPTION, 
                        JOptionPane.QUESTION_MESSAGE, null ,options,options[2]);
                if (n == 0) {
                    JOptionPane.showMessageDialog(frame, "777");
                } else if (n == 1) { 
                    JOptionPane.showMessageDialog(frame, "888");
                } else if (n == 2) {
                    JOptionPane.showMessageDialog(frame, "9999");
          
          
        }}});

        frame.add(button);
        frame.setVisible(true);
    }
}

                

