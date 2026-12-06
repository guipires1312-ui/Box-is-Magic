package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Box extends MovableObject {


    public Box(Point2D position, Room currentRoom) {
        super(position, currentRoom, 2);
    }

    public String getName() {
        return "box";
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