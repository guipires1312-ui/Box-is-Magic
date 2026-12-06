package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Box extends MovableObject {

    // Construtor que inicializa a caixa com posicao, sala atual e camada
    public Box(Point2D position, Room currentRoom) {
        super(position, currentRoom, 2);
    }

    // Devolve o nome da imagem da caixa
    public String getName() {
        return "box";
    }


    // Indica se a caixa pode ser movida (falso se estiver num buraco, caso contrario depende da regra BOX IS MOVE)
    @Override
    public boolean isMovable() {
        if(currentRoom.positionIsHole(this.getPosition())){
            return false;
        }
        return currentRoom.isBoxMove();
    }

    // Indica se a caixa bloqueia a passagem de acordo com a regra BOX IS STOP
    @Override
    public boolean isSolid(){
        return currentRoom.isBoxStop();
    }
}