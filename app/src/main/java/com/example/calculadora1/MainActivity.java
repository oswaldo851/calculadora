
package com.example.calculadora1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    private EditText txtTextoOperacion;
    private Button btnButton0;
    private Button btnButton1;
    private Button btnButton2;
    private Button btnButton3;
    private Button btnButton4;
    private Button btnButton5;
    private Button btnButton6;
    private Button btnButton7;
    private Button btnButton8;
    private Button btnButton9;
    private Button btnButtonC;
    private Button btnButtonNumMas;
    private Button btnButtonNumMenos;
    private Button btnButtonDivision;
    private Button btnButtonMultiplica;
    private Button getBtnButtonNumIgual;

    private ExpresionRegular expresionRegular;

    private boolean clickSignoMas;
    private boolean clickSignoMenos;
    private boolean clickSignoDivision;
    private boolean clickSignoMultiplica;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getSupportActionBar().setDisplayShowHomeEnabled(true);
        getSupportActionBar().setIcon(R.mipmap.ic_launcher);

        expresionRegular = new ExpresionRegular();
        txtTextoOperacion = findViewById( R.id.txtOperacion);
        txtTextoOperacion.setFocusable( true );
        txtTextoOperacion.setFocusableInTouchMode(true);
        txtTextoOperacion.setInputType(InputType.TYPE_NULL);

        btnButton0 = findViewById(R.id.btnNum0);
        btnButton0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
             txtTextoOperacion.setText(textAnterior+"0");
                accionesAdicionales(R.id.btnNum1);
            }
        });
        btnButton1 = findViewById(R.id.btnNum1);
        btnButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                txtTextoOperacion.setText(textAnterior+"1");
                accionesAdicionales(R.id.btnNum1);
            }
        });
        btnButton2 = findViewById(R.id.btnNum2);
        btnButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                txtTextoOperacion.setText(textAnterior+"2");
                accionesAdicionales(R.id.btnNum2);
            }
        });
        btnButton3 = findViewById(R.id.btnNum3);
        btnButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                txtTextoOperacion.setText(textAnterior+"3");
                accionesAdicionales(R.id.btnNum3);
            }
        });
        btnButton4 = findViewById(R.id.btnNum4);
        btnButton4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                txtTextoOperacion.setText(textAnterior+"4");
                accionesAdicionales(R.id.btnNum4);
            }
        });
        btnButton5 = findViewById(R.id.btnNum5);
        btnButton5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                txtTextoOperacion.setText(textAnterior+"5");
                accionesAdicionales(R.id.btnNum5);
            }
        });
        btnButton6 = findViewById(R.id.btnNum6);
        btnButton6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                txtTextoOperacion.setText(textAnterior+"6");
                accionesAdicionales(R.id.btnNum6);
            }
        });
        btnButton7 = findViewById(R.id.btnNum7);
        btnButton7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                txtTextoOperacion.setText(textAnterior+"7");
                accionesAdicionales(R.id.btnNum7);
            }
        });
        btnButton8 = findViewById(R.id.btnNum8);
        btnButton8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                txtTextoOperacion.setText(textAnterior+"8");
                accionesAdicionales(R.id.btnNum8);
            }
        });
        btnButton9 = findViewById(R.id.btnNum9);
        btnButton9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                txtTextoOperacion.setText(textAnterior+"9");
                accionesAdicionales(R.id.btnNum9);
            }
        });
        btnButtonC = findViewById(R.id.btnC);
        btnButtonC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtTextoOperacion.setText("");
                accionesAdicionales(R.id.btnC);
            }
        });
        btnButtonNumMas = findViewById(R.id.btnNumMas);
        btnButtonNumMas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                if (textAnterior.trim().length()>0 && clickSignoMas == false){
                    txtTextoOperacion.setText(textAnterior+"+");
                    clickSignoMas = true;
                    accionesAdicionales(R.id.btnNumMas);
                }

            }
        });
        btnButtonNumMenos = findViewById(R.id.btnNumMenos);
        btnButtonNumMenos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                if ( clickSignoMenos == false){
                    txtTextoOperacion.setText(textAnterior+"-");
                    clickSignoMenos = true;
                    accionesAdicionales(R.id.btnNumMenos);
                }

            }
        });
        btnButtonDivision = findViewById(R.id.btnDivision);
        btnButtonDivision.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                if (textAnterior.trim().length()>0 && clickSignoDivision == false){
                    txtTextoOperacion.setText(textAnterior+"/");
                    clickSignoDivision = true;
                    accionesAdicionales(R.id.btnDivision);
                }

            }
        });
        btnButtonMultiplica = findViewById(R.id.btnMultiplica);
        btnButtonMultiplica.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                if (textAnterior.trim().length()>0 && clickSignoMultiplica == false){
                    txtTextoOperacion.setText(textAnterior+"*");
                    clickSignoMultiplica = true;
                    accionesAdicionales(R.id.btnMultiplica);
                }

            }
        });
        getBtnButtonNumIgual = findViewById(R.id.btnNumIgual);
        getBtnButtonNumIgual.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textAnterior = txtTextoOperacion.getText().toString();
                if (textAnterior.trim().length()>0){
                    String resultado= expresionRegular.resolverFormula( textAnterior.trim());
                    txtTextoOperacion.setText( resultado);
                }

            }
        });
    }

    /**
     *
     * @param idBotonActual
     */
    private void accionesAdicionales(int idBotonActual){
        if ( idBotonActual !=R.id.btnNumMas){
            clickSignoMas=false;
        }if(idBotonActual != R.id.btnNumMenos){
            clickSignoMenos= false;
        }if(idBotonActual != R.id.btnDivision){
            clickSignoDivision= false;
        }if(idBotonActual != R.id.btnMultiplica){
            clickSignoMultiplica= false;
        }
    }
}
