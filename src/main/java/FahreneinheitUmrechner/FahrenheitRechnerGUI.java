package FahreneinheitUmrechner;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class FahrenheitRechnerGUI extends JFrame {
    private JTextField eingabe;
    private JLabel ausgabe;
    private JButton berechneButton;
    private JPanel mainPanel;
    private JLabel Fahrenheit;
    private JLabel Celsius;
    private JLabel errorLbl;


    public FahrenheitRechnerGUI() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(mainPanel);
        setTitle("Fahrenheit Rechner");
        setSize(600, 400);
        setVisible(true);
        initialize();

    }

    private void initialize() {
        berechneButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {

                    if (eingabe == null) {
                        throw new KeineEingabe();
                    } else {
                        double fahrenheit = Double.parseDouble(eingabe.getText());
                        double celsiusAusgabe = Celsiusberechnen(fahrenheit);
                        ausgabe.setText(celsiusAusgabe + "°");
                    }
                }catch (NumberFormatException nfe){
                errorLbl.setText(nfe.getMessage());
            }

            }
        });
    }

    private double Celsiusberechnen(double Fahrenheit) {
        double berechneterCelsius = (Fahrenheit - 32) * 5 / 9;
        double fertigerCelsius = BigDecimal.valueOf(berechneterCelsius).setScale(2, RoundingMode.HALF_UP).doubleValue();
        return fertigerCelsius;
    }


    public static void main(String[] args) {
        new FahrenheitRechnerGUI();
    }
}