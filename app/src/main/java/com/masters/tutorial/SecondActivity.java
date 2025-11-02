package com.masters.tutorial;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    EditText number1,operator,number2;
    Button calculate_btn;
    TextView result_txt;
    String number_1,number_2,operator_str;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        number1 = findViewById(R.id.number_1);
        number2 = findViewById(R.id.number_2);
        operator = findViewById(R.id.operator);
        calculate_btn = findViewById(R.id.calculate_btn);
        result_txt = findViewById(R.id.result_txt);

        calculate_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                number_1 = number1.getText().toString();
                number_2 = number2.getText().toString();

                if(number_1.isEmpty() || number_2.isEmpty()){
                    Toast.makeText(SecondActivity.this, "Number cannot  be empty", Toast.LENGTH_SHORT).show();
                }
                else{
                    operator_str = operator.getText().toString();
                    if(operator_str.equals("+")){
                        int result = Integer.parseInt(number_1) + Integer.parseInt(number_2);
                        result_txt.setText("Result: "+String.valueOf(result));
                    }
                    else if (operator_str.equals("-")){
                        int result = Integer.parseInt(number_1) - Integer.parseInt(number_2);
                        result_txt.setText("Result: "+result);
                    }
                    else if (operator_str.equals("*")){
                        int result = Integer.parseInt(number_1) * Integer.parseInt(number_2);
                        result_txt.setText("Result: "+result);
                    }
                    else if (operator_str.equals("/")){
                        double result = Double.parseDouble(number_1) / Double.parseDouble(number_2);
                        result_txt.setText("Result: "+result);
                    }
                }
            }
        });

    }

}