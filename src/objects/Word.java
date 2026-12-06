package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

import java.util.List;

public class Word extends GameObject implements Movable, Solid{

    private WordList word;

    // Construtor do enumerado que associa o nome da imagem a cada palavra
    public enum WordList{
        IS("word-is"), BOX("word-box"), MOVE("word-move"), WIN("word-win"), STOP("word-stop");

        final private String name;

        // Construtor do enumerado que associa o nome da imagem a cada palavra
        private WordList(String name){
            this.name=name;
        }

        // Devolve o nome da imagem correspondente a palavra
        public String getName(){
            return name;
        }

    }

    // Construtor que inicializa o bloco de palavra com posicao, camada, tipo de palavra e sala atual
    public Word(Point2D position, WordList word, Room currentRoom){
        super(position , 2, currentRoom);
        this.word=word;
    }

    // Devolve o tipo de palavra representado por este objeto
    public WordList getWord(){
        return this.word;
    }

    // Devolve o nome da imagem da palavra
    @Override
    public String getName(){
        return word.getName();
    }

    // Move a palavra na direcao indicada caso a posicao de destino nao esteja bloqueada
    @Override
    public void move(Direction d) {
        Point2D wordPosition = this.getPosition();
        Vector2D direction = d.asVector();
        Point2D wordFinalPosition = wordPosition.plus(direction);

        if (!currentRoom.positionIsStop(wordFinalPosition)) {
            position = wordFinalPosition;
        }
    }

    // Indica se a palavra pode ser movida (verdadeiro por defeito)
    @Override
    public boolean isMovable(){
        return true;
    }

    // Indica se a palavra bloqueia a passagem (verdadeiro por defeito)
    @Override
    public boolean isSolid(){
        return true;
    }



}