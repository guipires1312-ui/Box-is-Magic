package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public abstract class MovableObject extends GameObject implements Movable, Solid {

    public MovableObject(Point2D position, Room currentRoom, int layer) {
        super(position, layer, currentRoom);

    }


    @Override
    public void move(Direction d) {
        Point2D movablePosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D movableFinalPosition = movablePosition.plus(direction);

        if (!beforeMove(movableFinalPosition)) {
            return;
        }

        if(currentRoom.positionIsAcid(movableFinalPosition)){
            currentRoom.removeObject(this);
            return;
        }

        if( currentRoom.positionIsMovable(movableFinalPosition)){
            List<ImageTile> objects = currentRoom.getObjectsInAPosition(movableFinalPosition);
            Movable movableObject=null;
            for(ImageTile object : objects){
                if (object instanceof Movable){
                    movableObject= (Movable) object;
                }
            }
            movableObject.move(d);
        }

        if (!currentRoom.positionIsStop(movableFinalPosition)) {
            position = movableFinalPosition;
        }

    }

    @Override
    public boolean isMovable() {
        return true;
    }

    @Override
    public boolean isSolid(){
        return true;
    }

    protected boolean beforeMove(Point2D finalPosition) {
        return true;
    }


}