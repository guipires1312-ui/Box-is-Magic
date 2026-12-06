package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Rock extends MovableObject{
    public Rock(Point2D position, Room currentRoom) {
        super(position, currentRoom, 2);
    }

    public String getName() {
        return "rock";
    }

    //so devolve true se a posicao nao for um acido caso seja remove a pedra
    @Override
    public boolean beforeMove(Point2D finalPosition) {

        if(currentRoom.positionIsAcid(finalPosition)){
            currentRoom.removeObject(this);
            return false;
        }
        return true;
    }
}