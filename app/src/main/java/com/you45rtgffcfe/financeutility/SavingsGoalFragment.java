package com.you45rtgffcfe.financeutility;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;

public class SavingsGoalFragment extends Fragment {

    private EditText targetAmount, initialAmount, monthlyContribution, interestRate;
    private Button calculateButton;
    private MaterialCardView resultCard;
    private TextView resultText;
    private ImageButton copyButton, shareButton, resetButton;
    private String resultString;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_savings_goal, container, false);

        targetAmount = view.findViewById(R.id.target_amount);
        initialAmount = view.findViewById(R.id.initial_amount);
        monthlyContribution = view.findViewById(R.id.monthly_contribution);
        interestRate = view.findViewById(R.id.interest_rate);
        calculateButton = view.findViewById(R.id.calculate_button);
        resultCard = view.findViewById(R.id.result_card);
        resultText = view.findViewById(R.id.result_text);
        copyButton = view.findViewById(R.id.copy_button);
        shareButton = view.findViewById(R.id.share_button);
        resetButton = view.findViewById(R.id.reset_button);

        calculateButton.setOnClickListener(v -> {
            animateButton(v);
            calculateResult();
        });

        copyButton.setOnClickListener(v -> {
            animateButton(v);
            copyResult();
        });

        shareButton.setOnClickListener(v -> {
            animateButton(v);
            shareResult();
        });

        resetButton.setOnClickListener(v -> {
            animateButton(v);
            resetFields();
        });

        return view;
    }

    private void calculateResult() {
        try {
            double target = Double.parseDouble(targetAmount.getText().toString());
            double initial = Double.parseDouble(initialAmount.getText().toString());
            double monthly = Double.parseDouble(monthlyContribution.getText().toString());
            double rate = Double.parseDouble(interestRate.getText().toString());

            double monthlyRate = rate / 100 / 12;
            int months = 0;
            double balance = initial;

            if (monthly <= 0) {
                resultString = "Monthly contribution must be positive.";
            } else {
                while (balance < target) {
                    balance += monthly;
                    balance += balance * monthlyRate;
                    months++;
                }
                int years = months / 12;
                int remainingMonths = months % 12;
                resultString = String.format("It will take you %d years and %d months to reach your goal.", years, remainingMonths);
            }
        } catch (NumberFormatException e) {
            resultString = "Please enter valid numbers.";
        }

        resultText.setText(resultString);
        showResultCardWithAnimation();
    }

    private void copyResult() {
        ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Result", resultString);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(getContext(), "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultString);
        startActivity(Intent.createChooser(intent, "Share Result"));
    }

    private void resetFields() {
        targetAmount.setText("");
        initialAmount.setText("");
        monthlyContribution.setText("");
        interestRate.setText("");
        resultCard.setVisibility(View.GONE);
    }

    private void showResultCardWithAnimation() {
        resultCard.setVisibility(View.VISIBLE);
        resultCard.setAlpha(0f);
        resultCard.setTranslationY(120f);

        resultCard.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(400)
                .start();
    }

    private void animateButton(View v) {
        v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80)
                .withEndAction(() ->
                        v.animate().scaleX(1f).scaleY(1f).setDuration(80));
    }
}
