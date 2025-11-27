package com.example.x_o_app.Histourique;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.x_o_app.Donnee.DataManager;
import com.example.x_o_app.R;

public class LastTournamentActivity extends AppCompatActivity {

    private TextView tvLastTournament;
    private DataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_last_tournament);

        tvLastTournament = findViewById(R.id.tvLastTournament);
        dataManager = new DataManager(this);

        loadLastTournament();
    }

    private void loadLastTournament() {
        try {
            DataManager.TournamentData last = dataManager.getLastTournament();

            if (last == null) {
                tvLastTournament.setText("Aucun tournoi enregistré !\n\nJouez une partie et sauvegardez le résultat.");
            } else {
                String display = "🏆 Dernier tournoi 🏆\n\n" +
                        "📅 Date : " + last.date + "\n\n" +
                        "👥 Joueurs :\n" +
                        "   • " + last.player1 + "\n" +
                        "   • " + last.player2 + "\n\n" +
                        "📊 Score :\n" +
                        "   " + last.player1 + ": " + last.score1 + " victoires\n" +
                        "   " + last.player2 + ": " + last.score2 + " victoires\n\n" +
                        "🥇 Gagnant : " + last.winner;

                tvLastTournament.setText(display);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Erreur lors de la lecture du dernier tournoi", Toast.LENGTH_SHORT).show();
            tvLastTournament.setText("Impossible d'afficher le dernier tournoi.\n\nErreur: " + e.getMessage());
        }
    }
}