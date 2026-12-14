package com.example.nodos;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class NodosActivity extends AppCompatActivity
{

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nodos);
    }


    public void botonOK(View V)
    {
        Intent I = new Intent();
        I.putExtra("resultado","HA SALIDO PERFECTO.");
        setResult(Activity.RESULT_OK,I);
        finish();
    }
    public void botonCANCELAR(View V)
    {
        Intent I = new Intent();
        //I.putExtra("resultado","HA SALIDO MAL.");
        setResult(Activity.RESULT_CANCELED, I);
        finish();
    }

}