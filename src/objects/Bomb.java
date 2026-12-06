package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Bomb extends MovableObject {

    private int bombCount = 10;
    private boolean bombIsActive = false;

    // Construtor que inicializa a bomba com posicao, sala atual e camada
    public Bomb(Point2D position, Room currentRoom) {
        super(position, currentRoom, 2);
    }


    // Devolve o nome da imagem da bomba
    @Override
    public String getName() {
        return "bomb";
    }

    // Ativa o rastilho da bomba
    public void setBombIsActive() {
        this.bombIsActive = true;
    }

    // Indica se a bomba esta ativa
    public boolean isActive() {
        return bombIsActive;
    }

    // Decrementa em uma unidade o contador para a explosao da bomba
    public void subBombCount() {
        bombCount--;
    }

    // Devolve o valor atual do contador da bomba
    public int getBombCount() {
        return bombCount;
    }


}