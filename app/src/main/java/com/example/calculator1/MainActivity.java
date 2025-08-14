package com.example.calculator1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText editText;
    String currentInput = "";
    double firstNumber = 0;
    String operator = "";
    boolean isOperatorClicked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editText);

        int[] numberIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        // Number buttons
        View.OnClickListener numberListener = v -> {
            Button b = (Button) v;
            currentInput += b.getText().toString();
            editText.setText(currentInput);
        };
        for (int id : numberIds) {
            findViewById(id).setOnClickListener(numberListener);
        }

        // Decimal point
        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (!currentInput.contains(".")) {
                if (currentInput.isEmpty()) {
                    currentInput = "0.";
                } else {
                    currentInput += ".";
                }
                editText.setText(currentInput);
            }
        });

        // Operators
        findViewById(R.id.btnAdd).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> setOperator("/"));

        // Percentage
        findViewById(R.id.btnPercent).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double num = Double.parseDouble(currentInput);
                num = num / 100;
                currentInput = String.valueOf(num);
                editText.setText(currentInput);
            }
        });

        // Plus/Minus
        findViewById(R.id.btnPlusMinus).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                if (currentInput.startsWith("-")) {
                    currentInput = currentInput.substring(1);
                } else {
                    currentInput = "-" + currentInput;
                }
                editText.setText(currentInput);
            }
        });

        // Backspace
        findViewById(R.id.btnBack).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                editText.setText(currentInput);
            }
        });

        // Equals
        findViewById(R.id.btnEq).setOnClickListener(v -> {
            if (!currentInput.isEmpty() && !operator.isEmpty()) {
                double secondNumber = Double.parseDouble(currentInput);
                double result = 0;

                switch (operator) {
                    case "+": result = firstNumber + secondNumber; break;
                    case "-": result = firstNumber - secondNumber; break;
                    case "*": result = firstNumber * secondNumber; break;
                    case "/":
                        if (secondNumber != 0) {
                            result = firstNumber / secondNumber;
                        } else {
                            editText.setText("Error");
                            return;
                        }
                        break;
                }

                currentInput = String.valueOf(result);
                editText.setText(currentInput);
                operator = "";
                isOperatorClicked = false;
            }
        });

        // All Clear
        findViewById(R.id.btnAC).setOnClickListener(v -> {
            currentInput = "";
            firstNumber = 0;
            operator = "";
            editText.setText("");
        });
    }

    private void setOperator(String op) {
        if (!currentInput.isEmpty()) {
            firstNumber = Double.parseDouble(currentInput);
            operator = op;
            currentInput = "";
            isOperatorClicked = true;
        }
    }
}
