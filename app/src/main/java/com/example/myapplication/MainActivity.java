package com.example.myapplication;


import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class MainActivity extends AppCompatActivity {








    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




        final double  shekToEuro = 3.91;
        final double shekTodollar = 3.34;












        Button convertButton = findViewById(R.id.ConvertButton);
        Button fromButton = findViewById(R.id.fromButton);
        Button whereButton = findViewById(R.id.whereButton);
        EditText editButt = findViewById(R.id.editText);
        TextView text = findViewById(R.id.textView);








        fromButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {




                final String[] currencies = {"ILS", "USD", "EUR"};




                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Choose FROM currency")
                        .setItems(currencies, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {


                                String chosen = currencies[which];
                                fromButton.setText(chosen);
                            }
                        });
                builder.create().show();




            }
        });
        whereButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final String[] currencies = {"ILS", "USD", "EUR"};




                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Choose TO currency")
                        .setItems(currencies, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                String chosen = currencies[which];
                                whereButton.setText(chosen);
                            }
                        });
                builder.create().show();
            }
        });
        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String imput = editButt.getText().toString();

                if (imput.isEmpty()) {
                    text.setText("Enter amount");
                    return;
                }

                double s = Double.parseDouble(imput);

                String from = fromButton.getText().toString();
                String to = whereButton.getText().toString();
                double result = 0.0;

                if (from.equals(to)) {
                    result = s;
                } else if (from.equals("ILS") && to.equals("USD")) {
                    result = s / shekTodollar;
                } else if (from.equals("ILS") && to.equals("EUR")) {
                    result = s / shekToEuro;
                } else if (from.equals("USD") && to.equals("ILS")) {
                    result = s * shekTodollar;
                } else if (from.equals("EUR") && to.equals("ILS")) {
                    result = s * shekToEuro;
                } else if (from.equals("USD") && to.equals("EUR")) {
                    result = (s * shekTodollar) / shekToEuro;
                } else if (from.equals("EUR") && to.equals("USD")) {
                    result = (s * shekToEuro) / shekTodollar;
                }

                text.setText(imput +" "+from+" is "+String.valueOf(result)+" "+to);
            }
        });





























    }
















}

