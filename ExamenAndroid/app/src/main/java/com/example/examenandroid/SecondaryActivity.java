package com.example.examenandroid;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class SecondaryActivity extends AppCompatActivity
{
    private String N="",C="",NC="",E="", consulta="";
    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_secondary);
    }

    public void FinR(View V)
    {
        boolean bandera = false;

        EditText etN = (EditText) findViewById(R.id.eTNombre);
        EditText etC = (EditText) findViewById(R.id.eTContra);
        EditText etNC = (EditText) findViewById(R.id.eTVerContr);
        EditText etE = (EditText) findViewById(R.id.eTCorreo);

        SQLiteDatabase myDB = openOrCreateDatabase("Registro.db", MODE_PRIVATE, null);

        if (etN.getText().toString().isEmpty() || etC.getText().toString().isEmpty() || etNC.getText().toString().isEmpty() || etE.getText().toString().isEmpty())
        {
            Toast toast = Toast.makeText(getApplicationContext(), "TODOS LOS CAMPOS DEBEN ESTAR RELLENADOS", Toast.LENGTH_SHORT);
            toast.show();
        }

        else
        {
            if (!etNC.getText().toString().equals(etC.getText().toString()))
            {
                Toast toast = Toast.makeText(getApplicationContext(), "LA CONTRASEÑA DEBE SER LA MISMA", Toast.LENGTH_SHORT);
                toast.show();
            }

            else
            {
                //CONSULTA A LA BBDD, BANDERA=TRUE SI EXISTE EL USUARIO O EMAIL
                Cursor C1 = myDB.rawQuery("SELECT * FROM Usuarios", null);
                while(C1.moveToNext())
                {
                    N = C1.getString(0);
                    E = C1.getString(2);

                    if(N.equals(etN.getText().toString())||E.equals(etE.getText().toString()))
                    {
                        bandera=true;
                        Toast toast = Toast.makeText(getApplicationContext(), "EL USUARIO O CORREO YA ESTÁN REGISTRADOS", Toast.LENGTH_SHORT);
                        toast.show();
                    }
                }


                if (bandera == false)
                {
                    ContentValues row1 = new ContentValues();

                    N = etN.getText().toString();
                    C = etC.getText().toString();
                    E = etE.getText().toString();

                    row1.put("Nombre", N);
                    row1.put("Clave", C);
                    row1.put("Email", E);
                    row1.put("Intentos", 3);
                    myDB.insert("Usuarios", null, row1);


                    Toast toast = Toast.makeText(getApplicationContext(), "¡REGISTRO REALIZADO!", Toast.LENGTH_SHORT);
                    toast.show();

                    Intent IFin = new Intent(this, MainActivity.class);
                    startActivity(IFin);
                }
                myDB.close();
            }
        }
    }
}
