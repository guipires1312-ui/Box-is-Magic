package objects;

import pt.iscte.poo.utils.Point2D;

public class Grass extends GameObject{
    public Grass(Point2D position){
        super(position, 2);
    }

    public String getName(){
        return "grass";
    }
}