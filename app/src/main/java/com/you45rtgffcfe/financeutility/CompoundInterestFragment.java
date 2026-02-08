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

public class CompoundInterestFragment extends Fragment {

    private EditText principalAmount, interestRate, timePeriod, compoundingFrequency;
    private Button calculateButton;
    private MaterialCardView resultCard;
    private TextView resultText;
    private ImageButton copyButton, shareButton, resetButton;
    private String resultString;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_compound_interest, container, false);

        principalAmount = view.findViewById(R.id.principal_amount);
        interestRate = view.findViewById(R.id.interest_rate);
        timePeriod = view.findViewById(R.id.time_period);
        compoundingFrequency = view.findViewById(R.id.compounding_frequency);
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
            double principal = Double.parseDouble(principalAmount.getText().toString());
            double rate = Double.parseDouble(interestRate.getText().toString());
            double time = Double.parseDouble(timePeriod.getText().toString());
            int n = Integer.parseInt(compoundingFrequency.getText().toString());

            double amount = principal * Math.pow(1 + (rate / 100) / n, n * time);
            double compoundInterest = amount - principal;

            resultString = String.format("Principal Amount: %.2f\nCompound Interest: %.2f\nTotal Amount: %.2f", principal, compoundInterest, amount);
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
        principalAmount.setText("");
        interestRate.setText("");
        timePeriod.setText("");
        compoundingFrequency.setText("");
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
