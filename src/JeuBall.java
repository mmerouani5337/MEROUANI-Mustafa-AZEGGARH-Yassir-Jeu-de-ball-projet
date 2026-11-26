import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JeuBall extends JFrame implements ActionListener {
    private JLabel score = new JLabel("Score : 0");
    private Terrain terrain = new Terrain(score);
    private JButton jouer = new JButton("Jouer / Rejouer");

    public JeuBall() {
        setTitle("Jeu de balle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel haut = new JPanel();
        haut.add(score);
        haut.add(jouer);
        jouer.setFocusable(false);
        jouer.addActionListener(this);
        add(haut, BorderLayout.NORTH);
        add(terrain, BorderLayout.CENTER);
        add(new JLabel("  Flèches gauche et droite : déplacer la raquette"), BorderLayout.SOUTH);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        terrain.requestFocusInWindow();
        Thread animation = new Thread(terrain);
        animation.setDaemon(true);
        animation.start();
    }

    public void actionPerformed(ActionEvent e) {
        terrain.recommencer();
        terrain.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new JeuBall();
            }
        });
    }
}
