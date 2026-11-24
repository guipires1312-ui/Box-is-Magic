package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public class Dirt extends GameObject {

    private Point2D position;

    public Dirt(Point2D position) {
        super(position, 0);
    }

    @Override
    public String getName() {
        return "dirt";
    }

}
