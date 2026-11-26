# Jeu de balle

Petit jeu Java II : faire rebondir une balle sur une raquette.

## Règles

- Cliquer sur Jouer / Rejouer pour commencer.
- Utiliser les flèches gauche et droite pour déplacer la raquette.
- La balle rebondit contre les murs et la raquette.
- Chaque rebond sur la raquette ajoute un point.
- Si la balle tombe en dessous du terrain, la partie est terminée.

## Organisation

- `src/JeuBall.java` : fenêtre, score, bouton et lancement du thread.
- `src/Terrain.java` : dessin, clavier, déplacement et collisions.

Notions du cours Java II : JFrame, JPanel, JLabel, JButton, ActionListener,
KeyListener, paintComponent, repaint, Runnable, Thread et sleep.
Le thread lance régulièrement le déplacement sur le thread graphique Swing.

## Exécution

Il faut Java 8 ou plus récent (JDK pour compiler). Aucune bibliothèque externe.
Dans VS Code, ouvrir le dossier et exécuter la méthode main de JeuBall.java
avec l'extension Extension Pack for Java, ou utiliser le terminal depuis ce dossier :

```sh
mkdir bin
javac -encoding UTF-8 -d bin src/JeuBall.java src/Terrain.java
java -cp bin JeuBall
```

Pour créer le JAR :

```sh
jar cfe JeuBall.jar JeuBall -C bin .
java -jar JeuBall.jar
```
