package objects;

import pt.iscte.poo.utils.Point2D;

public class CrackedWall extends GameObject{

    public CrackedWall(Point2D position){
        super(position, 2);
    }

    @Override
    public String getName(){
        return "cracked-wall";
    }

}