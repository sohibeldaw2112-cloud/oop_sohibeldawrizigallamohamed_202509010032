import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class QuizBattleGUI extends JFrame implements ActionListener {
    private JLabel lblQuestion;
    private JLabel lblResult;
    private JButton btnOption1;
    private JButton btnOption2;
    private Questions q;

    public QuizBattleGUI() {
        q = new Questions();

        setTitle("Programming Quiz Battle");
        setSize(450, 250);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblQuestion = new JLabel(q.getQuestion());
        lblQuestion.setBounds(50, 30, 350, 30);
        add(lblQuestion);

        btnOption1 = new JButton(q.getOption1());
        btnOption1.setBounds(70, 80, 120, 35);
        btnOption1.addActionListener(this);
        add(btnOption1);

        btnOption2 = new JButton(q.getOption2());
        btnOption2.setBounds(230, 80, 120, 35);
        btnOption2.addActionListener(this);
        add(btnOption2);

        lblResult = new JLabel("Answer the question!");
        lblResult.setBounds(50, 140, 350, 30);
        add(lblResult);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();
        if (q.isCorrect(button.getText())) {
            lblResult.setText("Correct! You defeated the Code Boss!");
        } else {
            lblResult.setText("Wrong! Try Again!");
        }
    }

    public static void main(String[] args) {
        new QuizBattleGUI();
    }
}