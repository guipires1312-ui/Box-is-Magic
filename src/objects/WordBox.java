package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class WordBox extends Word implements Solid, Movable{
    public WordBox(Point2D position){
        super(position);
    }

    public String getName(){
        return "word-box";
    }

    @Override
    public void move(Direction d) {
        Point2D wordBoxPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D wordBoxFinalPosition = wordBoxPosition.plus(direction);

        if( GameEngine.getInstance().getCurrentRoom().positionIsMovable(wordBoxFinalPosition)){
            List<ImageTile> objects = GameEngine.getInstance().getCurrentRoom().getObjectsInAPosition(wordBoxFinalPosition);
            Movable wordBox=null;
            for(ImageTile object : objects){
                if (object instanceof Movable){
                    wordBox= (Movable) object;
                }
            }
            wordBox.move(d);
        }

        if (!GameEngine.getInstance().getCurrentRoom().positionIsStop(wordBoxFinalPosition)) {
            position = wordBoxFinalPosition;
        }
    }
}