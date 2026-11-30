package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public class Wall extends GameObject implements Solid{

    public Wall(Point2D position){
        super(position, 1);
    }

    public String getName(){
        return "wall";
    }

    @Override
    public boolean isSolid(){
        return true;
    }

}