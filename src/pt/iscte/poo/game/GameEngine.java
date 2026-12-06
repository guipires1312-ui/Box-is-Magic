package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;

import objects.Baba;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;

public class GameEngine implements Observer {

    private static GameEngine INSTANCE = new GameEngine();
    private static final String ROOMS_DIRECTORY = "rooms";

    private Room currentRoom;
    private int lastTickProcessed = 0;

    private int levelMoves = 0;
    private int totalMoves = 0;
    private long startTime = System.currentTimeMillis();
    private final HighScores highScores = new HighScores();

    private GameEngine() {
        currentRoom = Room.readRoom(new File(ROOMS_DIRECTORY + "/room0.txt"));
        updateGUI();
        updateStatusBar();
    }

    //Esta funcao apenas verifica qual e o nivel atual "calcula" o nome do proximo para que possa
    // mudar o atributo currentRoom para o nivel seguinte utilizando a funcao readRoom da classe Room.(Altera o nivel para o proximo e trata do caso de nao existir)
    public void setCurrentRoom() {
        int nextRoomNumber = currentRoom.getRoomNumber() + 1;
        String nextRoomNumberStr = Integer.toString(nextRoomNumber);
        File nextRoom = new File(ROOMS_DIRECTORY + "/room" + nextRoomNumberStr + ".txt");
        if (nextRoom.exists()) {
            currentRoom = Room.readRoom(nextRoom);
            levelMoves = 0;
        } else {
            endGame();
        }
    }

    public static GameEngine getInstance() {
        return INSTANCE;
    }

    @Override
    public void update(Observed source) {

        if (ImageGUI.getInstance().wasKeyPressed()) {
            int k = ImageGUI.getInstance().keyPressed();

            //Na linha seguinte verificamos se a tecla R foi pressionada para caso tenha sido reiniciar o nivel atraes da funcao restartGame
            if (k == KeyEvent.VK_R) {
                restartGame();
            }

            if (k == KeyEvent.VK_LEFT || k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_UP || k == KeyEvent.VK_DOWN) {
                Direction d = Direction.directionFor(k);

                levelMoves++;
                totalMoves++;
                currentRoom.movePlayer(d);
                //aqui verificamos se existe alguma regra ativa
                currentRoom.checkRules();
                //aqui verificamos se o nivel foi ganho atraves de um metodo getter da classe Room e caso tenha sido chama a funcao que muda para o nivel seguinte
                if (currentRoom.isWon()) {
                    setCurrentRoom();
                }
                updateGUI();
                updateStatusBar();
            }
        }
        int t = ImageGUI.getInstance().getTicks();
        while (lastTickProcessed < t) {
            processTick();
        }

        //Varifica se o jogador esta morto e caso esteja reinicia o jogo
        if (currentRoom.isPlayerDead()) {
            ImageGUI.getInstance().showMessage("Baba dead", currentRoom.getDeathReason());
            restartGame();
        }

        //chama uma funcao da classe room que verifica todos os buracos e para os que nao tem caixa em cima removem os objetos nessa posicao
        currentRoom.removeWhenHole();
        ImageGUI.getInstance().update();
    }

    //É aqui que ligamos o mecanismo dos ticks ao mecanismo da bomba
    private void processTick() {
        currentRoom.processTickForBomb();
        updateGUI();
        updateStatusBar();
        lastTickProcessed++;
    }

    public void updateGUI() {
        if (currentRoom != null) {
            ImageGUI.getInstance().clearImages();
            ImageGUI.getInstance().addImages(currentRoom.getObjects());
        }
    }

    public Baba getPlayer() {
        return currentRoom.getPlayer();
    }

    private void restartGame() {
        currentRoom = Room.readRoom(new File(ROOMS_DIRECTORY + "/room" + currentRoom.getRoomNumber() + ".txt"));
        levelMoves = 0;
        updateGUI();
    }

    private int elapsedSeconds() {
        return (int) ((System.currentTimeMillis() - startTime) / 1000);
    }

    private void updateStatusBar() {
        ImageGUI.getInstance().setStatusMessage(
                "Nivel " + currentRoom.getRoomNumber()
                        + " | Movimentos: " + levelMoves
                        + " | Total: " + totalMoves
                        + " | Tempo: " + elapsedSeconds() + " s"
                        + " | reiniciar o nível: R ");
    }

    //Esta funcao trata do que acontece quando o jogador atinge o ultimo nivel e o vence
    private void endGame() {
        int seconds = elapsedSeconds();
        String name = ImageGUI.getInstance().showInputDialog("Fim do jogo",
                "Tempo: " + seconds + " s, movimentos: " + totalMoves + "\nO teu nome:");
        if (name == null || name.trim().isEmpty()) {
            name = "Anonimo";
        }
        highScores.add(name.trim(), seconds, totalMoves);
        ImageGUI.getInstance().showMessage("Highscores", highScores.toDisplayString());

        levelMoves = 0;
        totalMoves = 0;
        startTime = System.currentTimeMillis();
        lastTickProcessed = ImageGUI.getInstance().getTicks();
        currentRoom = Room.readRoom(new File(ROOMS_DIRECTORY + "/room0.txt"));
        updateGUI();
    }
}