package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Word extends GameObject implements Movable, Solid{

    private WordList word;

    public enum WordList{
        IS("word-is"), BOX("word-box"), MOVE("word-move"), WIN("word-win"), STOP("word-stop");

        final private String name;

        private WordList(String name){
            this.name=name;
        }

        public String getName(){
            return name;
        }

    }

    public Word(Point2D position, WordList word, Room currentRoom){
        super(position , 1, currentRoom);
        this.word=word;
    }

    public WordList getWord(){
        return this.word;
    }

    @Override
    public String getName(){
        return word.getName();
    }

    @Override
    public void move(Direction d) {
        Point2D wordPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D wordFinalPosition = wordPosition.plus(direction);

        if( currentRoom.positionIsMovable(wordFinalPosition)){
            List<ImageTile> objects = currentRoom.getObjectsInAPosition(wordFinalPosition);
            Movable word=null;
            for(ImageTile object : objects){
                if (object instanceof Movable){
                    word= (Movable) object;
                }
            }
            word.move(d);
        }

        if (!currentRoom.positionIsStop(wordFinalPosition)) {
            position = wordFinalPosition;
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