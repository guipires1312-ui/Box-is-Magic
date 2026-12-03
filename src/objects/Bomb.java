package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Bomb extends GameObject implements Solid, Movable{

    private int bombCount=10;
    private boolean bombIsActive=false;

    public Bomb(Point2D position, Room currentRoom){
        super(position, 2, currentRoom);
    }


    public String getName(){
        return "bomb";
    }

    @Override
    public boolean isMovable(){
        return true;
    }

    @Override
    public boolean isSolid(){
        return true;
    }

    @Override
    public void move(Direction d) {
        Point2D bombPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D bombFinalPosition = bombPosition.plus(direction);

        if( currentRoom.positionIsMovable(bombFinalPosition)){
            List<ImageTile> objects = currentRoom.getObjectsInAPosition(bombFinalPosition);
            Movable bomb=null;
            for(ImageTile object : objects){
                if (object instanceof Movable){
                    bomb= (Movable) object;
                }
            }
            bomb.move(d);
        }

        if (!currentRoom.positionIsStop(bombFinalPosition)) {
            position = bombFinalPosition;
        }
    }

    public void setBombIsActive(){
        this.bombIsActive=true;
    }

    public boolean isActive(){
        return bombIsActive;
    }

    public void subBombCount(){
        bombCount--;
    }

    public int getBombCount(){
        return bombCount;
    }


}