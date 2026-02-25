package com.example.prelim_gidoc_071;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
//Declare variables for all the Palette to be use in this app.
    EditText name,yr,salary,sales,rate,commission,Pay;

    Button compute,clear,exit;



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
//assign the declare variables to each id names.
        name    = findViewById(R.id.edtname);
        yr      = findViewById(R.id.edtyrs);
        salary  = findViewById(R.id.edtmonthlysal);
        sales   = findViewById(R.id.edtmonthlysales);
        rate    = findViewById(R.id.edtcr);
        commission = findViewById(R.id.edttotalcom);
        Pay     = findViewById(R.id.edttakehome);

        compute = findViewById(R.id.btncompute);
        clear   = findViewById(R.id.btnclear);
        exit    = findViewById(R.id.btnexit);

        //Action to be executed when this is click or touch
        compute.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String salesInput = sales.getText().toString();
                String yrInput = yr.getText().toString();

                //To make sure every data must be fill up

                if (name.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter name. ", Toast.LENGTH_SHORT).show();
                } else if (yrInput.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter how many year.", Toast.LENGTH_SHORT).show();
                } else if (salary.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter your salary.", Toast.LENGTH_SHORT).show();
                } else if (salesInput.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter your sales.", Toast.LENGTH_SHORT).show();
                } else {
                    // To assign the string value to be use for Double
                    double salesvalue = Double.parseDouble(salesInput);
                    double yrvalue = Double.parseDouble(yrInput);
                    double salaryvalue = Double.parseDouble(salary.getText().toString());

                    // To set a condition to be executed
                    if (salesvalue >= 300000 && yrvalue > 5) {
                        double tc = salesvalue * 0.06; // Note: 6% = 0.06
                        double Totalpay = salaryvalue + tc;

                        //For the out put to be display when the condition meet.
                        rate.setText("6%");
                        commission.setText(String.valueOf(tc));
                        Pay.setText(String.valueOf(Totalpay));

                    } // Another set a condition to be executed
                        else if (salesvalue > 300000 && yrvalue < 5 ) {
                            double tc = salesvalue * 0.04; // Example: 3%
                            double Totalpay = salaryvalue + tc;

                        //For the out put to be display when the condition meet.
                            rate.setText("4%");
                            commission.setText(String.valueOf(tc));
                            Pay.setText(String.valueOf(Totalpay));


                        // Another set a condition to be executed
                    } else if (salesvalue < 300000 && yrvalue >= 5) {
                        double tc = salesvalue * 0.05; // Example: 3%
                        double Totalpay = salaryvalue + tc;

                        //For the out put to be display when the condition meet.
                        rate.setText("5%");
                        commission.setText(String.valueOf(tc));
                        Pay.setText(String.valueOf(Totalpay));

                    }//To be execute when all other condition didn't meet.
                        else{
                        double tc = salesvalue * 0.03; // Example: 3%
                        double Totalpay = salaryvalue + tc;

                        //out put for this condition
                        rate.setText("3%");
                        commission.setText(String.valueOf(tc));
                        Pay.setText(String.valueOf(Totalpay));

                    }

                }
            }


        });

        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // To clear all input data for new transaction
                name.setText("");
                salary.setText("");
                sales.setText("");
                yr.setText("");

                rate.setText("");
                commission.setText("");
                Pay.setText("");
                //To focus the cursor on the name input
                name.requestFocus();
            }
        });

exit.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        finish();

    }
});


    }
            }