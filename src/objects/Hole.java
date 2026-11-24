package objects;

import pt.iscte.poo.utils.Point2D;

public class Hole extends GameObject{

    public Hole(Point2D position){
        super(position, 1);
    }

    @Override
    public String getName(){
        return "hole";
    }


}
