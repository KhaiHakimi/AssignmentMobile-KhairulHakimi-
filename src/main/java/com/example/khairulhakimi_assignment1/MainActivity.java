package com.example.khairulhakimi_assignment1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText vehiclePriceEditText, downpaymentEditText, loanPeriodEditText, interestRateEditText;
    private Button calculateButton;
    private TextView loanAmountResult, totalInterestResult, totalPaymentResult, monthlyPaymentResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        vehiclePriceEditText = findViewById(R.id.Vehicle_price);
        downpaymentEditText = findViewById(R.id.Downpayment_price);
        loanPeriodEditText = findViewById(R.id.Loan_period);
        interestRateEditText = findViewById(R.id.Interest_rate);
        calculateButton = findViewById(R.id.Calculate_button);
        loanAmountResult = findViewById(R.id.Loan_amount_result);
        totalInterestResult = findViewById(R.id.Total_interest_result);
        totalPaymentResult = findViewById(R.id.Total_payment_result);
        monthlyPaymentResult = findViewById(R.id.Monthly_payment_result);

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLoan();
            }
        });

        ImageView backButton = findViewById(R.id.back_button_main);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void calculateLoan() {
        String vehiclePriceStr = vehiclePriceEditText.getText().toString();
        String downpaymentStr = downpaymentEditText.getText().toString();
        String loanPeriodStr = loanPeriodEditText.getText().toString();
        String interestRateStr = interestRateEditText.getText().toString();

        if (vehiclePriceStr.isEmpty() || downpaymentStr.isEmpty() || loanPeriodStr.isEmpty() || interestRateStr.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double vehiclePrice = Double.parseDouble(vehiclePriceStr);
            double downpayment = Double.parseDouble(downpaymentStr);
            int loanPeriodYears = Integer.parseInt(loanPeriodStr);
            double interestRate = Double.parseDouble(interestRateStr);

            double loanAmount = vehiclePrice - downpayment;
            double totalInterest = loanAmount * (interestRate / 100) * loanPeriodYears;
            double totalPayment = loanAmount + totalInterest;
            double monthlyPayment = totalPayment / (loanPeriodYears * 12);

            monthlyPaymentResult.setText(String.format("%.2f", monthlyPayment));
            totalInterestResult.setText(String.format("%.2f", totalInterest));
            loanAmountResult.setText(String.format("%.2f", loanAmount));
            totalPaymentResult.setText(String.format("%.2f", totalPayment));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
        }
    }
}