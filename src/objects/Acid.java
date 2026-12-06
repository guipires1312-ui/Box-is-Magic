package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;


public class Acid extends MovableObject {
    public Acid(Point2D position, Room room) {
        super(position, room, 2);
    }

    public String getName() {
        return "acid";
    }

}