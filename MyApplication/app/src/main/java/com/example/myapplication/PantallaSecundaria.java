package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PantallaSecundaria extends AppCompatActivity
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_sec_pant);

        Intent I2 = getIntent();
        int numero1= I2.getIntExtra("numero1", 0);
        int numero2= I2.getIntExtra("numero2", 0);
        int resultado=numero1+numero2;

        TextView salida = (TextView) findViewById(R.id.salidacampo);
        salida.setText(String.valueOf(resultado));
    }

}
