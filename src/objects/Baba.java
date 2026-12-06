package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Baba extends GameObject {

    private String direction = "r";


    public Baba(Point2D position, Room currentRoom) {//adicionar como atributo rooom
        super(position, 20, currentRoom);

    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    @Override
    public String getName() {
        return "baba-" + direction;
    }

    public void move(Direction d) {
        this.direction = directionToString(d);
        Point2D babaPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D babaFinalPosition = babaPosition.plus(direction);
        List<ImageTile> objectsInThePosition = currentRoom.getObjectsInAPosition(babaFinalPosition);

        if(currentRoom.positionIsHole(babaFinalPosition)){
            if(currentRoom.positionIsOpenHole(babaFinalPosition)){
                currentRoom.setPlayerDead("Felt into a hole");
            }
        }

        if (currentRoom.positionIsWin(babaFinalPosition)) {
            currentRoom.setWon();
        }

        if(currentRoom.positionIsBomb(babaFinalPosition)){
            Bomb bomb=null;
            for(ImageTile object : objectsInThePosition){
                if(object instanceof Bomb){
                    bomb=(Bomb) object;
                }
            }
            bomb.setBombIsActive();
        }

        if(currentRoom.positionIsAcid(babaFinalPosition)){
            currentRoom.setPlayerDead("Was burnt by the acid!");
        }

        if (currentRoom.positionIsMovable(babaFinalPosition)) {
            Movable movable = null;
            for (ImageTile object : objectsInThePosition) {
                if (object instanceof Movable) {
                    movable = (Movable) object;
                }
            }
                movable.move(d);
        }

        if (!currentRoom.positionIsStop(babaFinalPosition) && currentRoom.positionIsInsideGrid(babaFinalPosition)) {
            currentRoom.ghostMove(d.opposite());
            position = babaFinalPosition;
            for (ImageTile object : currentRoom.getObjectsInAPosition(position)) {
                if (object instanceof Ghost) {
                    currentRoom.setPlayerDead("Ghost killed baba");
                }
            }
        }
    }
}
