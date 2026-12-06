package objects;


import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

import pt.iscte.poo.gui.ImageTile;

public class Ghost extends GameObject {

    private String direction = "r";

    // Construtor que inicializa o fantasma com posicao, camada e sala atual
    public Ghost(Point2D ghostPos, Room room) {
        super(ghostPos, 2, room);
    }

    // Devolve o nome da imagem do fantasma de acordo com a sua direcao atual
    public String getName() {
        return "ghost-" + direction;
    }

    // Define a direcao para onde o fantasma esta virado
    public void setDirection(String d) {
        direction = d;
    }

    // Move o fantasma na direcao indicada, empurra objetos moveis e verifica colisoes com a bandeira ou o jogador
    public void move(Direction dir) {
        this.direction = directionToString(dir);
        Point2D ghostPosition = this.getPosition();
        Vector2D direction = dir.asVector();
        Point2D ghostFinalPosition = ghostPosition.plus(direction);

        if (!(currentRoom.positionIsInsideGrid(ghostFinalPosition))) {
            return;
        }

        for (ImageTile object : currentRoom.getObjectsInAPosition(ghostFinalPosition)) {
            if (object instanceof Flag) {
                currentRoom.setPlayerDead("Ghost touched the flag");
            }

            if (object instanceof Movable && ((Movable) object).isMovable()) {
                ((Movable) object).move(dir);
            }
        }

        for (ImageTile object : currentRoom.getObjectsInAPosition(ghostFinalPosition)) {
            if (object instanceof Solid && ((Solid) object).isSolid() && !(object instanceof Wall)) {
                return;
            }
        }

        position = ghostFinalPosition;


        if (currentRoom.getPlayer().getPosition().equals(position)) {
            currentRoom.setPlayerDead("ghost killed baba");
        }
    }
}