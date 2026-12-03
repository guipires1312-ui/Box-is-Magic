package pt.iscte.poo.game;


public class Score implements Comparable<Score> {

    private final String name;
    private final int seconds;
    private final int moves;

    public Score(String name, int seconds, int moves) {
        this.name = name.replace(",", " ");
        this.seconds = seconds;
        this.moves = moves;
    }

    public int getPoints() {
        return seconds + moves;
    }

    public String getName() {
        return name;
    }

    public int getSeconds() {
        return seconds;
    }

    public int getMoves() {
        return moves;
    }

    @Override
    public int compareTo(Score other) {
        int c = Integer.compare(getPoints(), other.getPoints());
        if (c != 0) {
            return c;
        }
        return Integer.compare(seconds, other.seconds);
    }

    public String toFileLine() {
        return name + "," + seconds + "," + moves;
    }

    public static Score fromFileLine(String line) throws InvalidScoreException {
        String[] parts = line.split(",");
        if (parts.length != 3) {
            throw new InvalidScoreException("Linha invalida: " );
        }
        try {
            int seconds = Integer.parseInt(parts[1].trim());
            int moves = Integer.parseInt(parts[2].trim());
            return new Score(parts[0], seconds, moves);
        } catch (NumberFormatException e) {
            throw new InvalidScoreException("Numeros invalidos: ");
        }
    }
}