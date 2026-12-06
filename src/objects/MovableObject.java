package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public abstract class MovableObject extends GameObject implements Movable, Solid {

    // Construtor que inicializa o objeto movel com posicao, sala atual e camada
    public MovableObject(Point2D position, Room currentRoom, int layer) {
        super(position, layer, currentRoom);

    }

    // Move o objeto na direcao indicada, empurrando em cadeia outros objetos moveis caso o destino nao esteja bloqueado
    @Override
    public void move(Direction d) {
        Point2D movablePosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D movableFinalPosition = movablePosition.plus(direction);

        if (!beforeMove(movableFinalPosition)) {
            return;
        }

        if (currentRoom.positionIsMovable(movableFinalPosition)) {
            List<ImageTile> objects = currentRoom.getObjectsInAPosition(movableFinalPosition);
            Movable movableObject = null;
            for (ImageTile object : objects) {
                if (object instanceof Movable) {
                    movableObject = (Movable) object;
                }
            }
            movableObject.move(d);
        }

        if (!currentRoom.positionIsStop(movableFinalPosition) && currentRoom.positionIsInsideGrid(movableFinalPosition)) {
            position = movableFinalPosition;
        }

    }

    // Indica se o objeto pode ser movido (verdadeiro por defeito)
    @Override
    public boolean isMovable() {
        return true;
    }

    // Indica se o objeto bloqueia a passagem (verdadeiro por defeito)
    @Override
    public boolean isSolid() {
        return true;
    }

    // Metodo auxiliar executado antes do movimento para validar a posicao de destino
    protected boolean beforeMove(Point2D finalPosition) {
        return true;
    }


}