package com.example.x_o_app.Main;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.x_o_app.Connexion.LoginActivity;
import com.example.x_o_app.Donnee.DataManager;
import com.example.x_o_app.Histourique.HistoryActivity;
import com.example.x_o_app.R;
import com.example.x_o_app.Affichage.ResultsActivity;
import com.example.x_o_app.Regles.RulesActivity;
import com.example.x_o_app.game.GameActivity;

public class HomeActivity extends AppCompatActivity {

    private RadioGroup rgSymbol, rgNbGames, rgMode, rgAiLevel;
    private RadioButton rbX, rbO, rb5, rb10, rb15, rbLocal, rbAI, rbEasy, rbMedium, rbHard;
    private LinearLayout cardAiLevel;
    private Button btnPlay, btnRules, btnLoad, btnHistory, btnLogout;

    private DataManager dataManager;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dataManager = new DataManager(this);
        prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);

        // FIND VIEWS
        rgSymbol = findViewById(R.id.rgSymbol);
        rgNbGames = findViewById(R.id.rgNbGames);
        rgMode = findViewById(R.id.rgMode);
        rgAiLevel = findViewById(R.id.rgAiLevel);

        rbX = findViewById(R.id.rbX);
        rbO = findViewById(R.id.rbO);

        rb5 = findViewById(R.id.rb5);
        rb10 = findViewById(R.id.rb10);
        rb15 = findViewById(R.id.rb15);

        rbLocal = findViewById(R.id.rbLocal);
        rbAI = findViewById(R.id.rbAI);

        rbEasy = findViewById(R.id.rbEasy);
        rbMedium = findViewById(R.id.rbMedium);
        rbHard = findViewById(R.id.rbHard);

        cardAiLevel = findViewById(R.id.cardAiLevel);

        btnPlay = findViewById(R.id.btnPlay);
        btnRules = findViewById(R.id.btnRules);
        btnLoad = findViewById(R.id.btnLoad);
        btnHistory = findViewById(R.id.btnHistory);
        btnLogout = findViewById(R.id.btnLogout);

        // DEFAULTS
        rbX.setChecked(true);
        rb5.setChecked(true);
        rbLocal.setChecked(true);

        // SHOW IA LEVEL IF NEEDED
        rgMode.setOnCheckedChangeListener((g, id) -> {
            cardAiLevel.setVisibility(id == R.id.rbAI ? View.VISIBLE : View.GONE);
        });

        btnPlay.setOnClickListener(v -> startGame());
        btnLoad.setOnClickListener(v -> loadLastTournament());
        btnHistory.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));
        btnRules.setOnClickListener(v ->
                startActivity(new Intent(this, RulesActivity.class)));
        btnLogout.setOnClickListener(v -> logout());
    }

    private void startGame() {

        String symbol = rbX.isChecked() ? "X" : "O";

        int nbGames = rb10.isChecked() ? 10 : rb15.isChecked() ? 15 : 5;

        boolean isAI = rbAI.isChecked();

        String aiLevel = "easy";
        if (isAI) {
            if (rbMedium.isChecked()) aiLevel = "medium";
            if (rbHard.isChecked()) aiLevel = "hard";
        }

        Intent intent = new Intent(HomeActivity.this, GameActivity.class);
        intent.putExtra("playerSymbol", symbol);
        intent.putExtra("nbGames", nbGames);
        intent.putExtra("isAI", isAI);
        intent.putExtra("aiLevel", aiLevel);
        intent.putExtra("username", prefs.getString("username", "Joueur"));

        startActivity(intent);
    }

    private void loadLastTournament() {
        DataManager.TournamentData last = dataManager.getLastTournament();

        if (last == null) {
            Toast.makeText(this, "Aucun tournoi trouvé", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(HomeActivity.this, ResultsActivity.class);
        intent.putExtra("RESULTS", last.toString());
        startActivity(intent);
    }

    private void logout() {
        prefs.edit().clear().apply();
        startActivity(new Intent(HomeActivity.this, LoginActivity.class));
        finish();
    }
}
