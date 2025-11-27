package com.example.x_o_app.Histourique;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.x_o_app.Donnee.DataManager;
import com.example.x_o_app.R;

import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private LinearLayout historyLayout;
    private DataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        dataManager = new DataManager(this);
        historyLayout = findViewById(R.id.historyLayout);

        loadHistory();
    }

    private void loadHistory() {
        // Récupérer tous les tournois
        List<DataManager.TournamentData> tournaments = dataManager.getAllTournaments();

        if (tournaments.isEmpty()) {
            TextView tvEmpty = new TextView(this);
            tvEmpty.setText("Aucun tournoi disponible\n\nJouez une partie et sauvegardez-la !");
            tvEmpty.setTextColor(Color.WHITE);
            tvEmpty.setTextSize(18);
            tvEmpty.setGravity(Gravity.CENTER);
            tvEmpty.setPadding(20, 40, 20, 20);
            historyLayout.addView(tvEmpty);
            return;
        }

        // Afficher chaque tournoi
        for (int i = tournaments.size() - 1; i >= 0; i--) {
            DataManager.TournamentData tournament = tournaments.get(i);

            LinearLayout cardLayout = new LinearLayout(this);
            cardLayout.setOrientation(LinearLayout.VERTICAL);
            cardLayout.setBackgroundResource(R.drawable.card_bg);
            cardLayout.setPadding(25, 25, 25, 25);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 20);
            cardLayout.setLayoutParams(params);

            // Numéro du tournoi
            TextView tvTournamentNumber = new TextView(this);
            tvTournamentNumber.setText("Tournoi #" + (tournaments.size() - i));
            tvTournamentNumber.setTextColor(Color.parseColor("#3498DB"));
            tvTournamentNumber.setTextSize(16);
            cardLayout.addView(tvTournamentNumber);

            // Date
            TextView tvDate = new TextView(this);
            tvDate.setText(tournament.date);
            tvDate.setTextColor(Color.parseColor("#AAAAAA"));
            tvDate.setTextSize(14);
            tvDate.setPadding(0, 5, 0, 15);
            cardLayout.addView(tvDate);

            // Joueurs
            TextView tvPlayers = new TextView(this);
            tvPlayers.setText(tournament.player1 + " vs " + tournament.player2);
            tvPlayers.setTextColor(Color.WHITE);
            tvPlayers.setTextSize(18);
            cardLayout.addView(tvPlayers);

            // Score
            TextView tvScore = new TextView(this);
            tvScore.setText("Score: " + tournament.score1 + " - " + tournament.score2);
            tvScore.setTextColor(Color.WHITE);
            tvScore.setTextSize(16);
            tvScore.setPadding(0, 10, 0, 15);
            cardLayout.addView(tvScore);

            // Gagnant avec icône
            TextView tvWinner = new TextView(this);
            String winnerEmoji = tournament.winner.equals("Égalité") ? "⚖️" : "🏆";
            tvWinner.setText(winnerEmoji + " Gagnant: " + tournament.winner);

            // Couleur selon le résultat
            if (tournament.winner.equals("Égalité")) {
                tvWinner.setTextColor(Color.parseColor("#FFA500")); // Orange
            } else {
                tvWinner.setTextColor(Color.parseColor("#4CAF50")); // Vert
            }

            tvWinner.setTextSize(18);
            cardLayout.addView(tvWinner);

            historyLayout.addView(cardLayout);
        }
    }
}