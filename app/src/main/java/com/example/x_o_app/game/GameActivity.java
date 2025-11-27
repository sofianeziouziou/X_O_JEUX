package com.example.x_o_app.game;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.x_o_app.R;
import com.example.x_o_app.Affichage.ResultsActivity;

public class GameActivity extends AppCompatActivity {

    private Button[][] buttons = new Button[3][3];
    private boolean player1Turn = true;
    private int roundCount;

    private int player1Points;
    private int player2Points;
    private int drawCount;

    private TextView textViewPlayer1;
    private TextView textViewPlayer2;
    private TextView textViewDraws;
    private TextView textViewRound;

    private int totalRounds;
    private int currentRound = 1;

    private String player1Name;
    private String player2Name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        textViewPlayer1 = findViewById(R.id.tvScoreX);
        textViewPlayer2 = findViewById(R.id.tvScoreO);
        textViewDraws = findViewById(R.id.tvNuls);
        textViewRound = findViewById(R.id.tvPartie);

        player1Name = getIntent().getStringExtra("username");
        if (player1Name == null || player1Name.isEmpty()) {
            player1Name = "Joueur 1";
        }
        player2Name = "Joueur 2";
        totalRounds = getIntent().getIntExtra("nbGames", 5);

        initButtons();
        updatePointsText();
        updateRoundText();
    }

    private void initButtons() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                String buttonID = "btn_" + i + j;
                int resID = getResources().getIdentifier(buttonID, "id", getPackageName());
                buttons[i][j] = findViewById(resID);
                buttons[i][j].setText("");
                buttons[i][j].setOnClickListener(v -> onButtonClick((Button) v));
            }
        }
    }

    private void onButtonClick(Button button) {
        if (!button.getText().toString().isEmpty()) return;

        button.setText(player1Turn ? "X" : "O");
        roundCount++;

        if (checkForWin()) {
            if (player1Turn) {
                player1Points++;
            } else {
                player2Points++;
            }
            showRoundResult((player1Turn ? player1Name : player2Name) + " gagne !");
        } else if (roundCount == 9) {
            drawCount++;
            showRoundResult("Match nul !");
        } else {
            player1Turn = !player1Turn;
        }
    }

    private boolean checkForWin() {
        String[][] field = new String[3][3];

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                field[i][j] = buttons[i][j].getText().toString();

        // Lignes
        for (int i = 0; i < 3; i++) {
            if (!field[i][0].isEmpty() && field[i][0].equals(field[i][1]) && field[i][0].equals(field[i][2]))
                return true;
        }

        // Colonnes
        for (int i = 0; i < 3; i++) {
            if (!field[0][i].isEmpty() && field[0][i].equals(field[1][i]) && field[0][i].equals(field[2][i]))
                return true;
        }

        // Diagonales
        if (!field[0][0].isEmpty() && field[0][0].equals(field[1][1]) && field[0][0].equals(field[2][2]))
            return true;
        if (!field[0][2].isEmpty() && field[0][2].equals(field[1][1]) && field[0][2].equals(field[2][0]))
            return true;

        return false;
    }

    private void showRoundResult(String message) {
        updatePointsText();
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        nextRound();
    }

    private void nextRound() {
        roundCount = 0;
        player1Turn = true;

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                buttons[i][j].setText("");

        if (currentRound < totalRounds) {
            currentRound++;
            updateRoundText();
        } else {
            showFinalResults();
        }
    }

    private void updatePointsText() {
        textViewPlayer1.setText(player1Name + ": " + player1Points);
        textViewPlayer2.setText(player2Name + ": " + player2Points);
        textViewDraws.setText("Nuls: " + drawCount);
    }

    private void updateRoundText() {
        textViewRound.setText("Partie " + currentRound + " / " + totalRounds);
    }

    private void showFinalResults() {
        String winner;

        if (player1Points > player2Points) {
            winner = player1Name;
        } else if (player2Points > player1Points) {
            winner = player2Name;
        } else {
            winner = "Égalité";
        }

        String finalResult =
                "Résultats du tournoi :\n\n" +
                        player1Name + ": " + player1Points + " victoires\n" +
                        player2Name + ": " + player2Points + " victoires\n" +
                        "Nuls: " + drawCount + "\n\n" +
                        "Gagnant : " + winner;

        Intent intent = new Intent(GameActivity.this, ResultsActivity.class);
        intent.putExtra("RESULTS", finalResult);
        intent.putExtra("PLAYER1", player1Name);
        intent.putExtra("PLAYER2", player2Name);
        intent.putExtra("SCORE1", player1Points);
        intent.putExtra("SCORE2", player2Points);
        intent.putExtra("WINNER", winner);
        startActivity(intent);
        finish();
    }
}