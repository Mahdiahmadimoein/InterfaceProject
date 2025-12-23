package com.example.interfaceproject;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    TextView txtFromA;
    EditText edtReply;
    Button btnSendBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        txtFromA = findViewById(R.id.txtFromA);
        edtReply = findViewById(R.id.edtReply);
        btnSendBack = findViewById(R.id.btnSendBack);

        // دریافت داده از A
        String data = getIntent().getStringExtra("dataFromA");
        txtFromA.setText("دریافت از A: " + data);

        btnSendBack.setOnClickListener(v -> {
            String reply = edtReply.getText().toString();

            if (CallbackHolder.callback != null) {
                CallbackHolder.callback.onDataReceived(reply);
            }

            finish();
        });
    }
}
