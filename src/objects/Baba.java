package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;
import java.util.Random;

public class Baba extends GameObject {

    private String direction = "r";

    public Baba(Point2D position) {
        super(position, 2);
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    @Override
    public String getName() {
        return "baba-" + direction;
    }

    public void move(Direction d) {
        this.direction=directionToString(d);
        Point2D babaPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D babaFinalPosition = babaPosition.plus(direction);

        if(GameEngine.getInstance().getCurrentRoom().positionIsWin(babaFinalPosition)){
            GameEngine.getInstance().setCurrentRoom();
        }

        if(GameEngine.getInstance().getCurrentRoom().positionIsMovable(babaFinalPosition) ){
            List<ImageTile> objects = GameEngine.getInstance().getCurrentRoom().getObjectsInAPosition(babaFinalPosition);
            Movable movable=null;
            for(ImageTile object : objects){
                if (object instanceof Movable){
                    movable= (Movable) object;
                }
            }
            movable.move(d);
        }

        if (!GameEngine.getInstance().getCurrentRoom().positionIsStop(babaFinalPosition)) {
            position = babaFinalPosition;
        }


    }
}
