package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Flag extends MovableObject implements Win{
    public Flag(Point2D position, Room currentRoom){
        super(position, currentRoom, 2);
    }

    public String getName(){
        return "flag";
    }


}