package com.example.interfaceproject;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity implements DataCallback {

    EditText edtSend;
    TextView txtResult;
    Button btnGo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtSend = findViewById(R.id.edtSend);
        txtResult = findViewById(R.id.txtResult);
        btnGo = findViewById(R.id.btnGo);

        // ثبت callback
        CallbackHolder.callback = this;

        btnGo.setOnClickListener(v -> {
            String text = edtSend.getText().toString();

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("dataFromA", text);
            startActivity(intent);
        });
    }

    @Override
    public void onDataReceived(String data) {
        txtResult.setText("دریافت از B: " + data);
    }
}