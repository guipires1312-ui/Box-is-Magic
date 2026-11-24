package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Box extends GameObject implements Solid, Movable {
    public Box(Point2D position) {
        super(position, 1);
    }

    public String getName() {
        return "box";
    }

    @Override
    public void move(Direction d) {
        Point2D boxPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D boxFinalPosition = boxPosition.plus(direction);

        if( GameEngine.getInstance().getCurrentRoom().positionIsMovable(boxFinalPosition)){
            List<ImageTile> objects = GameEngine.getInstance().getCurrentRoom().getObjectsInAPosition(boxFinalPosition);
            Movable movable=null;
            for(ImageTile object : objects){
                if (object instanceof Movable){
                    movable= (Movable) object;
                }
            }
            movable.move(d);
        }

        if (!GameEngine.getInstance().getCurrentRoom().positionIsStop(boxFinalPosition)) {
            position = boxFinalPosition;
        }
    }



}