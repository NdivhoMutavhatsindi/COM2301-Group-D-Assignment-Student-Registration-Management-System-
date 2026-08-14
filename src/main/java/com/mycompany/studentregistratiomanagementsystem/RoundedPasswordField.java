/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentregistratiomanagementsystem;

/**
 *
 * @author phulu
 */
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JPasswordField;

public class RoundedPasswordField extends JPasswordField {
    private int cornerRadius = 15;

    public RoundedPasswordField(int columns) {
        super(columns);
        setOpaque(false); // allow custom painting
        setBackground(new Color(26,58,107)); // your theme color
        setForeground(Color.BLACK);          // text color
        setCaretColor(Color.BLACK);          // caret color
        setBorder(null);                     // remove default border
        setMargin(new Insets(5, 10, 5, 10)); // padding inside
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fill(new RoundRectangle2D.Double(0, 0, getWidth()-1, getHeight()-1, cornerRadius, cornerRadius));

        super.paintComponent(g);
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(getBackground().darker());
        g2.draw(new RoundRectangle2D.Double(0, 0, getWidth()-1, getHeight()-1, cornerRadius, cornerRadius));
        g2.dispose();
    }
}
