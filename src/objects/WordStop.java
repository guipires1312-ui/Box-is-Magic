package objects;

import pt.iscte.poo.utils.Point2D;

public class WordStop extends Word{
    public WordStop(Point2D position){
        super(position);
    }

    public String getName(){
        return "wordStop";
    }
}