package com.example.assignment1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Calculator calculator;
    private TextView display;
    private TextView history;
    private Button numpadMode;
    private String lastExpression = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize calculator
        calculator = new Calculator();

        // Get references to UI elements
        display = findViewById(R.id.display);
        history = findViewById(R.id.history);
        numpadMode = findViewById(R.id.numpad_mode);

        // Set up digit buttons
        setupDigitButtons();

        // Set up operator buttons
        setupOperatorButtons();

        // Set up clear button
        findViewById(R.id.numpad_clear).setOnClickListener(v -> {
            calculator.clear();
            display.setText(getString(R.string.default_display));
            lastExpression = "";
        });

        // Set up equals button
        findViewById(R.id.numpad_equals).setOnClickListener(v -> {
            if (!calculator.getDisplay().isEmpty()) {
                int result = calculator.calculate();
                lastExpression = calculator.getDisplay() + " = " + result;
                calculator.addToHistory(lastExpression);
                display.setText(String.valueOf(result));
                calculator.clear();
                calculator.push(String.valueOf(result));
                updateHistory();
            }
        });

        // Set up mode toggle button
        numpadMode.setOnClickListener(v -> {
            boolean isAdvanced = calculator.isAdvancedMode();
            calculator.setAdvancedMode(!isAdvanced);

            if (!isAdvanced) {
                // Switch to advanced mode
                numpadMode.setText(getString(R.string.standard_mode));
                history.setVisibility(TextView.VISIBLE);
            } else {
                // Switch to standard mode
                numpadMode.setText(getString(R.string.advance_mode));
                history.setVisibility(TextView.GONE);
                calculator.clearHistory();
            }
        });
    }

    private void setupDigitButtons() {
        int[] digitButtonIds = {
                R.id.numpad_0, R.id.numpad_1, R.id.numpad_2, R.id.numpad_3,
                R.id.numpad_4, R.id.numpad_5, R.id.numpad_6, R.id.numpad_7,
                R.id.numpad_8, R.id.numpad_9
        };

        for (int id : digitButtonIds) {
            findViewById(id).setOnClickListener(v -> {
                Button button = (Button) v;
                String digit = button.getText().toString();
                calculator.push(digit);
                updateDisplay();
            });
        }
    }

    private void setupOperatorButtons() {
        findViewById(R.id.numpad_add).setOnClickListener(v -> addOperator("+"));
        findViewById(R.id.numpad_subtract).setOnClickListener(v -> addOperator("-"));
        findViewById(R.id.numpad_multiply).setOnClickListener(v -> addOperator("*"));
        findViewById(R.id.numpad_divide).setOnClickListener(v -> addOperator("/"));
    }

    private void addOperator(String operator) {
        if (!calculator.getDisplay().isEmpty()) {
            calculator.push(operator);
            updateDisplay();
        }
    }

    private void updateDisplay() {
        String currentDisplay = calculator.getDisplay();
        if (currentDisplay.isEmpty()) {
            display.setText(getString(R.string.default_display));
        } else {
            display.setText(currentDisplay);
        }
    }

    private void updateHistory() {
        if (calculator.isAdvancedMode()) {
            history.setText(calculator.getHistory());
        }
    }
}