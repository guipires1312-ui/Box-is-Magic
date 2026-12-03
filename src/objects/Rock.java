package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Rock extends GameObject implements Solid, Movable {
    public Rock(Point2D position, Room currentRoom) {
        super(position, 2, currentRoom);
    }

    public String getName() {
        return "rock";
    }

    @Override
    public void move(Direction d) {
        Point2D rockPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D rockFinalPosition = rockPosition.plus(direction);

        if(currentRoom.positionIsAcid(rockFinalPosition)){
            currentRoom.removeObject(this);
            return;
        }

        if( currentRoom.positionIsMovable(rockFinalPosition)){
            List<ImageTile> objects = currentRoom.getObjectsInAPosition(rockFinalPosition);
            Movable rock=null;
            for(ImageTile object : objects){
                if (object instanceof Movable){
                    rock= (Movable) object;
                }
            }
            rock.move(d);
        }

        if (!currentRoom.positionIsStop(rockFinalPosition)) {
            position = rockFinalPosition;
        }
    }

    @Override
    public boolean isMovable(){
        return true;
    }

    @Override
    public boolean isSolid(){
        return true;
    }


}