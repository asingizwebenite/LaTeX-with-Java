package org.example;

import org.scilab.forge.jlatexmath.TeXFormula;
import org.scilab.forge.jlatexmath.TeXIcon;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
System.out.println("LaTeX Java Demo Started!");

String[] physicsEquations ={
       "E = mc^2" ,
        "\\vec{F} = q(\\vec{E} + \\vec{v} \\times \\vec{B})"
};

createAndShowGUI(physicsEquations);

    }
    private static void createAndShowGUI(String[] physicsEquations) {
        JFrame frame = new JFrame("Latex in Java with Maven");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel equationPanel = new JPanel();
        equationPanel.setLayout(new BoxLayout(equationPanel, BoxLayout.Y_AXIS));
        equationPanel.setBackground(Color.WHITE);

       JLabel title = new JLabel("Equations Rendered in Java");
       title.setFont(new Font("Arial", Font.BOLD,16));
       title.setAlignmentX(Component.CENTER_ALIGNMENT);
       equationPanel.add(title);
       equationPanel.add(Box.createRigidArea(new Dimension(0, 20)));

       for(String equation: physicsEquations){
           try{


           TeXFormula formula = new TeXFormula(equation);
           TeXIcon icon = formula.createTeXIcon(TeXFormula.SERIF,25);

           JLabel label = new JLabel();
           label.setIcon(icon);
           label.setAlignmentX(Component.CENTER_ALIGNMENT);
           label.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

           equationPanel.add(label);
           equationPanel.add(Box.createRigidArea(new Dimension(0, 10)));

           System.out.println("Successfully rendered equation: " + equation);

           }
           catch(Exception e){
               JLabel errorLabel = new JLabel("Error: " + equation);
               errorLabel.setForeground(Color.RED);
               equationPanel.add(errorLabel);
               System.err.println("Failed to render: " + equation);
           }

       }

    JScrollPane scrollPane = new JScrollPane(equationPanel);
    frame.add(scrollPane, BorderLayout.CENTER);

    frame.setSize(1000, 800);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
    }
}
