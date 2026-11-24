package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class WordIs extends Word implements Solid, Movable{
    public WordIs(Point2D position){
        super(position);
    }

    public String getName(){
        return "word-is";
    }

    @Override
    public void move(Direction d) {
        Point2D wordIsPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D wordIsFinalPosition = wordIsPosition.plus(direction);

        if( GameEngine.getInstance().getCurrentRoom().positionIsMovable(wordIsFinalPosition)){
            List<ImageTile> objects = GameEngine.getInstance().getCurrentRoom().getObjectsInAPosition(wordIsFinalPosition);
            Movable wordIs=null;
            for(ImageTile object : objects){
                if (object instanceof Movable){
                    wordIs= (Movable) object;
                }
            }
            wordIs.move(d);
        }

        if (!GameEngine.getInstance().getCurrentRoom().positionIsStop(wordIsFinalPosition)) {
            position = wordIsFinalPosition;
        }
    }
}