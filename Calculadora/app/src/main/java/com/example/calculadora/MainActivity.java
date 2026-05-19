package com.example.calculadora;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity implements View.OnClickListener {
    Button[] btnDigitos = new Button[10];
    boolean pintarPunto = true;
    EditText pantalla;
    double op1, op2, res;
    String operacion = "";


    Button btnSuma, btnResta, btnMult, btnDiv, btnPunto, btnIgual, btnBorrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        LinearLayout panelPrincipal = new LinearLayout(this);
        panelPrincipal.setBackgroundColor(Color.BLACK);
        panelPrincipal.setOrientation(LinearLayout.VERTICAL);


        LinearLayout panelPantalla = new LinearLayout(this);
        panelPantalla.setOrientation(LinearLayout.VERTICAL);
        panelPantalla.setBackgroundColor(Color.GRAY);
        panelPantalla.setMinimumHeight(200);

        TextView titulo = new TextView(this);
        titulo.setBackgroundColor(Color.BLUE);
        titulo.setText(" CALCULADORA 22 ABRIL ");
        titulo.setTextColor(Color.WHITE);

        pantalla = new EditText(this);
        pantalla.setTextColor(Color.WHITE);
        pantalla.setTextSize(40);
        pantalla.setTextAlignment(View.TEXT_ALIGNMENT_TEXT_END);

        panelPantalla.addView(titulo);
        panelPantalla.addView(pantalla);


        LinearLayout panelControles = new LinearLayout(this);

        LinearLayout panelNumeros = new LinearLayout(this);
        panelNumeros.setOrientation(LinearLayout.VERTICAL);

        LinearLayout panelOps = new LinearLayout(this);
        panelOps.setOrientation(LinearLayout.VERTICAL);


        LinearLayout f1 = new LinearLayout(this);
        LinearLayout f2 = new LinearLayout(this);
        LinearLayout f3 = new LinearLayout(this);
        LinearLayout f4 = new LinearLayout(this);


        for (int i = 0; i <= 9; i++) {
            btnDigitos[i] = new Button(this);
            btnDigitos[i].setText(String.valueOf(i));
            btnDigitos[i].setOnClickListener(this);

            if (i == 0) f4.addView(btnDigitos[i]);
            else if (i <= 3) f3.addView(btnDigitos[i]);
            else if (i <= 6) f2.addView(btnDigitos[i]);
            else f1.addView(btnDigitos[i]);
        }


        btnPunto = new Button(this); btnPunto.setText("."); btnPunto.setOnClickListener(this);
        btnIgual = new Button(this); btnIgual.setText("="); btnIgual.setOnClickListener(this);
        btnBorrar = new Button(this); btnBorrar.setText("C"); btnBorrar.setOnClickListener(this);

        f4.addView(btnPunto);
        f4.addView(btnIgual);


        btnSuma = new Button(this); btnSuma.setText("+"); btnSuma.setOnClickListener(this);
        btnResta = new Button(this); btnResta.setText("-"); btnResta.setOnClickListener(this);
        btnMult = new Button(this); btnMult.setText("*"); btnMult.setOnClickListener(this);
        btnDiv = new Button(this); btnDiv.setText("/"); btnDiv.setOnClickListener(this);


        panelNumeros.addView(f1);
        panelNumeros.addView(f2);
        panelNumeros.addView(f3);
        panelNumeros.addView(f4);

        panelOps.addView(btnBorrar);
        panelOps.addView(btnSuma);
        panelOps.addView(btnResta);
        panelOps.addView(btnMult);
        panelOps.addView(btnDiv);

        panelControles.addView(panelNumeros);
        panelControles.addView(panelOps);

        panelPrincipal.addView(panelPantalla);
        panelPrincipal.addView(panelControles);

        setContentView(panelPrincipal);
    }

    @Override
    public void onClick(View v) {

        for (int i = 0; i <= 9; i++) {
            if (v.equals(btnDigitos[i])) {
                pantalla.append(String.valueOf(i));
            }
        }


        if (v.equals(btnPunto) && pintarPunto) {
            pantalla.append(".");
            pintarPunto = false;
        }


        if (v.equals(btnBorrar)) {
            pantalla.setText("");
            pintarPunto = true;
        }


        if (v.equals(btnSuma) || v.equals(btnResta) || v.equals(btnMult) || v.equals(btnDiv)) {
            op1 = Double.parseDouble(pantalla.getText().toString());
            operacion = ((Button) v).getText().toString();
            pantalla.setText("");
            pintarPunto = true;
        }


        if (v.equals(btnIgual)) {
            op2 = Double.parseDouble(pantalla.getText().toString());

            switch (operacion) {
                case "+": res = op1 + op2; break;
                case "-": res = op1 - op2; break;
                case "*": res = op1 * op2; break;
                case "/": res = (op2 != 0) ? op1 / op2 : 0; break;
            }

            pantalla.setText(String.valueOf(res));
            pintarPunto = true;
        }
    }
}
