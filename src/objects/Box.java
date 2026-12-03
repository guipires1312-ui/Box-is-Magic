package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Box extends GameObject implements Solid, Movable {


    public Box(Point2D position, Room currentRoom) {
        super(position, 2, currentRoom);
    }

    public String getName() {
        return "box";
    }

    @Override
    public void move(Direction d) {
        Point2D boxPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D boxFinalPosition = boxPosition.plus(direction);

        if (currentRoom.positionIsMovable(boxFinalPosition)) {
            List<ImageTile> objects = currentRoom.getObjectsInAPosition(boxFinalPosition);
            Movable movable = null;
            for (ImageTile object : objects) {
                if (object instanceof Movable) {
                    movable = (Movable) object;
                }
            }
            movable.move(d);
        }

        if (!currentRoom.positionIsStop(boxFinalPosition)) {
            position = boxFinalPosition;
        }
    }

    @Override
    public boolean isMovable() {
        if(currentRoom.positionIsHole(this.getPosition())){
            return false;
        }
        return currentRoom.isBoxMove();
    }

    @Override
    public boolean isSolid(){
        return currentRoom.isBoxStop();
    }
}