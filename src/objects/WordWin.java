package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class WordWin extends Word implements Solid, Movable{
    public WordWin(Point2D position){
        super(position);
    }

    public String getName(){
        return "word-win";
    }

    @Override
    public void move(Direction d) {
        Point2D wordWinPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D wordWinFinalPosition = wordWinPosition.plus(direction);

        if( GameEngine.getInstance().getCurrentRoom().positionIsMovable(wordWinFinalPosition)){
            List<ImageTile> objects = GameEngine.getInstance().getCurrentRoom().getObjectsInAPosition(wordWinFinalPosition);
            Movable wordWin=null;
            for(ImageTile object : objects){
                if (object instanceof Movable){
                    wordWin= (Movable) object;
                }
            }
            wordWin.move(d);
        }

        if (!GameEngine.getInstance().getCurrentRoom().positionIsStop(wordWinFinalPosition)) {
            position = wordWinFinalPosition;
        }
    }
}