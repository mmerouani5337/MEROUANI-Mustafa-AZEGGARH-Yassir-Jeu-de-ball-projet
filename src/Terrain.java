import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.lang.reflect.InvocationTargetException;

public class Terrain extends JPanel implements Runnable, KeyListener {
    private final int largeur = 600;
    private final int hauteur = 400;
    private final int diametre = 20;
    private final int largeurRaquette = 110;
    private final int yRaquette = 365;
    private int x = 290, y = 150;
    private int dx = 3, dy = 4;
    private int xRaquette = 245;
    private int points = 0;
    private boolean gauche = false, droite = false;
    private boolean partie = false, perdu = false;
    private JLabel score;

    public Terrain(JLabel score) {
        this.score = score;
        setPreferredSize(new Dimension(largeur, hauteur));
        setBackground(Color.WHITE);
        setFocusable(true);
        addKeyListener(this);
        addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent e) {
                gauche = false;
                droite = false;
            }
        });
    }

    public void recommencer() {
        x = 290;
        y = 150;
        dx = 3;
        dy = 4;
        xRaquette = 245;
        points = 0;
        score.setText("Score : 0");
        gauche = droite = false;
        partie = true;
        perdu = false;
        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLUE);
        g.fillRect(xRaquette, yRaquette, largeurRaquette, 12);
        g.setColor(Color.RED);
        g.fillOval(x, y, diametre, diametre);
        g.setColor(Color.BLACK);
        if (perdu) {
            g.drawString("Partie terminée ! Score : " + points, 215, 190);
            g.drawString("Cliquez sur Rejouer", 240, 210);
        } else if (!partie) {
            g.drawString("Cliquez sur Jouer pour commencer", 195, 190);
        }
    }

    // Déplacement de la balle et de la raquette à chaque tour.
    void deplacer() {
        if (!partie) return;
        if (gauche) xRaquette -= 7;
        if (droite) xRaquette += 7;
        if (xRaquette < 0) xRaquette = 0;
        if (xRaquette > largeur - largeurRaquette) xRaquette = largeur - largeurRaquette;

        int ancienBas = y + diametre;
        x += dx;
        y += dy;
        if (x <= 0) {
            x = 0;
            dx = Math.abs(dx);
        }
        if (x + diametre >= largeur) {
            x = largeur - diametre;
            dx = -Math.abs(dx);
        }
        if (y <= 0) {
            y = 0;
            dy = Math.abs(dy);
        }

        // La balle rebondit si elle touche le dessus de la raquette.
        if (dy > 0 && ancienBas <= yRaquette && y + diametre >= yRaquette
                && x + diametre > xRaquette && x < xRaquette + largeurRaquette) {
            y = yRaquette - diametre;
            dy = -dy;
            points++;
            score.setText("Score : " + points);
        }
        if (y >= hauteur) {
            partie = false;
            perdu = true;
        }
        repaint();
    }

    public void run() {
        while (true) {
            try {
                Thread.sleep(20);
                // On laisse Swing modifier l'interface sur son propre thread.
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        deplacer();
                    }
                });
            } catch (InterruptedException e) {
                break;
            } catch (InvocationTargetException e) {
                e.printStackTrace();
                break;
            }
        }
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) gauche = true;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) droite = true;
    }

    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) gauche = false;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) droite = false;
    }

    public void keyTyped(KeyEvent e) { }
}
