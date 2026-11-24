package objects;

import pt.iscte.poo.utils.Point2D;

public class Bomb extends GameObject{
    public Bomb(Point2D position){
        super(position, 1);
    }


    public String getName(){
        return "bomb";
    }
}