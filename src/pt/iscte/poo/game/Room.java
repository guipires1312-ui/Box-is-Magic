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

    private void setName(String name) {
        roomName = name;
    }

    public String getName() {
        return roomName;
    }

    public boolean isBoxMove() {
        return boxIsMove;
    }

    public boolean isBoxStop() {
        return boxIsStop;
    }

    public int getRoomNumber() {
        String nameWithoutTXT = roomName.substring(0, roomName.length() - 4);
        return Integer.parseInt(nameWithoutTXT.substring(4));
    }

    public void addObject(ImageTile obj) {
        objects.add(obj);
    }

    public List<ImageTile> getObjects() {
        return objects;
    }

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

    public Baba getPlayer() {
        return player;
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

    public boolean positionIsStop(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);
        for (ImageTile object : objects) {
            if (object instanceof Solid && ((Solid) object).isSolid()) {
                return true;
            }
        }
        return false;
    }

    public boolean positionIsMovable(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);
        for (ImageTile object : objects) {
            if (object instanceof Movable && ((Movable) object).isMovable()) {
                return true;
            }
        }
        return false;
    }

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

    public boolean positionIsHole(Point2D holePos) {
        List<ImageTile> objectsInPos = this.getObjectsInAPosition(holePos);

        for (ImageTile object : objectsInPos) {
            if (object instanceof Hole) {
                return true;
            }
        }
        return false;
    }

    public boolean positionIsAcid(Point2D position) {
        List<ImageTile> objectsInPos = this.getObjectsInAPosition(position);

        for (ImageTile object : objectsInPos) {
            if (object instanceof Acid) {
                return true;
            }
        }
        return false;
    }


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
                    if (hasWordBox(leftPos) && hasWordWin(rightPos) || hasWordBox(upPos) && hasWordWin(downPos)) {
                        boxIsWin = true;
                    }

//Verifica BoxIsMove
                    if (hasWordBox(leftPos) && hasWordMove(rightPos) || hasWordBox(upPos) && hasWordMove(downPos)) {
                        boxIsMove = true;
                    }
//Verifica BoxIsStop
                    if (hasWordBox(leftPos) && hasWordStop(rightPos) || hasWordBox(upPos) && hasWordStop(downPos)) {
                        boxIsStop = true;
                    }
                }
            }
        }
    }

    public boolean hasWordBox(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);

        for (ImageTile object : objects) {
            if (object instanceof Word) {
                Word objectWord = (Word) object;
                if (objectWord.getWord() == BOX) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hasWordWin(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);

        for (ImageTile object : objects) {
            if (object instanceof Word) {
                Word objectWord = (Word) object;
                if (objectWord.getWord() == WIN) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hasWordMove(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);

        for (ImageTile object : objects) {
            if (object instanceof Word) {
                Word objectWord = (Word) object;
                if (objectWord.getWord() == MOVE) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hasWordStop(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);

        for (ImageTile object : objects) {
            if (object instanceof Word) {
                Word objectWord = (Word) object;
                if (objectWord.getWord() == STOP) {
                    return true;
                }
            }
        }
        return false;
    }

    public void setWon() {
        isWon = true;
    }

    public boolean isWon() {
        return isWon;
    }

    public void movePlayer(Direction d) {
        player.move(d);
    }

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
    }

    public boolean positionIsBomb(Point2D bombPos) {
        List<ImageTile> objectsInPos = getObjectsInAPosition(bombPos);
        for (ImageTile object : objectsInPos) {
            if (object instanceof Bomb) {
                return true;
            }
        }
        return false;
    }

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

    public boolean isPlayerDead() {
        if (boxIsStop && boxIsMove || boxIsMove && boxIsWin) {
            setPlayerDead("Two incompatible rules were active at the same time");
        }
        return this.isPlayerDead;
    }

    public void setPlayerDead(String reason) {
        this.deathReason=reason;
        isPlayerDead = true;
    }

    public String getDeathReason(){
        return deathReason;
    }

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

    public boolean positionIsBox(Point2D boxPos) {
        List<ImageTile> objectsInPos = getObjectsInAPosition(boxPos);
        for (ImageTile object : objectsInPos) {
            if (object instanceof Box) {
                return true;
            }
        }
        return false;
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

    public void removeObject(Object object) {
        objects.remove(object);
    }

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

    public boolean positionIsInsideGrid(Point2D p) {
        return p.getX() >= 0 && p.getX() < width && p.getY() >= 0 && p.getY() < height;
    }
}