package com.example.x_o_app.Affichage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.x_o_app.Donnee.DataManager;
import com.example.x_o_app.Main.HomeActivity;
import com.example.x_o_app.R;

public class ResultsActivity extends AppCompatActivity {

    private TextView tvFinal;
    private Button btnSave, btnHome;
    private DataManager dataManager;

    private String player1;
    private String player2;
    private int score1;
    private int score2;
    private String winner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvFinal = findViewById(R.id.tvFinal);
        btnSave = findViewById(R.id.btnSave);
        btnHome = findViewById(R.id.btnHome);
        dataManager = new DataManager(this);

        Intent intent = getIntent();

        // Récupérer les données du tournoi
        player1 = intent.getStringExtra("PLAYER1");
        player2 = intent.getStringExtra("PLAYER2");
        score1 = intent.getIntExtra("SCORE1", 0);
        score2 = intent.getIntExtra("SCORE2", 0);
        winner = intent.getStringExtra("WINNER");

        // Afficher les résultats
        String result = intent.getStringExtra("RESULTS");
        if (result != null && !result.isEmpty()) {
            tvFinal.setText(result);
        } else {
            tvFinal.setText("Aucun résultat disponible !");
        }

        // Bouton Sauvegarder
        btnSave.setOnClickListener(v -> {
            if (player1 != null && player2 != null && winner != null) {
                boolean saved = dataManager.saveTournament(player1, player2, score1, score2, winner);
                if (saved) {
                    Toast.makeText(this, "Tournoi sauvegardé avec succès !", Toast.LENGTH_SHORT).show();
                    btnSave.setEnabled(false);
                    btnSave.setText("Déjà sauvegardé");
                } else {
                    Toast.makeText(this, "Erreur lors de la sauvegarde", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Données invalides", Toast.LENGTH_SHORT).show();
            }
        });

        // Bouton Retour
        btnHome.setOnClickListener(v -> {
            Intent homeIntent = new Intent(ResultsActivity.this, HomeActivity.class);
            homeIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(homeIntent);
            finish();
        });
    }
}