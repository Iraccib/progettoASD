package progettoasd;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JFrame;
import javax.swing.JFileChooser;

public class MainWindow extends JFrame implements ActionListener {

    private JButton btnEncode = new JButton("Codifica");
    private JTextArea taPlainText = new JTextArea("Scrivi qui il testo...");
    private JLabel lblEncode = new JLabel("Scrivi il testo da codificare o carica un file di testo:");
    private JTextArea taChiperText = new JTextArea("Apparirà qui il testo cifrato...");

    private JButton btnInputFile = new JButton("Seleziona file input");
    private JFileChooser inputFileChooser = new JFileChooser();

    private JButton btnOutputFile = new JButton("Seleziona file output");
    private JFileChooser outputFileChooser = new JFileChooser();

    private GridBagConstraints constraints = new GridBagConstraints();

    private File inputFile;

    private File outputFile;

    public void run() {

        btnEncode.addActionListener(this);

        btnInputFile.addActionListener(this);

        btnOutputFile.addActionListener(this);

        setSize(500, 600);
        setTitle("Huffman Coding");
        setLayout(new GridBagLayout());
        setVisible(true);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        constraints.insets = new Insets(2, 2, 2, 2);

        // column 0     row 0
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.gridwidth = 2;

        add(lblEncode, constraints);

        // column 0     row 1
        constraints.gridx = 0;
        constraints.gridy = 1;
        constraints.gridwidth = 1;

        add(taPlainText, constraints);

        // column 1     row 1
        constraints.gridx = 1;
        constraints.gridy = 1;
        constraints.gridwidth = 1;

        add(btnInputFile, constraints);

        // column 0     row 2
        constraints.gridx = 0;
        constraints.gridy = 2;
        constraints.gridwidth = 2;

        add(btnEncode, constraints);

        // column 0     row 3
        constraints.gridx = 0;
        constraints.gridy = 3;
        constraints.gridwidth = 1;

        add(taChiperText, constraints);

        // column 1     row 3
        constraints.gridx = 1;
        constraints.gridy = 3;
        constraints.gridwidth = 1;

        add(btnOutputFile, constraints);

    }

    @Override
    public void actionPerformed(ActionEvent evt) {

        //Pulsante encode cliccato
        if (evt.getSource() == btnEncode) {

            String ouputStr = "";

            if (inputFileChooser.getSelectedFile() != null) {
                try {
                    //inputFile va codificato
                    ouputStr = Main.encode(inputFile);
                } catch (IOException ex) {
                    Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                //taPlainText va codificato
                String inputStr = taPlainText.getText();
                ouputStr = Main.encode(inputStr);
            }

            if (outputFileChooser.getSelectedFile() != null) {
                //outputStr va salvata in outputFile

            }
            //outputStr va stampata in taChiperText
            taChiperText.setText(ouputStr);

        }

        //Pulsante file input cliccato
        if (evt.getSource() == btnInputFile) {
            int returnVal = inputFileChooser.showOpenDialog(null);

            if (returnVal == JFileChooser.APPROVE_OPTION) {
                inputFile = inputFileChooser.getSelectedFile();
                btnInputFile.setText(inputFile.getName());
            }

        }

        //Pulsante file output cliccato
        if (evt.getSource() == btnOutputFile) {
            int returnVal = outputFileChooser.showSaveDialog(null);

            if (returnVal == JFileChooser.APPROVE_OPTION) {
                outputFile = outputFileChooser.getSelectedFile();
                btnOutputFile.setText(outputFile.getName());
            }

        }

        //Input file chooser
        if (evt.getSource() == inputFileChooser) {

        }

    }

}
