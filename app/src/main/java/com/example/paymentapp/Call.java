package com.example.paymentapp;

import android.Manifest;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class Call extends AppCompatActivity {

    ImageView ivCall, ivSms, ivAai, ivBaba;
    EditText msg;
    String selectedPerson = "";
    String phoneNumber = "";

    final int CALL_PERMISSION_CODE = 100;
    final int SMS_PERMISSION_CODE = 200;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.call);

        ivCall = findViewById(R.id.ivGPay); // Call button
        ivSms = findViewById(R.id.ivFamPay); // SMS button
        ivAai = findViewById(R.id.ivAai);
        ivBaba = findViewById(R.id.ivBaba);
        msg = findViewById(R.id.msg);

        ivAai.setOnClickListener(v -> selectPerson("Aai", "9822403068", ivAai, ivBaba));
        ivBaba.setOnClickListener(v -> selectPerson("Baba", "7588973774", ivBaba, ivAai));

        ivCall.setOnClickListener(v -> {
            if (checkPermission(Manifest.permission.CALL_PHONE)) {
                makeDirectCall();
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CALL_PHONE}, CALL_PERMISSION_CODE);
            }
        });

        ivSms.setOnClickListener(v -> {
            if (checkPermission(Manifest.permission.SEND_SMS)) {
                sendDirectSms();
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.SEND_SMS}, SMS_PERMISSION_CODE);
            }
        });
    }

    private void selectPerson(String name, String phone, ImageView selected, ImageView other) {
        selectedPerson = name;
        phoneNumber = phone;
        selected.setAlpha(1f);
        other.setAlpha(0.5f);
        Toast.makeText(this, name + " निवडले", Toast.LENGTH_SHORT).show();
    }

    private boolean checkPermission(String permission) {
        return ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED;
    }

    private void makeDirectCall() {
        if (selectedPerson.isEmpty() || phoneNumber.isEmpty()) {
            Toast.makeText(this, "कृपया व्यक्ती निवडा", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        startActivity(intent);
    }

    private void sendDirectSms() {
        if (selectedPerson.isEmpty() || phoneNumber.isEmpty()) {
            Toast.makeText(this, "कृपया व्यक्ती निवडा", Toast.LENGTH_SHORT).show();
            return;
        }

        String message = msg.getText().toString().trim();
        if (message.isEmpty()) {
            Toast.makeText(this, "कृपया संदेश लिहा", Toast.LENGTH_SHORT).show();
            return;
        }

        SmsManager smsManager = SmsManager.getDefault();
        PendingIntent sentPI = PendingIntent.getBroadcast(this, 0, new Intent("SMS_SENT"), PendingIntent.FLAG_IMMUTABLE);
        PendingIntent deliveredPI = PendingIntent.getBroadcast(this, 0, new Intent("SMS_DELIVERED"), PendingIntent.FLAG_IMMUTABLE);

        smsManager.sendTextMessage(phoneNumber, null, message, sentPI, deliveredPI);
        Toast.makeText(this, "संदेश पाठवला गेला", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == CALL_PERMISSION_CODE && grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            makeDirectCall();
        } else if (requestCode == SMS_PERMISSION_CODE && grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            sendDirectSms();
        } else {
            Toast.makeText(this, "परवानगी नाकारली", Toast.LENGTH_SHORT).show();
        }
    }
}
