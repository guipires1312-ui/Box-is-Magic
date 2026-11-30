package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class GameObject implements ImageTile {

    Point2D position;
    final int layer;
    protected Room currentRoom;

    public GameObject(Point2D position,int layer, Room currentRoom){
        this.position=position;
        this.layer=layer;
        this.currentRoom=currentRoom;
    }

    public GameObject(Point2D position, int layer) {
        this.position = position;
        this.layer=layer;
    }


    public Point2D getPosition(){
        return position;
    }

    public int getLayer(){
        return layer;
    }

    public void setPosition(int x, int y){
        this.position=new Point2D(x,y);
    }

    public static String directionToString(Direction d) {
        String direction = "r";
        switch (d) {
            case UP:
                direction = "u";
                break;

            case DOWN:
                direction = "d";
                break;

            case LEFT:
                direction = "l";
                break;

            case RIGHT:
                direction = "r";
                break;
        }
        return direction;
    }

    public abstract String getName();

}