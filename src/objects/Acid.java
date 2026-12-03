package objects;

import objects.GameObject;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Acid extends GameObject implements Solid, Movable {
    public Acid(Point2D position, Room room) {
        super(position, 2, room);
    }

    public String getName() {
        return "acid";
    }

    public boolean isSolid() {
        return true;
    }

    public boolean isMovable(){
        return true;
    }

    public void move(Direction d) {
        Point2D acidPos = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D acidFinalPosition = acidPos.plus(direction);

        if (currentRoom.positionIsMovable(acidFinalPosition)) {
            List<ImageTile> objects = currentRoom.getObjectsInAPosition(acidFinalPosition);
            Movable acid = null;
            for (ImageTile object : objects) {
                if (object instanceof Movable) {
                    acid = (Movable) object;
                }
            }
            acid.move(d);
        }

        if (!currentRoom.positionIsStop(acidFinalPosition)) {
            position = acidFinalPosition;
        }
    }
}
