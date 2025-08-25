package com.ronit.myapplicationsimplecalculator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText firstNumber, secondNumber;
    Button btnAdd, btnSubtract, btnMultiply, btnDivide, btnClear;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);  // Make sure this matches your XML file name

        // Link UI elements
        firstNumber = findViewById(R.id.firstNumber);
        secondNumber = findViewById(R.id.secondNumber);
        resultText = findViewById(R.id.resultText);

        btnAdd = findViewById(R.id.btnAdd);
        btnSubtract = findViewById(R.id.btnSubtract);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnDivide = findViewById(R.id.btnDivide);
        btnClear = findViewById(R.id.btnClear);

        // ADD
        btnAdd.setOnClickListener(view -> calculate("+"));

        // SUBTRACT
        btnSubtract.setOnClickListener(view -> calculate("-"));

        // MULTIPLY
        btnMultiply.setOnClickListener(view -> calculate("*"));

        // DIVIDE
        btnDivide.setOnClickListener(view -> calculate("/"));

        // CLEAR
        btnClear.setOnClickListener(view -> {
            firstNumber.setText("");
            secondNumber.setText("");
            resultText.setText("Result");
            Toast.makeText(this, "Cleared", Toast.LENGTH_SHORT).show();
        });
    }

    private void calculate(String operator) {
        String input1 = firstNumber.getText().toString().trim();
        String input2 = secondNumber.getText().toString().trim();

        if (input1.isEmpty() || input2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double num1 = Double.parseDouble(input1);
            double num2 = Double.parseDouble(input2);
            double result = 0;

            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;

                case "-":
                    result = num1 - num2;
                    break;

                case "*":
                    result = num1 * num2;
                    break;

                case "/":
                    if (num2 == 0) {
                        Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            resultText.setText("Result: " + result);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
        }
    }
}
