package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void pulsarboton(View v)
    {
        EditText numero1=(EditText) findViewById(R.id.rellenable1);
        int sumando1 = Integer.parseInt(numero1.getText().toString());

        EditText numero2=(EditText) findViewById(R.id.rellenable2);
        int sumando2 = Integer.parseInt(numero2.getText().toString());

        Intent i1 = new Intent(this, PantallaSecundaria.class);
        i1.putExtra("numero1",sumando1);
        i1.putExtra("numero2",sumando2);
        startActivity(i1);
    }
}