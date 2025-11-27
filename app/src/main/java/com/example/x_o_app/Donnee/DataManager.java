// ============================================
// 1. DataManager.java - MODIFIÉ
// ============================================
package com.example.x_o_app.Donnee;

import android.content.Context;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class DataManager {

    private Context context;
    private static final String USERS_FILE = "users.csv";
    private static final String TOURNAMENTS_FILE = "tournaments.csv";

    public DataManager(Context context) {
        this.context = context;
    }

    // ------------------ AUTH ------------------
    public boolean registerUser(String username, String password) {
        if (userExists(username)) return false;
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(context.openFileOutput(USERS_FILE, Context.MODE_APPEND)))) {
            writer.write(username + "," + password);
            writer.newLine();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean loginUser(String username, String password) {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.openFileInput(USERS_FILE)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2 && parts[0].equals(username) && parts[1].equals(password)) {
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            return false;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean userExists(String username) {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.openFileInput(USERS_FILE)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 1 && parts[0].equals(username)) {
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            return false;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ------------------ TOURNAMENT ------------------
    // Sauvegarder un tournoi complet (avec gagnant)
    public boolean saveTournament(String player1, String player2, int score1, int score2, String winner) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(context.openFileOutput(TOURNAMENTS_FILE, Context.MODE_APPEND)))) {
            String date = getDateNow();
            // Format: date,player1,player2,score1,score2,winner
            writer.write(date + "," + player1 + "," + player2 + "," + score1 + "," + score2 + "," + winner);
            writer.newLine();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Récupérer le dernier tournoi
    public TournamentData getLastTournament() {
        TournamentData lastTournament = null;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.openFileInput(TOURNAMENTS_FILE)))) {
            String line, lastLine = null;
            while ((line = reader.readLine()) != null) {
                lastLine = line;
            }
            if (lastLine != null) {
                String[] parts = lastLine.split(",");
                if (parts.length == 6) {
                    lastTournament = new TournamentData(
                            parts[0], parts[1], parts[2],
                            Integer.parseInt(parts[3]),
                            Integer.parseInt(parts[4]),
                            parts[5]
                    );
                }
            }
        } catch (FileNotFoundException e) {
            return null;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lastTournament;
    }

    // Récupérer TOUS les tournois pour l'historique
    public List<TournamentData> getAllTournaments() {
        List<TournamentData> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.openFileInput(TOURNAMENTS_FILE)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    list.add(new TournamentData(
                            parts[0], parts[1], parts[2],
                            Integer.parseInt(parts[3]),
                            Integer.parseInt(parts[4]),
                            parts[5]
                    ));
                }
            }
        } catch (FileNotFoundException e) {
            // Fichier n'existe pas encore
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Effacer tous les tournois
    public boolean clearHistory() {
        return context.deleteFile(TOURNAMENTS_FILE);
    }

    // ------------------ CLASSE TOURNAMENTDATA ------------------
    public static class TournamentData {
        public String date;
        public String player1;
        public String player2;
        public int score1;
        public int score2;
        public String winner;

        public TournamentData(String date, String player1, String player2, int score1, int score2, String winner) {
            this.date = date;
            this.player1 = player1;
            this.player2 = player2;
            this.score1 = score1;
            this.score2 = score2;
            this.winner = winner;
        }


        @Override
        public String toString() {
            return "Date: " + date + "\n" +
                    "Joueurs: " + player1 + " vs " + player2 + "\n" +
                    "Score: " + score1 + " - " + score2 + "\n" +
                    "Gagnant: " + winner;
        }
    }

    // ------------------ UTILS ------------------
    private String getDateNow() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
    }
}