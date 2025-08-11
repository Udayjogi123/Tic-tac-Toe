package com.ws.example.tictactoe;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    private static final String PLAYER_X = "X";
    private static final String PLAYER_O = "O";
    private static final String TURN_PREFIX = "Turn: Player ";
    private static final String SCORE_PREFIX_X = "Player X: ";
    private static final String SCORE_PREFIX_O = "Player O: ";
    private Button[][] buttons = new Button[3][3];
    private TextView textStatus, textPlayerX, textPlayerO;
    private Button resetButton;
    private boolean isXTurn = true;
    private int roundCount = 0;
    private int xScore = 0, oScore = 0;
    // Colors
    private int colorX;
    private int colorO;
    private int colorPrimary;
    private int colorAccent;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initializeColors();
        initializeViews();
        setupBoard();
    }

    private void initializeColors() {
        colorX = ContextCompat.getColor(this, R.color.player_x);
        colorO = ContextCompat.getColor(this, R.color.player_o);
        colorPrimary = ContextCompat.getColor(this, R.color.primary);
        colorAccent = ContextCompat.getColor(this, R.color.accent);
    }

    private void initializeViews() {
        textStatus = findViewById(R.id.statusText);
        textPlayerX = findViewById(R.id.playerXScore);
        textPlayerO = findViewById(R.id.playerOScore);
        resetButton = findViewById(R.id.resetButton);

        textStatus.setTextColor(colorPrimary);
        textPlayerX.setTextColor(colorX);
        textPlayerO.setTextColor(colorO);
        resetButton.setBackgroundColor(colorAccent);

        updateScoreDisplays();
    }

    private void setupBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                String btnID = "button" + i + j;
                int resID = getResources().getIdentifier(btnID, "id", getPackageName());
                buttons[i][j] = findViewById(resID);
                buttons[i][j].setOnClickListener(this::onBoardButtonClick);
            }
        }

        resetButton.setOnClickListener(v -> resetGame());
    }

    private void onBoardButtonClick(View view) {
        Button button = (Button) view;

        if (!button.getText().toString().isEmpty()) {
            return;
        }

        if (isXTurn) {
            button.setText(PLAYER_X);
            button.setTextColor(colorX);
        } else {
            button.setText(PLAYER_O);
            button.setTextColor(colorO);
        }

        roundCount++;

        if (checkForWin()) {
            handleWin();
        } else if (roundCount == 9) {
            handleDraw();
        } else {
            switchTurn();
        }
    }

    private boolean checkForWin() {
        String[][] board = new String[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = buttons[i][j].getText().toString();
            }
        }

        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if (checkTriple(board[i][0], board[i][1], board[i][2])) return true;
            if (checkTriple(board[0][i], board[1][i], board[2][i])) return true;
        }

        // Check diagonals
        return checkTriple(board[0][0], board[1][1], board[2][2]) ||
                checkTriple(board[0][2], board[1][1], board[2][0]);
    }

    private boolean checkTriple(String a, String b, String c) {
        return !a.isEmpty() && a.equals(b) && a.equals(c);
    }

    private void handleWin() {
        if (isXTurn) {
            xScore++;
            textPlayerX.setText(SCORE_PREFIX_X + xScore);
            showMessage("Player X wins!");
        } else {
            oScore++;
            textPlayerO.setText(SCORE_PREFIX_O + oScore);
            showMessage("Player O wins!");
        }
        disableBoard();
        highlightWinningCells();
    }

    private void handleDraw() {
        showMessage("It's a draw!");
        disableBoard();
    }

    private void switchTurn() {
        isXTurn = !isXTurn;
        textStatus.setText(TURN_PREFIX + (isXTurn ? PLAYER_X : PLAYER_O));
    }

    private void disableBoard() {
        for (Button[] row : buttons) {
            for (Button button : row) {
                button.setEnabled(false);
            }
        }
    }

    private void highlightWinningCells() {
        // Implement if you want to visually highlight the winning line
        // This would require additional logic to detect which cells won
    }

    private void resetGame() {
        for (Button[] row : buttons) {
            for (Button button : row) {
                button.setText("");
                button.setEnabled(true);
                button.setBackgroundColor(Color.TRANSPARENT);
            }
        }

        roundCount = 0;
        isXTurn = true;
        textStatus.setText(TURN_PREFIX + PLAYER_X);
    }

    private void updateScoreDisplays() {
        textPlayerX.setText(SCORE_PREFIX_X + xScore);
        textPlayerO.setText(SCORE_PREFIX_O + oScore);
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        textStatus.setText(message);
    }
}