package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Baba extends GameObject {

    private String direction = "r";

    // Construtor que inicializa o jogador Baba com posicao, camada e sala atual
    public Baba(Point2D position, Room currentRoom) {//adicionar como atributo rooom
        super(position, 20, currentRoom);

    }

    // Define a direcao para onde o Baba esta virado
    public void setDirection(String direction) {
        this.direction = direction;
    }

    // Devolve o nome da imagem do Baba de acordo com a sua direcao atual
    @Override
    public String getName() {
        return "baba-" + direction;
    }

    // Move o Baba na direcao indicada, trata das interacoes com os objetos na celula destino e aciona o movimento dos fantasmas
    public void move(Direction d) {
        this.direction = directionToString(d);
        Point2D babaPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D babaFinalPosition = babaPosition.plus(direction);

        //Comecamos por verificar se a posicao esta dentro da grelha pois se nao estiver nem vale a pena continuar
        if (!currentRoom.positionIsInsideGrid(babaFinalPosition)) {
            return;
        }

        List<ImageTile> objectsInThePosition = currentRoom.getObjectsInAPosition(babaFinalPosition);

        //Verifica se é um buraco abertto e caso seja mata o jogador
        if (currentRoom.positionIsHole(babaFinalPosition)) {
            if (currentRoom.positionIsOpenHole(babaFinalPosition)) {
                currentRoom.setPlayerDead("Fell into a hole");
            }
        }

        //Verifica se a posicao e considerada vitoria e caso seja coloca o atributo isWon de Room como true
        if (currentRoom.positionIsWin(babaFinalPosition)) {
            currentRoom.setWon();
        }

        //se existir uma bomba nessa posicao obtem a bomba especifica e coloca a ativa
        if (currentRoom.positionIsBomb(babaFinalPosition)) {
            Bomb bomb = null;
            for (ImageTile object : objectsInThePosition) {
                if (object instanceof Bomb) {
                    bomb = (Bomb) object;
                }
            }
            bomb.setBombIsActive();
        }

        //Se a posicao for um acido mata o jogador
        if (currentRoom.positionIsAcid(babaFinalPosition)) {
            currentRoom.setPlayerDead("Was burnt by the acid!");
        }

        //Verifica se o proximo objeto é movivel e caso seja obtem o objeto em especifico e chama a funcao move do proprio para que ele se mova
        if (currentRoom.positionIsMovable(babaFinalPosition)) {
            Movable movable = null;
            for (ImageTile object : objectsInThePosition) {
                if (object instanceof Movable) {
                    movable = (Movable) object;
                }
            }
            movable.move(d);
        }

        //Verifdica as ultrimas duas coisas que necessita para mover o baba de posicao que e se a posicao a seguir é solida e se esta dentro da grelha
        // e antes de atualizar chama o move do ghosto com a direcao oposta para que o mesmo sempre que op baba faz um movimento se mover na direcao oposta
        if (!currentRoom.positionIsStop(babaFinalPosition) && currentRoom.positionIsInsideGrid(babaFinalPosition)) {
            position = babaFinalPosition;
            currentRoom.ghostMove(d.opposite());
            currentRoom.checkGhostCollisions();
        }
    }
}
