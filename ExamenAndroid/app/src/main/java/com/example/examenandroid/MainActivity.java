package com.example.examenandroid;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity
{
    private String consulta="",N="",C="";
    private int fallo=0;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void Registrar(View V)
    {
        //INICIALIZAMOS
        consulta ="CREATE TABLE IF NOT EXISTS Usuarios (Nombre VARCHAR(30) PRIMARY KEY NOT NULL, Clave VARCHAR(20) NOT NULL, Email VARCHAR(40) NOT NULL)";
        SQLiteDatabase myDB = openOrCreateDatabase("Registro.db", MODE_PRIVATE, null);
        myDB.execSQL(consulta);
        myDB.close();
        Intent I1 = new Intent(this,SecondaryActivity.class);
        startActivity(I1);
    }

    //INICIAR SESION
    public void Iniciar(View V)
    {
        boolean bandera = false;
        SQLiteDatabase myDB = openOrCreateDatabase("Registro.db", MODE_PRIVATE, null);

            EditText etN = (EditText) findViewById(R.id.eTNombre);
            N = etN.getText().toString();

            EditText etC = (EditText) findViewById(R.id.eTContra);
            C = etC.getText().toString();
            
            if()
            {
            
            }
            else
            {
            /*REALIZAR CONSULTA A LA BBBD PARA QUE BUSQUE AL USUARIO Y CONTRASEÑA, BANDERA = TRUE SI LO ENCUENTRA*/
            	Cursor C1 = myDB.rawQuery("SELECT * FROM Usuarios WHERE Nombre='"+N+"' AND Clave='"+C+"'", null);
            	if(C1.moveToFirst())
            	{
                	Intent I2 = new Intent(this,TertiaryActivity.class);
                	startActivity(I2);
            	}
            	else
            	{

            	}
            	
            	myDB.close();
	
            }

            

            if(!N.equals(etN.getText().toString())||C.equals(etC.getText().toString()))
            {
                Toast toast = Toast.makeText(getApplicationContext(), "ERROR AL INTRODUCIR USUARIO", Toast.LENGTH_SHORT);
                toast.show();
                fallo++;
            }
    }
}
