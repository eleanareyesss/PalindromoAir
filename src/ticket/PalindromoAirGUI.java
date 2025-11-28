
package ticket;

/*
import javax.swing.*;
import java.awt.*;
//import com.PalindromoAir;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PalindromoAirGUI extends JFrame {
    private PalindromoAir palindromoAir;
    private JTextField nameField = new JTextField(15);
    private JTextArea resultArea = new JTextArea(10, 30);

    public PalindromoAirGUI() {
        palindromoAir = new PalindromoAir();
        this.palindromoAir = new PalindromoAir();
        setLayout(new BorderLayout());
        setTitle("PalindromoAir GUI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Enter a name: "));
        topPanel.add(nameField);
        add(topPanel, BorderLayout.NORTH);

        JButton searchButton = new JButton("Search Passenger");
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int result = palindromoAir.searchPassenger(nameField.getText());
                if (result != -1) {
                    resultArea.append("Passenger found at seat " + result + "\n");
                } else {
                    resultArea.append("Passenger not found\n");
                }
            }
        });
        JButton sellButton = new JButton("Sell Ticket");
        sellButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                palindromoAir.sellTicket(nameField.getText());
                resultArea.append("Ticket sold to " + nameField.getText() + "\n");
                nameField.setText("");
            }
        });
        JButton cancelButton = new JButton("Cancel Ticket");
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (palindromoAir.cancelTicket(nameField.getText())) {
                    resultArea.append("Ticket cancelled for " + nameField.getText() + "\n");
                } else {
                    resultArea.append("Ticket not found for " + nameField.getText() + "\n");
                }
                nameField.setText("");
            }
        });
        JButton dispatchButton = new JButton("Dispatch");
        dispatchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                palindromoAir.dispatch();
                resultArea.append("Avion dispatch\n");
                nameField.setText("");
            }
        });

        JPanel centerPanel = new JPanel();
        centerPanel.add(searchButton);
        centerPanel.add(sellButton);
        centerPanel.add(cancelButton);
        centerPanel.add(dispatchButton);
        add(centerPanel, BorderLayout.CENTER);

        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        add(scrollPane, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        PalindromoAirGUI gui = new PalindromoAirGUI();
        gui.setVisible(true);
    }
}
*/