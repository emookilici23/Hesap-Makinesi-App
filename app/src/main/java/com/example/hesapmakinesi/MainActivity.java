package com.example.hesapmakinesi;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


    }

    public void topla(View view){
        EditText txtsayi1 =(EditText) findViewById(R.id.editTextNumberDecimal);
        double sayi1 = Double.parseDouble(txtsayi1.getText().toString());
        EditText txtsayi2 =(EditText) findViewById(R.id.editTextNumberDecimal2);
        double sayi2 = Double.parseDouble(txtsayi2.getText().toString());
        double sonuc= sayi1+sayi2;
        TextView labelSonuc= (TextView) findViewById(R.id.textView4);
        labelSonuc.setText("sonuc: "+ sonuc);
    }

    public void çıkar(View view){
        EditText txtsayi1 =(EditText) findViewById(R.id.editTextNumberDecimal);
        double sayi1 = Double.parseDouble(txtsayi1.getText().toString());
        EditText txtsayi2 =(EditText) findViewById(R.id.editTextNumberDecimal2);
        double sayi2 = Double.parseDouble(txtsayi2.getText().toString());
        double sonuc= sayi1 - sayi2;
        TextView labelSonuc= (TextView) findViewById(R.id.textView4);
        labelSonuc.setText("sonuc: "+ sonuc);
    }

    public void çarp(View view){
        EditText txtsayi1 =(EditText) findViewById(R.id.editTextNumberDecimal);
        double sayi1 = Double.parseDouble(txtsayi1.getText().toString());
        EditText txtsayi2 =(EditText) findViewById(R.id.editTextNumberDecimal2);
        double sayi2 = Double.parseDouble(txtsayi2.getText().toString());
        double sonuc= sayi1 * sayi2;
        TextView labelSonuc= (TextView) findViewById(R.id.textView4);
        labelSonuc.setText("sonuc: "+ sonuc);
    }

    public void böl(View view){
        EditText txtsayi1 =(EditText) findViewById(R.id.editTextNumberDecimal);
        double sayi1 = Double.parseDouble(txtsayi1.getText().toString());
        EditText txtsayi2 =(EditText) findViewById(R.id.editTextNumberDecimal2);
        double sayi2 = Double.parseDouble(txtsayi2.getText().toString());
        double sonuc= sayi1 / sayi2;
        TextView labelSonuc= (TextView) findViewById(R.id.textView4);
        labelSonuc.setText("sonuc: "+ sonuc);
    }





}