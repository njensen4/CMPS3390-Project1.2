import javax.swing.*;

public class HelloWorldUI extends JFrame {
    private JPanel panel1;
    private JLabel Label;

    public HelloWorldUI() {
        setContentPane(panel1);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,400);
    }
}
