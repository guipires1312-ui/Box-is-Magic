package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Bomb extends MovableObject{

    private int bombCount=10;
    private boolean bombIsActive=false;

    public Bomb(Point2D position, Room currentRoom){
        super(position, currentRoom, 2);
    }


    @Override
    public String getName(){
        return "bomb";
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