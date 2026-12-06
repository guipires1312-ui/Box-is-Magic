package pt.iscte.poo.game;

import java.util.Scanner;

import objects.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

import static objects.Word.WordList.*;
import static pt.iscte.poo.utils.Direction.*;

public class Room {

    private List<ImageTile> objects;
    private String roomName;
    private Baba player;
    private boolean boxIsWin;
    private boolean boxIsMove;
    private boolean boxIsStop;
    private boolean isWon = false;
    private boolean isPlayerDead = false;
    private int width;
    private int height;
    private String deathReason;

    public Room() {
        objects = new ArrayList<>();
    }

    //A partir daqui até a linha 91 todos os metodos sao getters, dai nao vi necessidade de comentar um a um
    public String getDeathReason() {
        return deathReason;
    }

    public String getName() {
        return roomName;
    }

    public int getRoomNumber() {
        String nameWithoutTXT = roomName.substring(0, roomName.length() - 4);
        return Integer.parseInt(nameWithoutTXT.substring(4));
    }

    public Baba getPlayer() {
        return player;
    }

    public List<ImageTile> getObjects() {
        return objects;
    }

    public List<ImageTile> getObjectsInAPosition(Point2D position) {
        List<ImageTile> objects = this.getObjects();
        List<ImageTile> objectsAtPosition = new ArrayList<>();
        for (ImageTile object : objects) {
            if (object.getPosition().equals(position)) {
                objectsAtPosition.add(object);
            }
        }
        return objectsAtPosition;
    }

    private List<Hole> getAllHoles() {
        List<Hole> holes = new ArrayList<>();
        for (ImageTile object : this.objects) {
            if (object instanceof Hole) {
                holes.add((Hole) object);
            }
        }
        return holes;
    }

    public boolean isBoxMove() {
        return boxIsMove;
    }

    public boolean isBoxStop() {
        return boxIsStop;
    }

    public boolean isWon() {
        return isWon;
    }

    //Até aqui sao getters

    //Este metodo verifica se a posicao está dentro da grelha
    public boolean positionIsInsideGrid(Point2D p) {
        return p.getX() >= 0 && p.getX() < width && p.getY() >= 0 && p.getY() < height;
    }

    //Verfica se nesta posicao existe algum objeto que seja intransponivel
    public boolean positionIsStop(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);
        for (ImageTile object : objects) {
            if (object instanceof Solid && ((Solid) object).isSolid()) {
                return true;
            }
        }
        return false;
    }

    //Verifica se existe algum objeto que seja movivel
    public boolean positionIsMovable(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);
        for (ImageTile object : objects) {
            if (object instanceof Movable && ((Movable) object).isMovable()) {
                return true;
            }
        }
        return false;
    }

    //Verifica se nesta posicao existe uma bandeira ou se a regra boxiswin esta ativa e se é uma box
    public boolean positionIsWin(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);
        for (ImageTile object : objects) {
            if (object instanceof Win) {
                return true;
            }

            if (object instanceof Box && this.boxIsWin) {
                return true;
            }
        }
        return false;
    }

    //Verifica apena se a posicao é um objeto Hole
    public boolean positionIsHole(Point2D holePos) {
        List<ImageTile> objectsInPos = this.getObjectsInAPosition(holePos);

        for (ImageTile object : objectsInPos) {
            if (object instanceof Hole) {
                return true;
            }
        }
        return false;
    }

    //Verifica se a posicao é um acido
    public boolean positionIsAcid(Point2D position) {
        List<ImageTile> objectsInPos = this.getObjectsInAPosition(position);

        for (ImageTile object : objectsInPos) {
            if (object instanceof Acid) {
                return true;
            }
        }
        return false;
    }

    //Verifica se a posicao é um buraco sem uma caixa por cima
    public boolean positionIsOpenHole(Point2D holePos) {
        if (this.positionIsHole(holePos)) {
            if (this.positionIsBox(holePos)) {
                return false;
            } else {
                return true;
            }
        }
        return false;
    }

    //Verifica se na posicao existe uma caixa
    public boolean positionIsBox(Point2D boxPos) {
        List<ImageTile> objectsInPos = getObjectsInAPosition(boxPos);
        for (ImageTile object : objectsInPos) {
            if (object instanceof Box) {
                return true;
            }
        }
        return false;
    }

    //Verifica se existe a palavra passada como argumento numa certa posicao
    private boolean hasWord(Point2D position, Word.WordList type) {
        List<ImageTile> objects = getObjectsInAPosition(position);

        for (ImageTile object : objects) {
            if (object instanceof Word) {
                Word objectWord = (Word) object;
                if (objectWord.getWord() == type) {
                    return true;
                }
            }
        }
        return false;
    }

    //Verifica se esta posicao e uma bomba
    public boolean positionIsBomb(Point2D bombPos) {
        List<ImageTile> objectsInPos = getObjectsInAPosition(bombPos);
        for (ImageTile object : objectsInPos) {
            if (object instanceof Bomb) {
                return true;
            }
        }
        return false;
    }

    //Verifca se duas regras incompativeis estao ativas ao mesmo tempo e caso estejam
    // mudam o estado do jogador para morto e devolvem o estado do player(morto ou vivo)
    public boolean isPlayerDead() {
        if (boxIsStop && boxIsMove || boxIsMove && boxIsWin) {
            setPlayerDead("Two incompatible rules were active at the same time");
        }
        return this.isPlayerDead;
    }

    //Altera o atributo name do objeto room
    private void setName(String name) {
        roomName = name;
    }

    //Adiciona um objeto a lista de objetos do nivel
    public void addObject(ImageTile obj) {
        objects.add(obj);
    }

    //É a funcao que le os ficheiros de texto que definem os niveis e a partir deles criam o objeto room
    public static Room readRoom(File f) {
        Room r = new Room();
        r.setName(f.getName());

        try {
            Scanner scan = new Scanner(f);
            String firstLine = scan.nextLine().trim();
            String[] parts = firstLine.split(",");
            int width = Integer.parseInt(parts[0]);
            int height = Integer.parseInt(parts[1]);
            r.width = width;
            r.height = height;
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    r.addObject(new Dirt(new Point2D(x, y)));
                }
            }

            for (int y = 0; y < height; y++) {
                String line = scan.nextLine();
                for (int x = 0; x < width; x++) {
                    char c = line.charAt(x);
                    switch (c) {
                        case 'X':
                            r.addObject(new Wall(new Point2D(x, y)));
                            break;
                        case 'x':
                            r.addObject(new CrackedWall(new Point2D(x, y)));
                            break;
                        case 'H':
                            r.addObject(new Hole(new Point2D(x, y)));
                            break;
                        case 'g':
                            r.addObject(new Grass(new Point2D(x, y)));
                            break;
                    }
                }
            }

            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                if (line.isEmpty()) {
                    continue;
                }
                String[] lineSplit = line.split(",");
                String objectName = lineSplit[0];
                int objectCordX = Integer.parseInt(lineSplit[1]);
                int objectCordY = Integer.parseInt(lineSplit[2]);
                Point2D position = new Point2D(objectCordX, objectCordY);

                switch (objectName) {
                    case "baba":
                        Baba baba = new Baba(position, r);
                        r.addObject(baba);
                        if (lineSplit.length > 3) {
                            baba.setDirection(lineSplit[3]);
                        }
                        r.player = baba;
                        break;
                    case "rock":
                        r.addObject(new Rock(position, r));
                        break;
                    case "bomb":
                        r.addObject(new Bomb(position, r));
                        break;
                    case "box":
                        r.addObject(new Box(position, r));
                        break;
                    case "flag":
                        r.addObject(new Flag(position, r));
                        break;
                    case "wordBox":
                        r.addObject(new Word(position, BOX, r));
                        break;
                    case "wordIs":
                        r.addObject(new Word(position, IS, r));
                        break;
                    case "wordWin":
                        r.addObject(new Word(position, WIN, r));
                        break;
                    case "wordMove":
                        r.addObject(new Word(position, MOVE, r));
                        break;
                    case "wordStop":
                        r.addObject(new Word(position, STOP, r));
                        break;

                    case "acid":
                        r.addObject(new Acid(position, r));
                        break;

                    case "ghost":
                        Ghost ghost = new Ghost(position, r);
                        r.addObject(ghost);
                        if (lineSplit.length > 3) {
                            ghost.setDirection(lineSplit[3]);
                        }
                }
            }
            scan.close();
        } catch (Exception e) {
            System.out.println("O ficheiro não existe.");
        }

        r.checkRules();
        return r;
    }

    //E a funcao que verifica se alguma regra esta ativa e caso esteja muda o atributo da classe room correspondente a essa regra para true
    public void checkRules() {
        boxIsWin = false;
        boxIsStop = false;
        boxIsMove = false;

        for (ImageTile object : objects) {
            if (object instanceof Word) {
                Word is = (Word) object;
                if (is.getWord() == IS) {

                    Point2D leftPos = is.getPosition().plus(LEFT.asVector());
                    Point2D rightPos = is.getPosition().plus(RIGHT.asVector());
                    Point2D upPos = is.getPosition().plus(UP.asVector());
                    Point2D downPos = is.getPosition().plus(DOWN.asVector());

//Verifica BoxIsWin
                    if (hasWord(leftPos, BOX) && hasWord(rightPos, WIN) || hasWord(upPos, BOX) && hasWord(downPos, WIN)) {
                        boxIsWin = true;
                    }

//Verifica BoxIsMove
                    if (hasWord(leftPos, BOX) && hasWord(rightPos, MOVE) || hasWord(upPos, BOX) && hasWord(downPos, MOVE)) {
                        boxIsMove = true;
                    }
//Verifica BoxIsStop
                    if (hasWord(leftPos, BOX) && hasWord(rightPos, STOP) || hasWord(upPos, BOX) && hasWord(downPos, STOP)) {
                        boxIsStop = true;
                    }
                }
            }
        }
    }

    //Altera o estado do atributo isWon para true
    public void setWon() {
        isWon = true;
    }

    //Encarrega se apenas de chamar a funcao move da classe baba onde esta toda a logica do que acontece quando o baba se move para a posicao seguinte
    public void movePlayer(Direction d) {
        player.move(d);
    }

    //Esta funcao remove todos os objetos que devem ser removidos quando uma bomba explode
    public void explosion(Point2D bombPosition) {
        Point2D initPos = new Point2D(bombPosition.getX() - 1, bombPosition.getY() - 1);
        for (int i = initPos.getY(); i < initPos.getY() + 3; i++) {
            for (int j = initPos.getX(); j < initPos.getX() + 3; j++) {
                Point2D currentPos = new Point2D(j, i);
                List<ImageTile> objectsInPos = getObjectsInAPosition(currentPos);
                for (ImageTile object : objectsInPos) {
                    if (object.getLayer() > 0) {
                        if (object instanceof Wall) {
                            this.objects.remove(object);
                            this.objects.add(new CrackedWall(currentPos));
                        } else if (object instanceof Baba) {
                            setPlayerDead("Boom!");
                        } else {
                            this.objects.remove(object);
                        }
                    }
                }
            }
        }
        checkRules();
    }

    //Atualiza o contador das bombas ativas na sala e aciona a explosao quando chega a zero.
    public void processTickForBomb() {
        List<Bomb> bombs = new ArrayList<>();
        for (ImageTile object : this.objects) {
            if (object instanceof Bomb) {
                bombs.add((Bomb) object);
            }
        }
        for (Bomb bomb : bombs) {
            if (bomb.isActive()) {
                bomb.subBombCount();
                if (bomb.getBombCount() <= 0) {
                    this.explosion(bomb.getPosition());
                }
            }
        }
    }

    //Marca o jogador como morto e regista o motivo da morte.
    public void setPlayerDead(String reason) {
        this.deathReason = reason;
        isPlayerDead = true;
    }

    //Remove os objetos que caem em buracos abertos na sala.
    public void removeWhenHole() {
        List<Hole> holes = getAllHoles();

        for (Hole hole : holes) {
            if (positionIsOpenHole(hole.getPosition())) {
                List<ImageTile> objectsInPos = this.getObjectsInAPosition(hole.getPosition());
                for (ImageTile object : objectsInPos) {
                    if (!(object instanceof Hole || object instanceof Dirt)) {
                        this.objects.remove(object);
                    }
                }
            }
        }
    }

    //Remove um objeto da lista de objetos da sala.
    public void removeObject(Object object) {
        objects.remove(object);
    }

    //chama a funcao Move da classe ghost para todos os fantasmas da sala na direcao oposta ao movimento do jogador.
    public void ghostMove(Direction babaOppositeDir) {
        List<Ghost> ghosts = new ArrayList<>();

        for (ImageTile object : this.objects) {
            if (object instanceof Ghost) {
                ghosts.add((Ghost) object);
            }
        }

        for (Ghost ghost : ghosts) {
            ghost.move(babaOppositeDir);
        }

    }

    //Verifica se algum fantasma colidiu com o jogador ou com a bandeira, marcando o jogador como morto.
    public void checkGhostCollisions() {
        for (ImageTile obj : objects) {
            if (obj instanceof Ghost) {
                for (ImageTile target : getObjectsInAPosition(obj.getPosition())) {
                    if (target instanceof Baba || target instanceof Flag) {
                        setPlayerDead("Ghost killed baba");
                    }
                }
            }
        }
    }
}