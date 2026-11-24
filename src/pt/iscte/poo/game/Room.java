package pt.iscte.poo.game;

import java.util.Scanner;

import objects.*;
import pt.iscte.poo.gui.ImageGUI;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

import static pt.iscte.poo.utils.Direction.*;

public class Room {

    private List<ImageTile> objects;
    private String roomName;
    private Baba player;
    private boolean boxIsWin;

    public Room() {
        objects = new ArrayList<>();
    }

    private void setName(String name) {
        roomName = name;
    }

    public String getName() {
        return roomName;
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
                        Baba baba = new Baba(position);
                        r.addObject(baba);
                        if (lineSplit.length > 3) {
                            baba.setDirection(lineSplit[3]);
                        }
                        r.player = baba;
                        break;
                    case "rock":
                        r.addObject(new Rock(position));
                        break;
                    case "bomb":
                        r.addObject(new Bomb(position));
                        break;
                    case "box":
                        r.addObject(new Box(position));
                        break;
                    case "flag":
                        r.addObject(new Flag(position));
                        break;
                    case "wordBox":
                        r.addObject(new WordBox(position));
                        break;
                    case "wordIs":
                        r.addObject(new WordIs(position));
                        break;
                    case "wordWin":
                        r.addObject(new WordWin(position));
                        break;
                    case "wordMove":
                        r.addObject(new WordMove(position));
                        break;
                    case "wordStop":
                        r.addObject(new WordStop(position));
                        break;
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
            if (object instanceof Solid) {
                return true;
            }
        }
        return false;
    }

    public boolean positionIsMovable(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);
        for (ImageTile object : objects) {
            if (object instanceof Movable) {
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

            if(object instanceof Box && this.boxIsWin){
                return true;
            }
        }
        return false;
    }

    public void checkRules() {
        boxIsWin = false;

        for (ImageTile object : objects) {
            if (object instanceof WordIs) {
                WordIs is = (WordIs) object;

                Point2D leftPos = is.getPosition().plus(LEFT.asVector());
                Point2D rightPos = is.getPosition().plus(RIGHT.asVector());
                Point2D upPos = is.getPosition().plus(UP.asVector());
                Point2D downPos = is.getPosition().plus(DOWN.asVector());

                if (hasWordBox(leftPos) && hasWordWin(rightPos) || hasWordBox(upPos) && hasWordWin(downPos)) {
                    boxIsWin = true;
                }
            }
        }
    }

    public boolean hasWordBox(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);

        for (ImageTile object : objects) {
            if (object instanceof WordBox) {
                return true;
            }
        }
        return false;
    }

    public boolean hasWordWin(Point2D position) {
        List<ImageTile> objects = getObjectsInAPosition(position);;

        for (ImageTile object : objects) {
            if (object instanceof WordWin) {
                return true;
            }
        }
        return false;
    }

}