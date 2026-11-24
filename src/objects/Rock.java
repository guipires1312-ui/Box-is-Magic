package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Rock extends GameObject implements Solid, Movable {
    public Rock(Point2D position) {
        super(position, 1);
    }

    public String getName() {
        return "rock";
    }

    @Override
    public void move(Direction d) {
        Point2D rockPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D rockFinalPosition = rockPosition.plus(direction);

        if( GameEngine.getInstance().getCurrentRoom().positionIsMovable(rockFinalPosition)){
            List<ImageTile> objects = GameEngine.getInstance().getCurrentRoom().getObjectsInAPosition(rockFinalPosition);
            Movable rock=null;
            for(ImageTile object : objects){
                if (object instanceof Movable){
                    rock= (Movable) object;
                }
            }
            rock.move(d);
        }



        if (!GameEngine.getInstance().getCurrentRoom().positionIsStop(rockFinalPosition)) {
            position = rockFinalPosition;
        }
    }
}