package pt.iscte.poo.game;


public class Score implements Comparable<Score> {

    private final String name;
    private final int seconds;
    private final int moves;

    // Construtor que inicializa a pontuacao com nome, tempo em segundos e numero de movimentos
    public Score(String name, int seconds, int moves) {
        this.name = name.replace(",", " ");
        this.seconds = seconds;
        this.moves = moves;
    }

    // Calcula e devolve a pontuacao total somando os segundos e os movimentos
    public int getPoints() {
        return seconds + moves;
    }

    // Devolve o nome do jogador
    public String getName() {
        return name;
    }

    // Devolve o tempo decorrido em segundos
    public int getSeconds() {
        return seconds;
    }

    // Devolve o numero total de movimentos realizados
    public int getMoves() {
        return moves;
    }

    // Compara duas pontuacoes por ordem crescente de pontos e desempata pelo menor tempo
    @Override
    public int compareTo(Score other) {
        int c = Integer.compare(getPoints(), other.getPoints());
        if (c != 0) {
            return c;
        }
        return Integer.compare(seconds, other.seconds);
    }

    // Converte a pontuacao numa linha de texto formatada para guardar em ficheiro
    public String toFileLine() {
        return name + "," + seconds + "," + moves;
    }

    // Cria e devolve um objeto Score a partir de uma linha lida do ficheiro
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