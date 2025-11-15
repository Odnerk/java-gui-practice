import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NumberCounter extends JFrame {
    private JPanel mainPanel;
    private JButton decreaseButton;
    private JButton increaseButton;
    private JLabel countLabel;

    public NumberCounter()
    {

        setContentPane(mainPanel);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 400);
        setTitle("NumberCounter");

        decreaseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                countLabel.setText(String.valueOf(Integer.parseInt(countLabel.getText()) - 1));
                System.out.println("Count Decreased");
                System.out.println("Current Count: " + countLabel.getText());
            }
        });
        increaseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                countLabel.setText(String.valueOf(1 + Integer.parseInt(countLabel.getText())));
                System.out.println("Count Increased");
                System.out.println("Current Count: " + countLabel.getText());
            }
        });
    }
}
