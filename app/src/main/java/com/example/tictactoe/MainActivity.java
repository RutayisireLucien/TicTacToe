package com.example.tictactoe;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button[] cells;
    Button reset;
    TextView status;
    char[] board;
    char current;
    int moves;
    int[][] wins = {
            {0,1,2},{3,4,5},{6,7,8},
            {0,3,6},{1,4,7},{2,5,8},
            {0,4,8},{2,4,6}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        status = findViewById(R.id.statusText);
        reset = findViewById(R.id.resetBtn);
        cells = new Button[]{
                findViewById(R.id.cell_0),
                findViewById(R.id.cell_1),
                findViewById(R.id.cell_2),
                findViewById(R.id.cell_3),
                findViewById(R.id.cell_4),
                findViewById(R.id.cell_5),
                findViewById(R.id.cell_6),
                findViewById(R.id.cell_7),
                findViewById(R.id.cell_8)
        };
        View.OnClickListener listener = v -> {
            for (int i = 0; i < cells.length; i++) {
                if (v.getId() == cells[i].getId() && board[i] == ' ') {
                    board[i] = current;
                    cells[i].setText(String.valueOf(current));
                    cells[i].setEnabled(false);
                    moves++;
                    if (isWin()) {
                        status.setText(current + " wins");
                        lockBoard(false);
                    } else if (moves == 9) {
                        status.setText("Draw");
                        lockBoard(false);
                    } else {
                        current = current == 'X' ? 'O' : 'X';
                        status.setText(current + " to move");
                    }
                    break;
                }
            }
        };
        for (Button b : cells) b.setOnClickListener(listener);
        reset.setOnClickListener(v -> resetGame());
        resetGame();
        LinearLayout grid = findViewById(R.id.gridLayout);
        grid.post(() -> {
            int width = grid.getWidth();
            grid.getLayoutParams().height = width;
            grid.requestLayout();
        });

    }

    boolean isWin() {
        for (int[] w : wins) {
            if (board[w[0]] != ' ' && board[w[0]] == board[w[1]] && board[w[1]] == board[w[2]]) return true;
        }
        return false;
    }

    void lockBoard(boolean enabled) {
        for (Button b : cells) b.setEnabled(enabled && b.getText().length() == 0);
    }

    void resetGame() {
        board = new char[]{' ',' ',' ',' ',' ',' ',' ',' ',' '};
        for (Button b : cells) {
            b.setText("");
            b.setEnabled(true);
        }
        current = 'X';
        moves = 0;
        status.setText("X to move");
    }
}
