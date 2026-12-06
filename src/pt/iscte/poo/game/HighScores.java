package pt.iscte.poo.game;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class HighScores {

    private static final String FILE_NAME = "highscores.txt";
    private static final int MAX_SCORES = 10;

    private List<Score> scores = new ArrayList<>();

    // Construtor que inicializa a lista de pontuacoes e carrega os dados do ficheiro
    public HighScores() {
        load();
    }

    // Carrega e ordena as pontuacoes guardadas no ficheiro de texto
    private void load() {
        File f = new File(FILE_NAME);
        if (!f.exists()) {
            return;
        }
        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                try {
                    scores.add(Score.fromFileLine(line));
                } catch (InvalidScoreException e) {
                    System.out.println("invalido");
                }
            }
        } catch (IOException e) {
            System.out.println("Erro");
        }
        Collections.sort(scores);
    }

    // Cria e adiciona uma nova pontuacao a lista atraves do nome, tempo e movimentos
    public void add(String name, int seconds, int moves) {
        add(new Score(name, seconds, moves));
    }

    // Adiciona uma pontuacao a lista, ordena, limita ao top 10 e guarda no ficheiro
    private void add(Score s) {
        scores.add(s);
        Collections.sort(scores);
        if (scores.size() > MAX_SCORES) {
            scores = new ArrayList<>(scores.subList(0, MAX_SCORES));
        }
        save();
    }

    // Guarda a lista atual de pontuacoes no ficheiro de texto
    private void save() {
        try (PrintWriter pw = new PrintWriter(FILE_NAME)) {
            for (Score s : scores) {
                pw.println(s.toFileLine());
            }
        } catch (IOException e) {
            System.out.println("Erro ao guardar highscores: " + e.getMessage());
        }
    }

    // Devolve uma string formatada com o top 10 das melhores pontuacoes
    public String toDisplayString() {
        StringBuilder sb = new StringBuilder("TOP 10\n\n");
        int pos = 1;
        for (Score s : scores) {
            sb.append(pos + ". " + s.getName()
                    + " - " + s.getSeconds() + " s"
                    + " - " + s.getMoves() + " mov"
                    + " (" + s.getPoints() + " pts)\n");
            pos++;
        }
        return sb.toString();
    }
}