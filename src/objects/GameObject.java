package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class GameObject implements ImageTile {

    Point2D position;
    final int layer;
    protected Room currentRoom;

    // Construtor que inicializa o objeto com posicao, camada e sala atual
    public GameObject(Point2D position, int layer, Room currentRoom) {
        this.position = position;
        this.layer = layer;
        this.currentRoom = currentRoom;
    }

    // Construtor que inicializa o objeto apenas com posicao e camada
    public GameObject(Point2D position, int layer) {
        this.position = position;
        this.layer = layer;
    }

    // Devolve a posicao atual do objeto
    public Point2D getPosition() {
        return position;
    }

    // Devolve a camada de exibicao do objeto
    public int getLayer() {
        return layer;
    }

    // Define uma nova posicao para o objeto atraves das coordenadas x e y
    public void setPosition(int x, int y) {
        this.position = new Point2D(x, y);
    }

    // Converte uma direcao na respetiva inicial em texto (u, d, l ou r)
    public static String directionToString(Direction d) {
        String direction = "r";
        switch (d) {
            case UP:
                direction = "u";
                break;

            case DOWN:
                direction = "d";
                break;

            case LEFT:
                direction = "l";
                break;

            case RIGHT:
                direction = "r";
                break;
        }
        return direction;
    }

    // Devolve o nome da imagem do objeto
    public abstract String getName();

}