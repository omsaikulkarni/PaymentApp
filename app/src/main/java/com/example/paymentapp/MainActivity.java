package com.example.paymentapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView ivGPay, ivPhonePe, ivFamPay, ivAai, ivBaba;
    EditText etAmount;
    String selectedPerson = "";
    String upiId = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ivGPay = findViewById(R.id.ivGPay);
        ivPhonePe = findViewById(R.id.ivPhonePe);
        ivFamPay = findViewById(R.id.ivFamPay);
        ivAai = findViewById(R.id.ivAai);
        ivBaba = findViewById(R.id.ivBaba);
        etAmount = findViewById(R.id.etAmount);

        ivAai.setOnClickListener(v -> selectPerson("Aai", "9822403068@ybl", ivAai, ivBaba));
        ivBaba.setOnClickListener(v -> selectPerson("Babaa", "7588973774@ybl", ivBaba, ivAai));

        ivGPay.setOnClickListener(v -> payWith("com.google.android.apps.nbu.paisa.user"));
        ivPhonePe.setOnClickListener(v -> payWith("com.phonepe.app"));
        ivFamPay.setOnClickListener(v -> payWith("com.fampay.in"));
    }

    private void selectPerson(String name, String upi, ImageView selected, ImageView other) {
        selectedPerson = name;
        upiId = upi;
        selected.setAlpha(1f);
        other.setAlpha(0.5f);
        Toast.makeText(this, name + " selected", Toast.LENGTH_SHORT).show();
    }

    private void payWith(String packageName) {
        String amount = etAmount.getText().toString().trim();

        if (selectedPerson.isEmpty() || upiId.isEmpty()) {
            Toast.makeText(this, "Please select Aai or Baba", Toast.LENGTH_SHORT).show();
            return;
        }

        if (amount.isEmpty()) {
            Toast.makeText(this, "Please enter amount", Toast.LENGTH_SHORT).show();
            return;
        }

        Uri uri = Uri.parse("upi://pay?pa=" + upiId +
                "&pn=" + selectedPerson +
                "&mc=0000&tid=txn123456789" +
                "&tr=transaction123" +
                "&tn=Payment+to+" + selectedPerson +
                "&am=" + amount +
                "&cu=INR");

        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        intent.setPackage(packageName);

        try {
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "App not installed", Toast.LENGTH_SHORT).show();
        }
    }
}
