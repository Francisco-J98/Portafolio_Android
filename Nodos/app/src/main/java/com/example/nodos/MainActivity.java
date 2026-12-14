package com.example.nodos;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity
{

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void cargarActivityResultado(View V)
    {
        Intent I = new Intent(this,NodosActivity.class);
        startActivityForResult(I,1);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data)
    {
        super.onActivityResult(requestCode,resultCode,data);

        switch(requestCode)
        {
            case 1:
            {
                if(resultCode == Activity.RESULT_OK)
                {
                    String texto=data.getStringExtra("resultado");
                    Toast toast = Toast.makeText(getApplicationContext(), texto, Toast.LENGTH_SHORT);
                    toast.show();
                }
                else
                {
                    Toast toast = Toast.makeText(getApplicationContext(), "HA SALIDO MAL!!!", Toast.LENGTH_SHORT);
                    toast.show();
                }
            }break;
        }
    }
}