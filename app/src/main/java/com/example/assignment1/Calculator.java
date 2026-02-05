package com.example.assignment1;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private List<String> values;
    private StringBuilder history;
    private boolean advancedMode;

    public Calculator() {
        this.values = new ArrayList<>();
        this.history = new StringBuilder();
        this.advancedMode = false;
    }

    public void push(String value) {
        values.add(value);
    }

    public int calculate() {
        if (values.isEmpty()) {
            return 0;
        }

        try {
            int result = Integer.parseInt(values.get(0));

            for (int i = 1; i < values.size(); i += 2) {
                if (i + 1 < values.size()) {
                    String operator = values.get(i);
                    int operand = Integer.parseInt(values.get(i + 1));

                    switch (operator) {
                        case "+":
                            result = result + operand;
                            break;
                        case "-":
                            result = result - operand;
                            break;
                        case "*":
                            result = result * operand;
                            break;
                        case "/":
                            if (operand != 0) {
                                result = result / operand;
                            }
                            break;
                    }
                }
            }

            return result;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public String getDisplay() {
        StringBuilder display = new StringBuilder();
        for (String value : values) {
            display.append(value);
        }
        return display.toString();
    }

    public void clear() {
        values.clear();
    }

    public void addToHistory(String expression) {
        if (advancedMode) {
            history.append(expression).append("\n");
        }
    }

    public String getHistory() {
        return history.toString();
    }

    public void clearHistory() {
        history = new StringBuilder();
    }

    public void setAdvancedMode(boolean advanced) {
        this.advancedMode = advanced;
    }

    public boolean isAdvancedMode() {
        return advancedMode;
    }

    public List<String> getValues() {
        return new ArrayList<>(values);
    }
}
