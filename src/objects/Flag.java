package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Flag extends GameObject implements Win, Movable, Solid{
    public Flag(Point2D position){
        super(position, 1);
    }

    public String getName(){
        return "flag";
    }

    @Override
    public void move(Direction d){
        Point2D flagPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D flagFinalPosition = flagPosition.plus(direction);

        if (GameEngine.getInstance().getCurrentRoom().positionIsStop(flagFinalPosition)) {
           return;
        }
        position = flagFinalPosition;

    }
}