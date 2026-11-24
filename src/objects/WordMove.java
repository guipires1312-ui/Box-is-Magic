package objects;

import pt.iscte.poo.utils.Point2D;

public class WordMove extends Word{
    public WordMove(Point2D position){
        super(position);
    }

    public String getName(){
        return "word-move";
    }
}