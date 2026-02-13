package com.fgreg4.gascostperday;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextMonthlyGasBill, editTextDays;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textGasCostPerDayResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextMonthlyGasBill = findViewById(R.id.editTextMonthlyGasBill);
        editTextDays = findViewById(R.id.editTextDays);
        btnCalculate = findViewById(R.id.btnCalculateGasCostPerDay);
        btnCopy = findViewById(R.id.btnCopyGasCostPerDay);
        btnShare = findViewById(R.id.btnShareGasCostPerDay);
        btnReset = findViewById(R.id.btnResetGasCostPerDay);
        resultCard = findViewById(R.id.resultCardGasCostPerDay);
        textGasCostPerDayResult = findViewById(R.id.textGasCostPerDayResult);

        resultCard.setVisibility(View.VISIBLE);
        textGasCostPerDayResult.setText("Daily gas cost will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateGasCostPerDay();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateGasCostPerDay() {
        String billStr = editTextMonthlyGasBill.getText().toString().trim();
        String daysStr = editTextDays.getText().toString().trim();

        if (billStr.isEmpty() || daysStr.isEmpty()) {
            Toast.makeText(this, "Enter monthly bill and days.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double bill = Double.parseDouble(billStr);
            int days = Integer.parseInt(daysStr);

            if (bill <= 0 || days <= 0) {
                resultText = "Bill and days must be greater than zero.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double daily = bill / days;
                resultText = "Daily Gas Cost: " + String.format("%.2f", daily);
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textGasCostPerDayResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textGasCostPerDayResult.setText("Daily gas cost will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("GasCostPerDay Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextMonthlyGasBill.setText("");
        editTextDays.setText("");
        resultText = "";
        textGasCostPerDayResult.setText("Daily gas cost will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}